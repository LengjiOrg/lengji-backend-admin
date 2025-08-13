package cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresultdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 早配结果明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_morning_result_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeMorningResultDetailsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 早配结果单号
     */
    private String resultNo;
    /**
     * 分区
     */
    private String area;
    /**
     * 门店编码
     */
    private String storeCode;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 单价
     */
    private BigDecimal price;
    /**
     * 全天计划
     */
    private BigDecimal allDayPlan;
    /**
     * 早配计划
     */
    private BigDecimal morningPlan;
    /**
     * 门店库存
     */
    private BigDecimal storeStock;
    /**
     * 下午库存
     */
    private BigDecimal afternoonStock;
    /**
     * 减库存早配
     */
    private BigDecimal morningPlanExcludeStock;
    /**
     * 计划调整
     */
    private BigDecimal planModify;
    /**
     * 次日订货
     */
    private BigDecimal nextDayOrder;
    /**
     * 含订货早配
     */
    private BigDecimal morningPlanIncludeOrder;
    /**
     * 分拣
     */
    private Boolean isSort;
    /**
     * 实际称重量
     */
    private BigDecimal actualWeight;
    /**
     * 称重人员
     */
    private String operatorId;
    /**
     * 秤编码
     */
    private String scaleCode;
    /**
     * 下发门店
     */
    private Boolean isDistribute;
    /**
     * 版本号
     */
    private Integer version;

}