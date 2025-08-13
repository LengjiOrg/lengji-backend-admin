import sys
import argparse
import pandas as pd
from prophet import Prophet
from clickhouse_driver import Client
import logging
import traceback
import io
from datetime import datetime

# 强制设置标准输出流编码
sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8')
sys.stderr = io.TextIOWrapper(sys.stderr.buffer, encoding='utf-8')

# 配置日志
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    stream=sys.stdout  # 输出到标准输出
)
logger = logging.getLogger('prophet_forecast')


def log_step(message):
  """记录步骤信息"""
  logger.info("=" * 60)
  logger.info(f"STEP: {message}")
  logger.info("=" * 60)


def parse_arguments():
  """解析命令行参数"""
  parser = argparse.ArgumentParser(description='销量预测模型')

  parser.add_argument('--start_date', type=str, required=True,
                      help='历史数据开始日期 (YYYY-MM-DD)')
  # 日期参数
  parser.add_argument('--forecast_days', type=int, default=7,
                      help='预测未来天数')

  # ClickHouse 连接参数
  parser.add_argument('--ch_host', type=str, required=True,
                      help='ClickHouse 主机地址')
  parser.add_argument('--ch_port', type=int, required=True,
                      help='ClickHouse 端口')
  parser.add_argument('--ch_user', type=str, required=True,
                      help='ClickHouse 用户名')
  parser.add_argument('--ch_password', type=str, required=True,
                      help='ClickHouse 密码')
  parser.add_argument('--ch_database', type=str, required=True,
                      help='ClickHouse 数据库')

  return parser.parse_args()


def add_promo_flags(df: pd.DataFrame) -> pd.DataFrame:
  """添加促销标志"""
  try:
    log_step("添加促销标志")
    ds = pd.to_datetime(df["ds"])
    promo_2024 = (ds >= pd.Timestamp("2024-05-10")) & (
          ds <= pd.Timestamp("2024-06-15"))
    promo_2025 = (ds >= pd.Timestamp("2025-05-10")) & (
          ds <= pd.Timestamp("2025-06-18"))
    df["promo_2024"] = promo_2024.astype(int)
    df["promo_2025"] = promo_2025.astype(int)
    logger.info("促销标志添加成功")
    return df
  except Exception as e:
    logger.error("添加促销标志失败: %s", str(e))
    raise


def build_model(holidays: pd.DataFrame):
  """构建预测模型"""
  try:
    log_step("构建预测模型")
    m = Prophet(
        holidays=holidays,
        seasonality_mode="multiplicative",
        changepoint_prior_scale=0.2,
        holidays_prior_scale=10.0,
        weekly_seasonality=10,
        yearly_seasonality=25,
    )
    m.add_regressor("promo_2024", mode="multiplicative", prior_scale=10.0,
                    standardize=False)
    m.add_regressor("promo_2025", mode="multiplicative", prior_scale=5.0,
                    standardize=False)
    logger.info("模型构建成功")
    return m
  except Exception as e:
    logger.error("模型构建失败: %s", str(e))
    raise


def build_holidays() -> pd.DataFrame:
  """构建节假日数据"""
  try:
    log_step("构建节假日数据")
    holiday_events = [
      {'holiday': 'newyear', 'ds': '2022-12-31', 'lower_window': -1,
       'upper_window': 2},
      {'holiday': 'newyear_post', 'ds': '2023-01-03', 'lower_window': 0,
       'upper_window': 0},
      {'holiday': 'newyear', 'ds': '2023-12-30', 'lower_window': -1,
       'upper_window': 2},
      {'holiday': 'newyear_post', 'ds': '2024-01-02', 'lower_window': 0,
       'upper_window': 0},
      {'holiday': 'newyear_single_pre', 'ds': '2024-12-31', 'lower_window': 0,
       'upper_window': 0},
      {'holiday': 'newyear_single', 'ds': '2025-01-01', 'lower_window': 0,
       'upper_window': 0},
      {'holiday': 'newyear_single_post', 'ds': '2025-01-02', 'lower_window': 0,
       'upper_window': 0},
      {'holiday': 'lanternFestival', 'ds': '2024-02-24', 'lower_window': -1,
       'upper_window': 1},
      {'holiday': 'lanternFestival', 'ds': '2025-02-12', 'lower_window': -1,
       'upper_window': 1},
      {'holiday': 'qingming_single', 'ds': '2023-04-05', 'lower_window': 0,
       'upper_window': 0},
      {'holiday': 'qingming', 'ds': '2024-04-04', 'lower_window': -1,
       'upper_window': 2},
      {'holiday': 'qingming', 'ds': '2025-04-04', 'lower_window': -1,
       'upper_window': 2},
      {'holiday': 'laborDay', 'ds': '2023-04-29', 'lower_window': -2,
       'upper_window': 4},
      {'holiday': 'laborDay', 'ds': '2024-05-01', 'lower_window': -2,
       'upper_window': 4},
      {'holiday': 'laborDay', 'ds': '2025-05-01', 'lower_window': -2,
       'upper_window': 4},
      {'holiday': 'duanwu_2023', 'ds': '2023-06-22', 'lower_window': -1,
       'upper_window': 2},
      {'holiday': 'duanwu_2024', 'ds': '2024-06-10', 'lower_window': -3,
       'upper_window': 1},
      {'holiday': 'duanwu_2025', 'ds': '2025-05-31', 'lower_window': -1,
       'upper_window': 3},
      {'holiday': 'midAutumn&NationalDay', 'ds': '2023-09-29',
       'lower_window': -3, 'upper_window': 7},
      {'holiday': 'midAutumn&NationalDay_2023_pos', 'ds': '2023-10-07',
       'lower_window': 0, 'upper_window': 1},
      {'holiday': 'midAutumn', 'ds': '2024-09-15', 'lower_window': -1,
       'upper_window': 2},
      {'holiday': 'National', 'ds': '2024-10-01', 'lower_window': -1,
       'upper_window': 6},
    ]
    holidays = pd.DataFrame(holiday_events)
    holidays["ds"] = pd.to_datetime(holidays["ds"])
    logger.info("节假日数据构建成功，共 %d 条记录", len(holidays))
    return holidays
  except Exception as e:
    logger.error("节假日数据构建失败: %s", str(e))
    raise


def load_from_clickhouse(args):
  """从ClickHouse加载数据"""
  try:
    log_step(f"从ClickHouse加载数据")

    logger.info("连接参数: host=%s, port=%d, user=%s, database=%s",
                args.ch_host, args.ch_port,
                args.ch_user, args.ch_database)

    client = Client(
        host=args.ch_host,
        port=args.ch_port,
        user=args.ch_user,
        password=args.ch_password,
        database=args.ch_database,
        settings={
          'connect_timeout': 10,
          'send_receive_timeout': 30
        }
    )

    query = f"""
        SELECT businessDate as ds, sum(salesAll) as y 
        FROM SalesData
        WHERE 
            salesAll > 0 
            AND businessDate >= '2024-02-01'
            AND businessDate < '{args.start_date}'
            AND itemCode = '11001000' 
        GROUP BY businessDate
        ORDER BY businessDate
        """

    logger.info("执行查询:\n%s", query)

    result = client.execute(query, with_column_types=True)
    columns = [col[0] for col in result[1]]
    df = pd.DataFrame(result[0], columns=columns)

    if df.empty:
      logger.warning("未检索到任何数据")
    else:
      df["ds"] = pd.to_datetime(df["ds"])
      logger.info("检索到 %d 条记录，日期范围: %s 至 %s",
                  len(df), df["ds"].min(), df["ds"].max())
      logger.debug("数据样例:\n%s", df.head(3).to_string())

    return df
  except Exception as e:
    logger.error("ClickHouse数据加载失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    raise


def main():
  """主处理函数"""
  try:
    # 解析命令行参数
    args = parse_arguments()

    # 1. 从ClickHouse加载数据
    df = load_from_clickhouse(args)

    if df.empty:
      logger.error("错误: 未加载到任何数据，终止预测")
      return

    # 2. 添加促销标志
    df = add_promo_flags(df)

    # 3. 构建节假日数据
    holidays_df = build_holidays()

    # 4. 构建和训练模型
    model = build_model(holidays_df)
    logger.info("训练模型中...")
    model.fit(df[["ds", "y", "promo_2024", "promo_2025"]])
    logger.info("模型训练完成")

    # 5. 创建未来预测
    future = model.make_future_dataframe(periods=args.forecast_days)
    future = future.merge(df[["ds", "promo_2024", "promo_2025"]], on="ds",
                          how="left")
    future = add_promo_flags(future).fillna({"promo_2024": 0, "promo_2025": 0})

    # 6. 生成预测结果
    logger.info("生成预测结果...")
    forecast = model.predict(future)

    # 7. 提取并输出结果
    logger.info("预测结果已生成，转换字段名")
    result_df = forecast[["ds", "yhat", "yhat_lower", "yhat_upper"]].rename(
        columns={"yhat": "prediction"}
    )

    # 只输出预测部分
    logger.info("截取预测部分数据")
    forecast_dates = pd.date_range(start=args.start_date,
                                   periods=args.forecast_days)
    result_df = result_df[result_df["ds"].isin(forecast_dates)]

    # 转换为JSON格式
    logger.info("转换为JSON格式")
    result_json = result_df.to_json(orient="records", date_format="iso")
    logger.info("预测结果生成完成，共 %d 条记录", len(result_df))

    # 直接输出到标准输出
    print(result_json)

  except Exception as e:
    logger.error("预测过程失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    sys.exit(1)


if __name__ == "__main__":
  main()
