package cn.iocoder.yudao.module.pss.dal.dataobject.supplierattachment;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 供应商资质文件DO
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
@TableName("pss_supplier_attachment")
public class SupplierAttachmentDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "资质名称")
    private String qualificationName;

    @Schema(description = "有效期")
    private String expirationDate;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "附件")
    private String attachment;

    @Schema(description = "版本号")
    private Integer version;

}
