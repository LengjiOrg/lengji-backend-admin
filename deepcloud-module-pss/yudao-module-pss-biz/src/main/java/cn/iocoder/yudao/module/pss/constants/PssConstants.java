package cn.iocoder.yudao.module.pss.constants;

/**
 * PSS 常量
 *
 * @author Administrator
 */
public interface PssConstants {

    public static final String PURCHASE_FRESH_TYPE = "purchase_fresh_type";

    public static final String PURCHASE_ORIGIN_TYPE = "purchase_origin_type";

    public static final String DELIVERY_PROOF_DOCUMENT = "delivery_proof_document";

    public static final String DISTRIBUTE_CHECK_CONFIG = "distribute_check_config";

    public static final String DELIVERY_TYPE = "delivery_type";

    public static final String DELIVERY_DEAL = "处理";

    public static final String DELIVERY_DELETE = "删除";

    public static final String DELIVERY_IN_WAREHOUSE = "秤入库";

    public static final String DELIVERY_IN_WAREHOUSE_ROLE = "秤操作员";

    public static final String PURCHASE_ORDER = "采购订单";

    public static final String PURCHASE_DELIVERY_PROOF = "原材料证件信息";
    // 出库类型 - 2
    public static final String OUT_BOUND_RECORD_TYPE = "2";
    // 晨配
    public static final String MORNING_TIME = "01:15,01:30,01:45,02:00,02:15";
    // 早配
    public static final String EARLY_TIME = "05:00,05:12,05:24,05:36,05:48,06:00";
    // 午配
    public static final String NOON_TIME = "12:30,12:38,12:46,12:54,13:02,13:10";

    /**
     * 配送线路数据来源
     * 1:配送方案
     * 2:配送线路
     */
    public static final String SOURCE_FLAG_DELIVERY_PLAN = "1";
    public static final String SOURCE_FLAG_DISTRIBUTE_LINE = "2";


}
