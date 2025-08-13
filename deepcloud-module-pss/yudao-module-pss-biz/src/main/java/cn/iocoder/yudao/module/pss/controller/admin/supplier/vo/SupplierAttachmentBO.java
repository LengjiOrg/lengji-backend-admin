package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Data
public class SupplierAttachmentBO {

    @Schema(description = "资质名称")
    private String qualificationName;

    @Schema(description = "资质详情")
    private List<SupplierAttachmentInfoBO> attachmentInfoBOList;
}