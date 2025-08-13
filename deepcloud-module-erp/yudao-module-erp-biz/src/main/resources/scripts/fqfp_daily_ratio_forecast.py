#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
肺片占比预测（数据库版）- 支持ClickHouse数据源，输出JSON结果
============================================================
"""
import os
import sys
import json
import argparse
import logging
import traceback
from datetime import timedelta, datetime
import numpy as np
import pandas as pd
from clickhouse_driver import Client
import io

# 强制设置标准输出流编码
sys.stdout = io.TextIOWrapper(sys.stdout.buffer, encoding='utf-8')
sys.stderr = io.TextIOWrapper(sys.stderr.buffer, encoding='utf-8')

# 配置日志
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    stream=sys.stdout
)
logger = logging.getLogger('lung_piece_ratio_db')


def log_step(message):
  """记录步骤信息"""
  logger.info("=" * 60)
  logger.info(f"STEP: {message}")
  logger.info("=" * 60)


def load_from_clickhouse(conn_params):
  """从ClickHouse加载数据"""
  try:
    log_step("从ClickHouse加载数据")

    # 确保端口是整数
    port = int(conn_params['port']) if isinstance(conn_params['port'], str) else \
    conn_params['port']

    logger.info(f"连接ClickHouse: {conn_params['host']}:{port}")

    client = Client(
        host=conn_params['host'],
        port=port,
        user=conn_params['user'],
        password=conn_params['password'],
        database=conn_params['database'],
        settings={
          'connect_timeout': 10,
          'send_receive_timeout': 30
        }
    )

    # 构建查询
    query = f"""
        SELECT 
            businessDate AS `日期`,
            itemCode AS `商品编码`,
            sum(greatest(0,(deliveryMorning + deliveryNoon + inventoryYesterday + transferQuantity - orderAtMorning - orderAtAfternoon - returnQuantity - inventoryToday))) AS `应计销量`
        FROM SalesData
        WHERE 
            businessDate >= '2024-02-01' 
            AND businessDate < '{conn_params['end_date']}'
            AND itemCode IN {tuple(conn_params['items'])}
        GROUP BY businessDate, itemCode
        ORDER BY businessDate,itemCode
        """

    logger.info(f"执行查询:\n{query}")
    result = client.execute(query, with_column_types=True)

    # 转换为DataFrame
    columns = [col[0] for col in result[1]]
    df = pd.DataFrame(result[0], columns=columns)

    # === 修复：确保日期列是datetime类型 ===
    if '日期' in df.columns:
      logger.info("转换日期列为datetime类型")
      df['日期'] = pd.to_datetime(df['日期'])
      logger.info(f"日期范围: {df['日期'].min()} 至 {df['日期'].max()}")
    else:
      logger.warning("数据框中没有找到'日期'列")

    logger.info(f"加载完成，共 {len(df)} 行数据")
    logger.info(f"日期范围: {df['日期'].min()} 至 {df['日期'].max()}")

    if df.empty:
      logger.warning("未检索到任何数据")

    return df

  except Exception as e:
    logger.error("ClickHouse数据加载失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    raise


def create_wide_table(df, items):
  try:
    log_step("创建宽表")
    wide = df.pivot_table(index='日期', columns='商品编码', values='应计销量',
                          aggfunc='sum').sort_index()

    # 确保列顺序
    for it in items:
      if it not in wide.columns:
        wide[it] = np.nan
        logger.warning("成分 %s 在数据中不存在，添加空列", it)

    wide = wide[items].copy()

    # 将商品列转换为浮点数
    for it in items:
      wide[it] = pd.to_numeric(wide[it], errors='coerce')

    # 计算总量
    wide['总量'] = wide.sum(axis=1, min_count=1)  # min_count=1 确保全空行结果为NaN

    # 修复除法：先转换为浮点数避免 Decimal 异常
    for it in items:
      numerator = wide[it].astype(float)
      denominator = wide['总量'].astype(float)
      # 安全除法：分母>0时计算，否则NaN
      wide[f"{it}_占比"] = np.where(denominator > 0, numerator / denominator,
                                    np.nan)
    # ==== 修复结束 ====

    # 28日滚动均值
    for it in items:
      wide[f"{it}_占比_rollmean28"] = wide[f"{it}_占比"].rolling(28,
                                                                 min_periods=7).mean()

    wide = wide.reset_index()
    wide['weekday'] = wide['日期'].dt.weekday
    logger.info("宽表创建完成，共 %d 行", len(wide))
    return wide

  except Exception as e:
    logger.error("宽表创建失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    raise


def _last_n_weeks_mask(df_in, d, n_weeks):
  """创建近n周的日期掩码 - 与原始脚本完全一致"""
  start = d - timedelta(weeks=n_weeks)
  return (df_in['日期'] > start) & (df_in['日期'] <= d)


def cross_validate_lambda(wide, items, recent_days=28, weeks_for_dow=12,
    lambdas=None, cv_days=28):
  """交叉验证选择最佳lambda值 - 完全遵循原始脚本逻辑"""
  try:
    log_step(f"交叉验证选择lambda值 (cv_days={cv_days})")

    if lambdas is None:
      lambdas = np.round(np.arange(0.3, 0.95, 0.05), 2)
    errors = {lam: [] for lam in lambdas}

    # 检查样本量是否足够（与原始脚本完全一致）
    if len(wide) <= cv_days + 90:
      logger.warning("样本量不足，使用默认lambda值0.7")
      return 0.7, {lam: np.nan for lam in lambdas}

    # 获取验证点数量（与原始脚本完全一致）
    total_points = len(wide) - cv_days
    logger.info("开始交叉验证，共 %d 个验证点", total_points)

    # 遍历每个验证点（与原始脚本完全一致）
    for idx in range(len(wide) - cv_days, len(wide)):
      d = wide.loc[idx, '日期']
      dow = wide.loc[idx, 'weekday']

      # 进度反馈（新增，不影响核心逻辑）
      current_idx = idx - (len(wide) - cv_days)
      if current_idx % 10 == 0:
        progress = (current_idx + 1) / cv_days * 100
        logger.info("验证进度: %.1f%% (%d/%d)", progress, current_idx + 1,
                    cv_days)

      # 创建数据掩码（与原始脚本完全一致）
      recent_mask = (wide['日期'] < d) & (
            wide['日期'] >= d - timedelta(days=recent_days))
      lastN_mask = _last_n_weeks_mask(wide, d - timedelta(days=1),
                                      weeks_for_dow)

      recent = wide[recent_mask]
      lastN = wide[lastN_mask]

      # 跳过数据不足的点（与原始脚本完全一致）
      if lastN.empty or recent.empty:
        logger.debug("跳过日期 %s: 无足够历史数据", d.strftime("%Y-%m-%d"))
        continue

      # 计算星期均值（与原始脚本完全一致）
      dow_means = {}
      for it in items:
        ser = lastN[lastN['weekday'] == dow][f"{it}_占比"].dropna()
        if len(ser) == 0:
          ser = lastN[f"{it}_占比"].dropna()
        dow_means[it] = ser.mean() if len(ser) > 0 else np.nan

      # 计算近期均值（与原始脚本完全一致）
      recent_means = recent[[f"{it}_占比" for it in items]].mean(skipna=True)

      # 获取实际值（与原始脚本完全一致）
      actual = wide.loc[idx, [f"{it}_占比" for it in items]].values.astype(
        float)

      # 测试所有lambda值（与原始脚本完全一致）
      for lam in lambdas:
        preds = []
        for it in items:
          dm = dow_means.get(it, np.nan)
          # 原始脚本使用直接属性访问，改为更安全的get方法
          rm = recent_means.get(f"{it}_占比", np.nan)

          # 预测逻辑（与原始脚本完全一致）
          if np.isnan(dm) and np.isnan(rm):
            pred = np.nan
          elif np.isnan(dm):
            pred = rm
          elif np.isnan(rm):
            pred = dm
          else:
            pred = lam * dm + (1 - lam) * rm
          preds.append(pred)

        # 归一化处理（与原始脚本完全一致）
        arr = np.array(preds, dtype=float)
        arr = np.where(np.isnan(arr), 0.0, arr)
        s = arr.sum()
        if s <= 0:
          continue
        arr = arr / s

        # 计算MAE（与原始脚本完全一致）
        mask = ~np.isnan(actual)
        if mask.sum() == 0:
          continue
        err = np.abs(arr[mask] - actual[mask]).mean()
        errors[lam].append(err)

    # 计算平均误差并选择最佳lambda（与原始脚本完全一致）
    avg_err = {lam: (np.mean(v) if v else np.nan) for lam, v in errors.items()}
    best_lambda = None
    best_val = np.inf

    # 选择最佳lambda（与原始脚本完全一致）
    for lam, val in avg_err.items():
      if not np.isnan(val) and val < best_val:  # 原始脚本使用 val==val 过滤NaN
        best_lambda, best_val = lam, val

    # 后备默认值（与原始脚本完全一致）
    if best_lambda is None:
      best_lambda = 0.7
      logger.warning("未找到有效lambda，使用默认值0.7")

    logger.info("交叉验证完成，最佳lambda值: %.2f (平均误差: %.4f)", best_lambda,
                best_val)
    return best_lambda, avg_err

  except Exception as e:
    logger.error("交叉验证失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    return 0.7, {}


def predict_for_dates(wide, items, pred_dates, lam, recent_days=28,
    weeks_for_dow=12):
  """预测指定日期的占比 - 完全遵循原始脚本逻辑"""
  try:
    log_step(f"预测未来 {len(pred_dates)} 天")

    last_day = wide['日期'].max()
    logger.info("最后历史日期: %s", last_day.strftime("%Y-%m-%d"))

    # 获取历史数据（与原始脚本完全一致）
    lastN = wide[_last_n_weeks_mask(wide, last_day, weeks_for_dow)].copy()
    recent = wide[wide['日期'] > last_day - timedelta(days=recent_days)].copy()

    logger.info("使用数据范围: %s 至 %s",
                recent['日期'].min().strftime("%Y-%m-%d"),
                recent['日期'].max().strftime("%Y-%m-%d"))

    # 计算近期均值（与原始脚本完全一致）
    recent_means = recent[[f"{it}_占比" for it in items]].mean(skipna=True)

    rows = []
    for dt in pred_dates:
      dow = dt.weekday()
      dow_means = {}

      # 计算星期均值（与原始脚本完全一致）
      for it in items:
        ser = lastN[lastN['weekday'] == dow][f"{it}_占比"].dropna()
        if len(ser) == 0:
          ser = lastN[f"{it}_占比"].dropna()
        dow_means[it] = ser.mean() if len(ser) > 0 else np.nan

      # 生成预测（与原始脚本完全一致）
      preds = []
      for it in items:
        dm = dow_means.get(it, np.nan)
        rm = recent_means.get(f"{it}_占比", np.nan)

        if np.isnan(dm) and np.isnan(rm):
          pred = np.nan
        elif np.isnan(dm):
          pred = rm
        elif np.isnan(rm):
          pred = dm
        else:
          pred = lam * dm + (1 - lam) * rm
        preds.append(pred)

      # 归一化（与原始脚本完全一致）
      arr = np.array(preds, dtype=float)
      arr = np.where(np.isnan(arr), 0.0, arr)
      s = arr.sum()
      if s <= 0:
        arr = np.ones_like(arr) / len(arr)
        logger.warning("日期 %s 所有成分预测为零，使用均匀分布",
                       dt.strftime("%Y-%m-%d"))
      else:
        arr = arr / s

      # 保存结果（与原始脚本完全一致）
      row = {'日期': dt.strftime("%Y-%m-%d")}
      for it, val in zip(items, arr):
        row[f"{it}_占比预测"] = float(val)
      rows.append(row)

    logger.info("预测完成")
    return rows

  except Exception as e:
    logger.error("预测失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    raise


def diagnostic_tables(wide, items):
  """生成诊断表 - 完全遵循原始脚本逻辑"""
  try:
    log_step("生成诊断表")

    # 表1：整体均值 vs 近4周均值（与原始脚本完全一致）
    last_day = wide['日期'].max()
    overall_mean = wide[[f"{it}_占比" for it in items]].mean()
    last4_mean = wide[wide['日期'] > last_day - timedelta(weeks=4)][
      [f"{it}_占比" for it in items]].mean()

    # 修正：确保使用正确的键访问均值
    diag1 = {it: {
      "整体均值": overall_mean[f"{it}_占比"],
      "近4周均值": last4_mean[f"{it}_占比"]
    } for it in items}

    # 表2：波动性分析（与原始脚本完全一致）
    std_share = wide[[f"{it}_占比" for it in items]].std()
    cv_share = std_share / (overall_mean + 1e-9)
    diag2 = {it: {
      "占比标准差": std_share[f"{it}_占比"],
      "占比变异系数(CV)": cv_share[f"{it}_占比"]
    } for it in items}

    # 表3：周末 vs 工作日差异（与原始脚本完全一致）
    last12 = wide[wide['日期'] > last_day - timedelta(weeks=12)].copy()
    is_weekend = last12['weekday'].isin([5, 6])
    weekend_mean = last12[is_weekend][[f"{it}_占比" for it in items]].mean()
    weekday_mean = last12[~is_weekend][[f"{it}_占比" for it in items]].mean()
    diag3 = {it: {
      "工作日均值": weekday_mean[f"{it}_占比"],
      "周末均值": weekend_mean[f"{it}_占比"],
      "周末-工作日": weekend_mean[f"{it}_占比"] - weekday_mean[f"{it}_占比"]
    } for it in items}

    logger.info("诊断表生成完成")
    return diag1, diag2, diag3

  except Exception as e:
    logger.error("诊断表生成失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())
    return {}, {}, {}


def main():
  """主处理函数"""
  try:
    logger.info("启动肺片占比预测--准备接收参数")
    # 解析命令行参数
    parser = argparse.ArgumentParser(description="肺片占比预测")

    # ClickHouse 连接参数
    parser.add_argument("--ch_host", required=True, help="ClickHouse主机地址")
    parser.add_argument("--ch_port", type=int, required=True,
                        help="ClickHouse端口")
    parser.add_argument("--ch_user", required=True, help="ClickHouse用户名")
    parser.add_argument("--ch_password", required=True, help="ClickHouse密码")
    parser.add_argument("--ch_database", required=True,
                        help="ClickHouse数据库名")

    # 预测参数
    parser.add_argument("--pred_dates", required=True,
                        help="逗号分隔预测日期 (YYYY-MM-DD)")
    parser.add_argument("--items",
                        default="11002000,11003000,11004000,11005000",
                        help="逗号分隔的成分名称")
    parser.add_argument("--weeks_for_dow", type=int, default=12,
                        help="计算星期均值的周数窗口")
    parser.add_argument("--recent_days", type=int, default=28,
                        help="计算近期均值的天数窗口")
    parser.add_argument("--auto_lambda", type=int, default=1,
                        help="是否自动选择lambda（1=是，0=否）")
    parser.add_argument("--lambda_val", type=float, default=0.7,
                        help="固定lambda值（当auto_lambda=0时生效）")

    args = parser.parse_args()

    # 记录启动信息
    logger.info("启动肺片占比预测模型（数据库版）")
    logger.info("命令行参数: %s", " ".join(sys.argv))

    # 处理参数
    items = [s.strip() for s in args.items.split(",") if s.strip()]
    pred_dates = [datetime.strptime(d.strip(), "%Y-%m-%d") for d in
                  args.pred_dates.split(",") if d.strip()]

    # ClickHouse连接配置,数据查询范围取预测日期里最小的一天
    conn_params = {
      'host': args.ch_host,
      'port': args.ch_port,
      'user': args.ch_user,
      'password': args.ch_password,
      'database': args.ch_database,
      'end_date': min(pred_dates).strftime("%Y-%m-%d"),
      'items': items
    }

    logger.info("目标成分: %s", items)
    logger.info("预测日期: %s", [d.strftime("%Y-%m-%d") for d in pred_dates])
    logger.info("参数设置: weeks_for_dow=%d, recent_days=%d, auto_lambda=%d",
                args.weeks_for_dow, args.recent_days, args.auto_lambda)

    # 从ClickHouse加载数据
    raw_df = load_from_clickhouse(conn_params)

    if raw_df.empty:
      raise ValueError("从数据库加载的数据为空")

    # 创建宽表
    wide = create_wide_table(raw_df, items)

    # 选择lambda值
    if args.auto_lambda == 1:
      best_lambda, cv_errors = cross_validate_lambda(
          wide, items,
          recent_days=args.recent_days,
          weeks_for_dow=args.weeks_for_dow
      )
      lam = best_lambda
      logger.info("自动选择最佳 λ = %.2f", lam)
    else:
      lam = args.lambda_val
      logger.info("使用指定 λ = %.2f", lam)

    # 预测
    pred_result = predict_for_dates(
        wide, items, pred_dates, lam,
        recent_days=args.recent_days,
        weeks_for_dow=args.weeks_for_dow
    )

    # 生成诊断表
    # diag1, diag2, diag3 = diagnostic_tables(wide, items)

    # 构建最终结果
    # result = {
    #   "status": "success",
    #   "prediction": pred_result,
    #   "diagnostics": {
    #     "overall_vs_last4": diag1,
    #     "volatility": diag2,
    #     "weekend_vs_weekday": diag3
    #   }
    # }

    logger.info("肺片占比预测模型执行成功，开始处理返回数据")
    # 格式化预测结果（保留三位小数）
    formatted_result = []
    for item in pred_result:
      date = item.pop('日期')
      # 将日期字符串转换为 datetime 对象
      date_obj = datetime.strptime(date, '%Y-%m-%d')
      # 将 datetime 对象转换为 ISO 8601 格式的字符串
      date_iso = date_obj.isoformat() + ".000"

      for key, value in item.items():
        formatted_result.append({
          'date': date_iso,
          'itemCode': key.split('_')[0],
          'ratio': round(value, 3)
        })

    # 输出JSON结果
    print(json.dumps(formatted_result, ensure_ascii=False))


  except Exception as e:
    error_result = {
      "status": "error",
      "message": str(e),
      "traceback": traceback.format_exc()
    }
    print(json.dumps(error_result, ensure_ascii=False))
    logger.error("主流程执行失败: %s", str(e))
    logger.error("堆栈跟踪:\n%s", traceback.format_exc())


if __name__ == "__main__":
  main()
