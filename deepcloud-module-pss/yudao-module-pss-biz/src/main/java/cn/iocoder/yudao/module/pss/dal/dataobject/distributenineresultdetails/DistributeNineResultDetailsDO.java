package cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresultdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 九点配结果明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_nine_result_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeNineResultDetailsDO extends BaseDO {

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
     * 调整后早配
     */
    private BigDecimal morningPlanAfterModify;
    /**
     * 新店计划
     */
    private BigDecimal newStorePlan;
    /**
     * 分配比例
     */
    private BigDecimal distributeRatio;
    /**
     * 合计订货
     */
    private BigDecimal totalOrder;
    /**
     * 含订货早配
     */
    private BigDecimal morningPlanIncludeOrder;
    /**
     * 九点配
     */
    private BigDecimal ninePlan;
    /**
     * 最小配量
     */
    private BigDecimal minimumWeight;
    /**
     * 早配分拣
     */
    private Boolean morningIsSort;
    /**
     * 早配实际称重量
     */
    private BigDecimal morningActualWeight;
    /**
     * 早配称重人员
     */
    private String morningOperatorId;
    /**
     * 早配秤编码
     */
    private String morningScaleCode;
    /**
     * 早配下发门店
     */
    private Boolean morningIsDistribute;
    /**
     * 九点配分拣
     */
    private Boolean nineIsSort;
    /**
     * 九点配实际称重量
     */
    private BigDecimal nineActualWeight;
    /**
     * 九点配称重人员
     */
    private String nineOperatorId;
    /**
     * 九点配秤编码
     */
    private String nineScaleCode;
    /**
     * 九点配下发门店
     */
    private Boolean nineIsDistribute;
    /**
     * 版本号
     */
    private Integer version;

}