package cn.iocoder.yudao.module.pss.dal.redis;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.module.pss.constants.RedisKeyConstants;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.time.LocalDateTime;


/**
 * Pss 订单序号的 Redis DAO
 *
 * @author Administrator
 */
@Repository
public class PssNoRedisDao {

    /**
     * 采购单编号的 Redis Key 前缀
     */
    public static final String PURCHASE_ORDER_NO_PREFIX = "CG";

    /**
     * 采购到货单编号的 Redis Key 前缀
     */
    public static final String PURCHASE_DELIVERY_NO_PREFIX = "DH";

    /**
     * 采购退货单编号的 Redis Key 前缀
     */
    public static final String PURCHASE_RETURN_NO_PREFIX = "TH";

    /**
     * 调拨单编号的 Redis Key 前缀
     */
    public static final String PURCHASE_TRANSFER_NO_PREFIX = "DB";

    /**
     * 出库申请单编号的 Redis Key 前缀
     */
    public static final String OTHER_REQUISITION_PLAN_NO_PREFIX = "CKSQ";

    /**
     * 仓库盘点单编号的 Redis Key 前缀
     */
    public static final String COUNT_PLAN_NO_PREFIX = "CKPD";

    /**
     * 节点盘点单编号的 Redis Key 前缀
     */
    public static final String DAY_COUNT_NO_PREFIX = "JDPD";

    /**
     * 生产计划单编号的 Redis Key 前缀
     */
    public static final String PRODUCTION_POT_NO_PREFIX = "SCJH";

    /**
     * 领用计划单编号的 Redis Key 前缀
     */
    public static final String REQUISITION_NO_PREFIX = "LYJH";

    /**
     * 早培结果单编号的 Redis Key 前缀
     */
    public static final String MORNING_RESULT_NO_PREFIX = "ZPJG";

    /**
     * 午配结果单编号的 Redis Key 前缀
     */
    public static final String AFTERNOON_RESULT_NO_PREFIX = "WPJG";

    /**
     * 九点配结果单编号的 Redis Key 前缀
     */
    public static final String NINE_RESULT_NO_PREFIX = "JDJG";

    /**
     * 成品单个称重编号的 Redis Key 前缀
     */
    public static final String PRODUCT_SCALE_NO_PREFIX = "CPCZ";

    /**
     * 配送线路方案--单据号 前缀
     */
    public static final String DELIVERY_PLAN_NO_PREFIX = "PS";

    /**
     * 午配库存编号的 Redis Key 前缀
     */
    public static final String AFTERNOON_INVENTORY_NO_PREFIX = "WPKC";

    /**
     * 厂部外卖编号的 Redis Key 前缀
     */
    public static final String FACTORY_TAKEOUT_NO_PREFIX = "CBWM";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 生成序号
     *
     * @param prefix 前缀
     * @param supplierCode 供应商编码
     * @return 序号
     */
    public String generate(String prefix, String supplierCode) {
        // 递增序号
        String noPrefix = prefix + supplierCode + DateUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
        String key = RedisKeyConstants.NO + noPrefix;
        Long no = stringRedisTemplate.opsForValue().increment(key);
        // 设置过期时间为今天剩余时间+1小时缓冲，确保当天结束前过期
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime tomorrow = now.plusDays(1).withHour(0).withMinute(0).withSecond(0);
        Duration expireTime = Duration.between(now, tomorrow).plusHours(1);
        stringRedisTemplate.expire(key, expireTime);
        return noPrefix + String.format("%02d", no);
    }

    /**
     * 生成序号
     *
     * @param supplierCode 供应商编码
     * @param materialCode 物料编码
     * @return 序号
     */
    public String generateBatchNum(String supplierCode, String materialCode) {
        // 递增序号
        String noPrefix = supplierCode + materialCode + DateUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
        String key = RedisKeyConstants.NO + noPrefix;
        Long no = stringRedisTemplate.opsForValue().increment(key);
        // 设置过期时间为今天剩余时间+1小时缓冲，确保当天结束前过期
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime tomorrow = now.plusDays(1).withHour(0).withMinute(0).withSecond(0);
        Duration expireTime = Duration.between(now, tomorrow).plusHours(1);
        stringRedisTemplate.expire(key, expireTime);
        return noPrefix + String.format("%02d", no);
    }


    /**
     * 生成序号，使用当前日期，格式为 {PREFIX} + yyyyMMdd + 2 位自增
     * 例如说：QTRK 202109 01 （没有中间空格）
     *
     * @param prefix 前缀
     * @return 序号
     */
    public String generateDeliveryPlanNo(String prefix) {
        // 递增序号
        String noPrefix = prefix + DateUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
        String key = RedisKeyConstants.NO + noPrefix;
        Long no = stringRedisTemplate.opsForValue().increment(key);
        // 设置过期时间为今天剩余时间+1小时缓冲，确保当天结束前过期
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime tomorrow = now.plusDays(1).withHour(0).withMinute(0).withSecond(0);
        Duration expireTime = Duration.between(now, tomorrow).plusHours(1);
        stringRedisTemplate.expire(key, expireTime);
        return noPrefix + String.format("%02d", no);
    }

}
