package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 供应商资质文件
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierAttachmentVO {

    @Schema(description = "资质名称")
    private String qualificationName;

    @Schema(description = "资质详情")
    private List<SupplierAttachmentInfoBO> attachmentInfoBOList;

}
