package cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresult;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 午配结果 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_afternoon_result")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeAfternoonResultDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 午配结果单号
     */
    private String resultNo;
    /**
     * 日期
     */
    private String resultDate;
    /**
     * 午配计划金额合计
     */
    private BigDecimal afternoonPlanTotalAmount;
    /**
     * 计划调整金额合计
     */
    private BigDecimal planModifyTotalAmount;
    /**
     * 下午订货金额合计
     */
    private BigDecimal afternoonOrderTotalAmount;
    /**
     * 含订货午配金额合计
     */
    private BigDecimal afternoonPlanIncludeOrderTotalAmount;
    /**
     * 版本号
     */
    private Integer version;

}