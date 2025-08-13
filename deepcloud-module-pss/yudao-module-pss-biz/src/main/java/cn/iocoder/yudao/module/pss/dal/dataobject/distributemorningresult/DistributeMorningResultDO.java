package cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresult;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 早配结果 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_morning_result")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeMorningResultDO extends BaseDO {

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
     * 日期
     */
    private String resultDate;
    /**
     * 全天计划金额合计
     */
    private BigDecimal allDayPlanTotalAmount;
    /**
     * 早配计划金额合计
     */
    private BigDecimal morningPlanTotalAmount;
    /**
     * 库存金额合计
     */
    private BigDecimal storeStockTotalAmount;
    /**
     * 减库存早配金额合计
     */
    private BigDecimal morningPlanExcludeStockTotalAmount;
    /**
     * 计划调整金额合计
     */
    private BigDecimal planModifyTotalAmount;
    /**
     * 次日订货金额合计
     */
    private BigDecimal nextDayOrderTotalAmount;
    /**
     * 含订货早配金额合计
     */
    private BigDecimal morningPlanIncludeOrderTotalAmount;
    /**
     * 版本号
     */
    private Integer version;

}