package cn.iocoder.yudao.module.pss.constants;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * PSS 错误码枚举类
 * <p>
 * pss 系统，使用 1-024-000-000 段
 *
 * @author Administrator
 */
public interface ErrorCodeConstants {

    // ========== 采购订单管理 1-024-000-000 ==========
    ErrorCode PURCHASE_ORDER_NO_EXISTS = new ErrorCode(1_024_000_000, "生成采购订单序列号重复，请重试");
    ErrorCode PURCHASE_ORDER_NOT_EXISTS = new ErrorCode(1_024_000_001, "采购订单不存在");
    ErrorCode PURCHASE_ORDER_SUBMIT_FAIL_STATUS_NOT_IN_PURCHASE = new ErrorCode(1_024_000_002, "订单提交审核失败，原因：订单没处在请购中状态");

    // ========== 供应商管理 1-024-001-000 ==========
    ErrorCode SUPPLIER_NOT_EXISTS = new ErrorCode(1_024_001_000, "供应商不存在");
    ErrorCode SUPPLIER_CODE_EXISTS = new ErrorCode(1_024_001_001, "供应商编码已存在");

    // ========== 到货单管理 1-024-002-000 ==========
    ErrorCode PURCHASE_DELIVERY_NOT_EXISTS = new ErrorCode(1_024_002_000, "到货单不存在");
    ErrorCode PURCHASE_APPROVE_TASK_FAILED = new ErrorCode(1_024_002_001, "自动通过秤入库任务失败");
    ErrorCode PURCHASE_DELIVERY_DELETE_DISABLED = new ErrorCode(1_024_002_001, "到货单删除失败");

    // ========== 品牌字典 1-024-003-000 ==========
    ErrorCode MATERIAL_BRAND_NOT_EXISTS = new ErrorCode(1_024_003_000, "品牌字典不存在");
    ErrorCode MATERIAL_BRAND_NAME_EXISTS = new ErrorCode(1_024_003_001, "品牌名称已存在");

    // ========== 物料分类信息 1-024-004-000 ==========
    ErrorCode MATERIAL_CLASSIFICATION_NOT_EXISTS = new ErrorCode(1_024_004_000, "物料分类信息不存在");
    ErrorCode MATERIAL_CLASSIFICATION_CODE_EXISTS = new ErrorCode(1_024_004_001, "物料分类编码已存在");
    ErrorCode MATERIAL_CLASSIFICATION_NAME_EXISTS = new ErrorCode(1_024_004_002, "物料分类名称已存在");

    // ========== 物料型号字典 1-024-005-000 ==========
    ErrorCode MATERIAL_MODEL_NOT_EXISTS = new ErrorCode(1_024_005_000, "物料型号不存在");
    ErrorCode MATERIAL_MODEL_NAME_EXISTS = new ErrorCode(1_024_005_001, "型号名称已存在");

    // ========== 物料产地字典 1-024-006-000 ==========
    ErrorCode MATERIAL_ORIGIN_NOT_EXISTS = new ErrorCode(1_024_006_000, "物料产地不存在");
    ErrorCode MATERIAL_ORIGIN_NAME_EXISTS = new ErrorCode(1_024_006_001, "产地名称已存在");

    // ========== 物料规格字典 1-024-007-000 ==========
    ErrorCode MATERIAL_SPEC_NOT_EXISTS = new ErrorCode(1_024_007_000, "物料规格不存在");
    ErrorCode MATERIAL_SPEC_NAME_EXISTS = new ErrorCode(1_024_007_001, "规格名称已存在");

    // ========== 物料基础信息 1_024_008_000 ==========
    ErrorCode MATERIAL_NOT_EXISTS = new ErrorCode(1_024_008_000, "物料基础信息不存在");
    ErrorCode MATERIAL_CODE_EXISTS = new ErrorCode(1_024_008_001, "物料编码已存在");

    // ========== 物料批次记录 1_024_009_000 ==========
    ErrorCode MATERIAL_BATCH_INFO_NOT_EXISTS = new ErrorCode(1_024_009_000, "物料批次记录不存在");

    // ========== 出入库明细记录 1_024_010_000 ==========
    ErrorCode INBOUND_OUTBOUND_RECORD_NOT_EXISTS = new ErrorCode(1_024_010_000, "出入库明细记录不存在");

    // ========== 称重明细 1_024_011_000 ==========
    ErrorCode WEIGHT_DETAILS_NOT_EXISTS = new ErrorCode(1_024_011_000, "称重明细不存在");

    // ========== 秤基本信息 1_024_012_000 ==========
    ErrorCode SCALE_INFORMATION_NOT_EXISTS = new ErrorCode(1_024_012_000, "秤基本信息不存在");
    ErrorCode SCALE_CODE_EXISTS = new ErrorCode(1_024_012_001, "秤编码已存在");

    // ========== 出库申请 1_024_013_000 ==========
    ErrorCode OTHER_REQUISITION_PLAN_NOT_EXISTS = new ErrorCode(1_024_013_000, "出库申请不存在");

    // ========== 数量单位 1_024_014_000 ==========
    ErrorCode MATERIAL_UNIT_NAME_NOT_EXISTS = new ErrorCode(1_024_014_000, "数量单位不存在");
    ErrorCode MATERIAL_UNIT_NAME__EXISTS = new ErrorCode(1_024_014_001, "单位名称已存在");

    // ========== 件数单位 1_024_015_000 ==========
    ErrorCode MATERIAL_PIECES_UNIT_NAME_NOT_EXISTS = new ErrorCode(1_024_015_000, "件数单位不存在");
    ErrorCode MATERIAL_PIECES_UNIT_NAME_EXISTS = new ErrorCode(1_024_015_001, "件数单位已存在");

    // ========== 物料属性关联关系 1_024_016_000 ==========
    ErrorCode MATERIAL_RELATION_NOT_EXISTS = new ErrorCode(1_024_016_000, "物料属性关联关系不存在");

    // ========== 物料库存 1_024_017_000 ==========
    ErrorCode INVENTORY_NOT_EXISTS = new ErrorCode(1_024_017_000, "物料库存不存在");

    // ========== 仓库 1_024_018_000 ==========
    ErrorCode WAREHOUSE_NOT_EXISTS = new ErrorCode(1_024_018_000, "仓库不存在");
    ErrorCode WAREHOUSE_CODE_EXISTS = new ErrorCode(1_024_018_001, "仓库编码已存在");
    ErrorCode WAREHOUSE_NAME_EXISTS = new ErrorCode(1_024_018_002, "仓库名称已存在");

    // ========== 原材料证件信息 1_024_019_000 ==========
    ErrorCode DELIVERY_PROOF_DOCUMENT_NOT_EXISTS = new ErrorCode(1_024_019_000, "原材料证件信息不存在");

    // ========== 采购退货单 1_024_020_000 ==========
    ErrorCode PURCHASE_RETURN_NOT_EXISTS = new ErrorCode(1_024_020_000, "采购退货单不存在");

    // ========== 调拨计划单 1_024_021_000 ==========
    ErrorCode WAREHOUSE_TRANSFER_NOT_EXISTS = new ErrorCode(1_024_021_000, "调拨计划单不存在");

    // ========== 出库申请详情 1_024_022_000 ==========
    ErrorCode OTHER_REQUISITION_PLAN_DETAIL_NOT_EXISTS = new ErrorCode(1_024_022_000, "出库申请详情不存在");

    // ========== 盘点计划 1_024_023_000 ==========
    ErrorCode COUNT_PLAN_NOT_EXISTS = new ErrorCode(1_024_023_000, "盘点计划不存在");
    ErrorCode COUNT_PLAN_CREATE_FAILED = new ErrorCode(1_024_023_001, "创建盘点计划失败");
    ErrorCode GENERATE_PLAN_NO_FAILED = new ErrorCode(1_024_023_002, "生成盘点计划编号失败");
    ErrorCode COUNT_PLAN_HAS_UNFINISHED_TASK = new ErrorCode(1_024_023_003, "所选仓库已有未完结的工单，请勿重复添加！");

    // ========== 仓库盘点任务 1_024_024_000 ==========
    ErrorCode INVENTORY_COUNT_NOT_EXISTS = new ErrorCode(1_024_024_000, "仓库盘点任务不存在");

    // ========== 仓库盘点物料明细 1_024_025_000 ==========
    ErrorCode INVENTORY_COUNT_DETAILS_NOT_EXISTS = new ErrorCode(1_024_025_000, "仓库盘点物料明细不存在");

    // ========== 门店信息 1_024_026_000 ==========
    ErrorCode STORE_INFO_NOT_EXISTS = new ErrorCode(1_024_026_000, "门店信息不存在");
    ErrorCode STORE_INFO_EXISTS = new ErrorCode(1_024_026_001, "门店编码已存在");
    ErrorCode STORE_CODE_NOT_EXISTS = new ErrorCode(1_024_026_002, "门店编码【{}】不存在");
    ErrorCode STORE_NAME_DIFFERENT = new ErrorCode(1_024_026_002, "门店编码【{}】的门店名称【{}】与门店信息不一致");

    // ========== 商品信息 1_024_027_000 ==========
    ErrorCode PRODUCT_INFO_NOT_EXISTS = new ErrorCode(1_024_027_000, "商品信息不存在");
    ErrorCode PRODUCT_INFO_EXISTS = new ErrorCode(1_024_027_001, "商品编码已存在");

    // ========== 生产计划单锅参数 1_024_028_000 ==========
    ErrorCode PRODUCTION_SINGLE_POT_CONFIG_NOT_EXISTS = new ErrorCode(1_024_028_000, "生产计划单锅参数不存在");
    ErrorCode PRODUCTION_SINGLE_POT_CONFIG_EXISTS = new ErrorCode(1_024_028_001, "生产计划单锅参数已存在");

    // ========== 生产计划凑锅 1_024_029_000 ==========
    ErrorCode PRODUCTION_POT_NOT_EXISTS = new ErrorCode(1_024_029_000, "生产计划凑锅不存在");

    // ========== 生产计划凑锅详情 1_024_030_000 ==========
    ErrorCode PRODUCTION_POT_DETAILS_NOT_EXISTS = new ErrorCode(1_024_030_000, "生产计划凑锅详情不存在");

    // ========== 原材料领用计划 1_024_031_000 ==========
    ErrorCode PRODUCTION_REQUISITION_PLAN_NOT_EXISTS = new ErrorCode(1_024_031_000, "原材料领用计划不存在");

    // ========== 原材料领用计划详情 1_024_032_000 ==========
    ErrorCode PRODUCTION_REQUISITION_PLAN_DETAILS_NOT_EXISTS = new ErrorCode(1_024_032_000, "原材料领用计划详情不存在");

    // ========== 配送 1_024_032_000 ==========
    ErrorCode LOGISTICS_VEHICLE_NOT_EXISTS = new ErrorCode(1_024_033_000, "物流车信息不存在");
    ErrorCode CHOOSE_DELIVERY_PLAN_DETAIL = new ErrorCode(1_024_033_002, "配送方案详情存在数据异常");
    ErrorCode DELIVERY_PLAN_NOT_EXISTS = new ErrorCode(1_024_033_003, "配送方案不存在");
    ErrorCode DELIVERY_PLAN_STORE_ERROR = new ErrorCode(1_024_033_004, "配送方案中存在重复门店编码");
    ErrorCode DELIVERY_IMPORT_INPUT_ERROR = new ErrorCode(1_024_033_005, "无法解析数据，请使用模板导入");
    ErrorCode DELIVERY_IMPORT_TYPE_INPUT_ERROR = new ErrorCode(1_024_033_006, "导入中存在类型无法匹配");
    ErrorCode DELIVERY_IMPORT_TYPE_NOT_INPUT = new ErrorCode(1_024_033_007, "导入文件无数据，请重新导入");
    ErrorCode DELIVERY_PLATFORM_NOT_EXISTS = new ErrorCode(1_024_033_008, "物流车月台时间不存在");
    ErrorCode DELIVERY_PLAT_NOT_EXISTS = new ErrorCode(1_024_033_009, "请设置已生效配送方案");
    ErrorCode DELIVERY_PLAT_INFO_NOT_EXISTS = new ErrorCode(1_024_033_009, "当前配送方案无配送信息");
    ErrorCode DELIVERY_PLAT_EXPORT_ERROR = new ErrorCode(1_024_033_010, "物流月台车时间表导出异常");

    // ========== 早配结果 1_024_034_000 ==========
    ErrorCode DISTRIBUTE_MORNING_RESULT_NOT_EXISTS = new ErrorCode(1_024_034_000, "早配结果不存在");

    // ========== 早配结果明细 1_024_035_000 ==========
    ErrorCode DISTRIBUTE_MORNING_RESULT_DETAILS_NOT_EXISTS = new ErrorCode(1_024_035_000, "早配结果明细不存在");
    ErrorCode DISTRIBUTE_RESULT_EXPORT_FAILED = new ErrorCode(1_024_035_001, "导出失败，请稍后再试");

    // ========== 早配结果包装计划 1_024_036_000 ==========
    ErrorCode DISTRIBUTE_PACKAGE_PLAN_NOT_EXISTS = new ErrorCode(1_024_036_000, "早配结果包装计划不存在");

    // ========== 库存 1_024_037_000 ==========
    ErrorCode DAY_END_MATERIAL_GROUP_NOT_EXISTS = new ErrorCode(1_024_037_000, "日盘点物料分组不存在");
    ErrorCode MATERIAL_DAY_END_NOT_EXISTS = new ErrorCode(1_024_037_001, "仓库日盘点记录不存在");
    ErrorCode INVENTORY_DAY_SNAPSHOT_NOT_EXISTS = new ErrorCode(1_024_037_002, "物料日盘库存量快照明细不存在");
    ErrorCode INVENTORY_COUNT_GET_INFO_ERROR = new ErrorCode(1_024_037_003, "开启仓库盘点获取数据异常");
    ErrorCode GROUP_WAREHOUSE_EXISTS = new ErrorCode(1_024_037_004, "分组已绑定仓库，无法删除");
    ErrorCode DAY_END_WAREHOUSE_MATERIAL_EXISTS = new ErrorCode(1_024_037_005, "仓库编码【{}】+物料编码【{}】已存在，请勿重复添加");

    // ========== 包装计划模版信息 1_024_038_000 ==========
    ErrorCode PACKAGE_PLAN_INFO_NOT_EXISTS = new ErrorCode(1_024_038_000, "包装计划模版信息不存在");

    // ========== 午配结果 1_024_039_000 ==========
    ErrorCode DISTRIBUTE_AFTERNOON_RESULT_NOT_EXISTS = new ErrorCode(1_024_039_000, "午配结果不存在");

    // ========== 午配结果明细 1_024_040_000 ==========
    ErrorCode DISTRIBUTE_AFTERNOON_RESULT_DETAILS_NOT_EXISTS = new ErrorCode(1_024_040_000, "午配结果明细不存在");

    // ========== 九点配结果 1_024_041_000 ==========
    ErrorCode DISTRIBUTE_NINE_RESULT_NOT_EXISTS = new ErrorCode(1_024_041_000, "九点配结果不存在");
    ErrorCode DISTRIBUTE_NINE_RESULT_EXISTS = new ErrorCode(1_024_041_000, "【{}】已存在九点配，请勿重复创建");

    // ========== 九点配结果明细 1_024_042_000 ==========
    ErrorCode DISTRIBUTE_NINE_RESULT_DETAILS_NOT_EXISTS = new ErrorCode(1_024_042_000, "九点配结果明细不存在");

    // ========== 九点配调整商品编码 1_024_043_000 ==========
    ErrorCode DISTRIBUTE_NINE_MODIFY_PRODUCT_NOT_EXISTS = new ErrorCode(1_024_043_000, "九点配调整商品编码不存在");

    // ========== 九点配排除门店 1_024_044_000 ==========
    ErrorCode DISTRIBUTE_NINE_EXCLUDE_STORE_NOT_EXISTS = new ErrorCode(1_024_044_000, "九点配排除门店不存在");

    // ========== 配送线路 1_024_045_000 ==========
    ErrorCode DISTRIBUTE_LINE_NOT_EXISTS = new ErrorCode(1_024_045_000, "配送线路不存在");
    ErrorCode DISTRIBUTE_LINE_EXISTS = new ErrorCode(1_024_045_001, "同一配送类别下，不可有重复的门店编码");
    ErrorCode EARLY_MORNING_LINE_EXISTS = new ErrorCode(1_024_045_002, "早配和午配下不可有重复的门店编码");

    // ========== 入库即出库设置 1_024_046_000 ==========
    ErrorCode IN_OUT_CONFIG_NOT_EXISTS = new ErrorCode(1_024_046_000, "入库即出库设置不存在");
    ErrorCode IN_OUT_CONFIG_EXISTS = new ErrorCode(1_024_046_000, "入库即出库设置物料编码已存在");

    // ========== 分组管理 1_024_047_000 ==========
    ErrorCode GROUP_MANAGE_NOT_EXISTS = new ErrorCode(1_024_047_000, "分组名称不存在");
    ErrorCode GROUP_NAME_EXISTS = new ErrorCode(1_024_047_001, "分组名称已存在");

    // ========== 秤分组管理 1_024_048_000 ==========
    ErrorCode SCALE_GROUP_INFORMATION_NOT_EXISTS = new ErrorCode(1_024_048_000, "秤分组管理不存在");
    ErrorCode SCALE_GROUP_INFORMATION_EXISTS = new ErrorCode(1_024_048_000, "同一个分组不可被分配到多个秤中");

    // ========== 节点库存盘点明细 1_024_049_000 ==========
    ErrorCode INVENTORY_DAY_COUNT_NOT_EXISTS = new ErrorCode(1_024_049_000, "节点库存盘点明细不存在");

    // ========== 成品单个称重 1_024_050_000 ==========
    ErrorCode PRODUCT_SCALE_NOT_EXISTS = new ErrorCode(1_024_050_000, "成品单个称重不存在");

    // ========== 成品产量汇总 1_024_051_000 ==========
    ErrorCode PRODUCT_SUMMARY_NOT_EXISTS = new ErrorCode(1_024_051_000, "成品产量汇总不存在");

    // ========== 成品产量汇总明细 1_024_052_000 ==========
    ErrorCode PRODUCT_SUMMARY_DETAILS_NOT_EXISTS = new ErrorCode(1_024_052_000, "成品产量汇总明细不存在");

    // ========== 库存红黄线设置 1_024_053_000 ==========
    ErrorCode INVENTORY_LINE_SETTING_NOT_EXISTS = new ErrorCode(1_024_053_000, "库存红黄线设置不存在");
    ErrorCode INVENTORY_LINE_SETTING_EXISTS = new ErrorCode(1_024_053_001, "【{}】库存红黄线设置已存在");

    // ========== 物料转换参数 1_024_054_000 ==========
    ErrorCode MATERIAL_CONVERT_CONFIG_NOT_EXISTS = new ErrorCode(1_024_054_000, "物料转换参数不存在");
    ErrorCode MATERIAL_CONVERT_CONFIG_EXISTS = new ErrorCode(1_024_054_001, "物料编码【{}】物料转换参数已存在");
    ErrorCode MATERIAL_WAREHOUSE_CONFIG_REPEAT = new ErrorCode(1_024_054_002, "原料物料编码【{}】+仓库编码【{}】重复");
    ErrorCode MATERIAL_CONFIG_NOT_EXISTS = new ErrorCode(1_024_054_003, "【{}】未配置转换系数，请先配置");

    // ========== 配送复核 1_024_055_000 ==========
    ErrorCode DISTRIBUTE_CHECK_OVER_WEIGHT = new ErrorCode(1_024_055_000, "配送复核重量误差超过【{}】kg，请检查");
    ErrorCode DISTRIBUTE_CHECK_OVER_PERCENT = new ErrorCode(1_024_055_001, "配送复核百分比误差超过【{}】%，请检查");

    // ========== 午配库存 1_024_056_000 ==========
    ErrorCode DISTRIBUTE_AFTERNOON_INVENTORY_NOT_EXISTS = new ErrorCode(1_024_056_000, "午配库存不存在");

    // ========== 午配库存明细 1_024_057_000 ==========
    ErrorCode DISTRIBUTE_AFTERNOON_INVENTORY_DETAILS_NOT_EXISTS = new ErrorCode(1_024_057_000, "午配库存明细不存在");

}
