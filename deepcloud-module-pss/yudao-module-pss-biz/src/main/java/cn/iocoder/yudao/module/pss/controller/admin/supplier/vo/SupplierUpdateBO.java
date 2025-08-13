package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 供应商
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
public class SupplierUpdateBO {

    @NotNull(message = "供应商id")
    @Schema(description = "供应商id")
    private Long id;

    @NotNull(message = "供应商编码不能为空")
    @Schema(description = "供应商编码")
    private String code;

    @NotNull(message = "供应商名称不能为空")
    @Schema(description = "供应商名称")
    private String name;

    @NotNull(message = "所属分类不能为空")
    @Schema(description = "所属分类")
    private String category;

    @NotNull(message = "供应商类型不能为空")
    @Schema(description = "供应商类型")
    private String type;

    @NotNull(message = "启用状态不能为空")
    @Schema(description = "启用状态")
    private String isActive;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "类别")
    @NotNull(message = "类别不能为空")
    private String property;

    @Schema(description = "曾用名")
    private String originName;

    @Schema(description = "入库配置")
    private String inboundConfig;

    @Schema(description = "供应商联系人")
    private List<SupplierContactBO> supplierContactBOList;

    @Schema(description = "供应商资质文件")
    private List<SupplierAttachmentBO> supplierAttachmentBOList;

}
