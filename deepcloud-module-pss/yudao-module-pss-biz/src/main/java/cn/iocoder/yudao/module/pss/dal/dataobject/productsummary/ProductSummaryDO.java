package cn.iocoder.yudao.module.pss.dal.dataobject.productsummary;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 成品产量汇总 DO
 *
 * @author 超级管理员
 */
@TableName("pss_product_summary")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSummaryDO extends BaseDO {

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
     * 版本号
     */
    private Integer version;

}