package cn.iocoder.yudao.module.pss.dal.dataobject.suppliercontact;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 供应商联系人DO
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
@TableName("pss_supplier_contact")
public class SupplierContactDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("supplier_code")
    private String supplierCode;

    @TableField("name")
    private String name;

    @TableField("phone")
    private String phone;

    @TableField("mobile_phone")
    private String mobilePhone;

    /**
     * 版本号
     */
    private Integer version;

}
