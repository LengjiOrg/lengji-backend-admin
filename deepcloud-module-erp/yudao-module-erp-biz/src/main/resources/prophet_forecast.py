import pandas as pd
import numpy as np
from prophet import Prophet
import clickhouse_connect
import argparse
import io
import sys

# 强制设置标准输出流编码
sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8')
sys.stderr = io.TextIOWrapper(sys.stderr.buffer, encoding='utf-8')

def load_data(client, start_date, end_date):
    query = """
    SELECT
        sale.businessDate AS ds,
        SUM(
            (sale.deliveryMorning + sale.deliveryNoon + sale.inventoryYesterday + sale.transferQuantity
            - sale.orderAtMorning - sale.orderAtAfternoon - sale.returnQuantity - sale.inventoryToday) * sale.itemPrice
        ) AS y,
        saleInf.influence as influence
    FROM
        default.SalesData AS sale
        LEFT JOIN data_warehouse.DailySaleInfluence AS saleInf ON sale.businessDate = saleInf.businessDate
        INNER JOIN data_warehouse.Item AS item ON sale.itemCode = item.itemCode
    WHERE
        sale.businessDate BETWEEN %(start_date)s AND %(end_date)s AND sale.itemPrice > 0 AND item.ignorePercent != true
    GROUP BY
        sale.businessDate, saleInf.influence
    ORDER BY
        sale.businessDate
    """

    df = client.query_df(query, {'start_date': start_date, 'end_date': end_date})
    df['ds'] = pd.to_datetime(df['ds'])
    df['influence'] = df['influence'].fillna(0)

    # 特殊日期设0
    zero_dates = [
        '2023-01-26', '2023-01-27', '2024-02-09',
        '2024-02-15', '2024-02-16', '2025-02-03', '2025-02-04'
    ]
    zero_dates = pd.to_datetime(zero_dates)
    df.loc[df['ds'].isin(zero_dates), 'y'] = 0

    # 过滤异常值 y>1e-5
    df = df[df['y'] > 1e-5]
    return df


def save_forecast(client, table_name, forecast_df):
    df_to_save = forecast_df.rename(columns={
        'ds': 'businessDate',
        'yhat': 'forecast',
        'y': 'actual'
    })

    # 清空目标表
    truncate_sql = 'TRUNCATE TABLE data_warehouse.DailyForecastSaleAmount'
    client.command(truncate_sql)
    print("成功清空历史数据")

    # 把DataFrame转换成CSV文本，且不含列名和索引
    csv_buffer = io.StringIO()
    df_to_save.to_csv(csv_buffer, index=False, header=False)
    csv_data = csv_buffer.getvalue()

    insert_sql = 'INSERT INTO data_warehouse.DailyForecastSaleAmount (businessDate, forecast, actual) FORMAT CSV'

    client.command(insert_sql, data=csv_data)
    print("预测结果已保存至表：DailyForecastSaleAmount")

def get_holidays():
    holiday_events = [
        {'holiday': 'newyear', 'ds': '2022-12-31', 'lower_window': -1, 'upper_window': 2},
        {'holiday': 'newyear_post', 'ds': '2023-01-03', 'lower_window': 0, 'upper_window': 0},

        {'holiday': 'newyear', 'ds': '2023-12-30', 'lower_window': -1, 'upper_window': 2},
        {'holiday': 'newyear_post', 'ds': '2024-01-02', 'lower_window': 0, 'upper_window': 0},

        {'holiday': 'newyear_single_pre', 'ds': '2024-12-31', 'lower_window': 0, 'upper_window': 0},
        {'holiday': 'newyear_single', 'ds': '2025-01-01', 'lower_window': 0, 'upper_window': 0},
        {'holiday': 'newyear_single_post', 'ds': '2025-01-02', 'lower_window': 0, 'upper_window': 0},

        {'holiday': 'springFestival', 'ds': '2023-01-10', 'lower_window': 0, 'upper_window': 10},
        {'holiday': 'springFestival', 'ds': '2024-01-29', 'lower_window': 0, 'upper_window': 10},
        {'holiday': 'springFestival', 'ds': '2025-01-17', 'lower_window': 0, 'upper_window': 10},

        {'holiday': 'qingming_single', 'ds': '2023-04-05', 'lower_window': 0, 'upper_window': 0},
        {'holiday': 'qingming', 'ds': '2024-04-04', 'lower_window': -1, 'upper_window': 2},
        {'holiday': 'qingming', 'ds': '2025-04-04', 'lower_window': -1, 'upper_window': 2},

        {'holiday': 'laborDay', 'ds': '2023-04-29', 'lower_window': -2, 'upper_window': 4},
        {'holiday': 'laborDay1', 'ds': '2024-05-01', 'lower_window': -2, 'upper_window': 4},
        {'holiday': 'laborDay1', 'ds': '2025-05-01', 'lower_window': -2, 'upper_window': 4},

        {'holiday': 'duanwu_2023', 'ds': '2023-06-22', 'lower_window': -1, 'upper_window': 2},
        {'holiday': 'duanwu_2024', 'ds': '2024-06-08', 'lower_window': -1, 'upper_window': 2},
        {'holiday': 'duanwu_2024_pos', 'ds': '2024-06-11', 'lower_window': 0, 'upper_window': 0},

        {'holiday': 'midAutumn&NationalDay', 'ds': '2023-09-29', 'lower_window': -3, 'upper_window': 7},
        {'holiday': 'midAutumn&NationalDay_2023_pos', 'ds': '2023-10-07', 'lower_window': 0, 'upper_window': 1},

        {'holiday': 'midAutumn', 'ds': '2024-09-15', 'lower_window': -1, 'upper_window': 2},
        {'holiday': 'midAutumn_pos', 'ds': '2024-09-18', 'lower_window': 0, 'upper_window': 2},

        {'holiday': 'National', 'ds': '2024-10-01', 'lower_window': -1, 'upper_window': 6},

        {'holiday': 'Lantern', 'ds': '2023-02-05', 'lower_window': 0, 'upper_window': 1},
        {'holiday': 'Lantern', 'ds': '2024-02-24', 'lower_window': 0, 'upper_window': 1},
        {'holiday': 'Lantern', 'ds': '2025-02-12', 'lower_window': 0, 'upper_window': 1},
    ]

    newyear_holidays = pd.DataFrame(holiday_events)
    newyear_holidays['ds'] = pd.to_datetime(newyear_holidays['ds'])

    makeup_holidays = pd.DataFrame({
        'holiday': 'makeup_workday',
        'ds': pd.to_datetime([
            '2023-01-28', '2023-01-29', '2024-01-04',
            '2024-01-18', '2025-01-26', '2025-02-08',
            '2023-04-23', '2023-05-06', '2024-04-28',
            '2024-05-11', '2024-09-29', '2024-10-12', '2025-04-27'
        ]),
        'lower_window': 0,
        'upper_window': 0,
    })

    all_holidays = pd.concat([newyear_holidays, makeup_holidays])
    return all_holidays


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--start_date', type=str, required=True,
                        help='历史销售数据读取起始日期，格式YYYY-MM-DD')
    parser.add_argument('--end_date', type=str, required=True,
                        help='历史销售数据读取结束日期，格式YYYY-MM-DD')
    parser.add_argument('--forecast_days', type=int, default=7,
                        help='预测未来天数')
    args = parser.parse_args()

    # ClickHouse配置
    client = clickhouse_connect.get_client(
        host='192.168.5.9',
        port=8123,
        username='default',
        password='Ljx#7861xIox',
        database='default'
    )

    df = load_data(client, args.start_date, args.end_date)

    holidays_df = get_holidays()

    model = Prophet(
        holidays=holidays_df,
        changepoint_prior_scale=0.1,
        weekly_seasonality=5,
        yearly_seasonality=20
    )
    model.add_seasonality(name='quarterly', period=116, fourier_order=16)
    model.add_regressor('influence')
    model.fit(df[['ds', 'y', 'influence']])

    future = model.make_future_dataframe(periods=args.forecast_days)
    future = future.merge(df[['ds', 'influence']], on='ds', how='left')
    future['influence'] = future['influence'].fillna(0)
    forecast = model.predict(future)

    forecast_data = forecast[['ds', 'yhat']].merge(df[['ds', 'y']], on='ds', how='left')

    # save_forecast(client, 'DailyForecastSaleAmount', forecast_data)

if __name__ == "__main__":
    main()