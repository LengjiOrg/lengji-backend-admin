package cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorder;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 采购订单DO
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("pss_purchase_order")
public class PurchaseOrderDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("order_no")
    private String orderNo;

    @TableField("order_date")
    private String orderDate;

    @TableField("order_type")
    private String orderType;

    @TableField("supplier_code")
    private String supplierCode;

    @TableField("process_instance_id")
    private String processInstanceId;

    @TableField("audit_status")
    private Integer auditStatus;

    @TableField("state")
    private String state;

    @TableField("settlement_type")
    private String settlementType;

    /**
     * 版本号
     */
    private Integer version;

}
