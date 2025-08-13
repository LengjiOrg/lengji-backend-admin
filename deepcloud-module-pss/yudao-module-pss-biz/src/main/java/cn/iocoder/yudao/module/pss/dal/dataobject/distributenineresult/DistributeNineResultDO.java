package cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 九点配结果 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_nine_result")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeNineResultDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 九点配结果单号
     */
    private String resultNo;
    /**
     * 早配日期
     */
    private String resultDate;
    /**
     * 商品批量调整比例
     */
    private BigDecimal batchModifyRatio;
    /**
     * 含订货早配金额合计
     */
    private BigDecimal morningPlanIncludeOrderTotalAmount;
    /**
     * 九点配金额合计
     */
    private BigDecimal ninePlanTotalAmount;
    /**
     * 版本号
     */
    private Integer version;

}