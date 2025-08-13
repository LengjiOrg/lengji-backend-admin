package cn.iocoder.yudao.module.pss.dal.dataobject.productsummarydetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 成品产量汇总明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_product_summary_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSummaryDetailsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 生产日期
     */
    private String productionDate;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 昨日零星入库
     */
    private BigDecimal yesterdayInBound;
    /**
     * 今日零星入库
     */
    private BigDecimal todayInBound;
    /**
     * 分拣量合计
     */
    private BigDecimal distributeSummary;
    /**
     * 厂部外卖量
     */
    private BigDecimal factoryTakeout;
    /**
     * 其他领用
     */
    private BigDecimal otherRequisition;
    /**
     * 今日产量
     */
    private BigDecimal todayOutput;
    /**
     * 版本号
     */
    private Integer version;

}