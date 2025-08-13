package cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresultdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 午配结果明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_afternoon_result_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeAfternoonResultDetailsDO extends BaseDO {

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
     * 早配加库存
     */
    private BigDecimal morningResultAddStock;
    /**
     * 11点销售
     */
    private BigDecimal elevenSales;
    /**
     * 午配计划
     */
    private BigDecimal afternoonPlan;
    /**
     * 计划调整
     */
    private BigDecimal planModify;
    /**
     * 下午订货
     */
    private BigDecimal afternoonOrder;
    /**
     * 含订货午配
     */
    private BigDecimal afternoonPlanIncludeOrder;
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