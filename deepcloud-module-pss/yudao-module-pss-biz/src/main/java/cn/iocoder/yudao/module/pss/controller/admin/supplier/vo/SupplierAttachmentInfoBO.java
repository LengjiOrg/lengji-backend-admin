package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Data
public class SupplierAttachmentInfoBO {

    @Schema(description = "有效期")
    private String expirationDate;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "附件")
    private String [] attachment;

}