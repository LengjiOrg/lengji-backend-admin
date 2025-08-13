package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 供应商
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "供应商编码")
    private String code;

    @Schema(description = "供应商名称")
    private String name;

    @Schema(description = "所属分类")
    private String category;

    @Schema(description = "启用状态")
    private String isActive;

    @Schema(description = "合作周期")
    private String type;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "类别")
    private String property;

    @Schema(description = "曾用名")
    private String originName;

    @Schema(description = "入库配置")
    private String inboundConfig;

    @Schema(description = "供应商联系人")
    private List<SupplierContactVO> supplierContactVOList;

    @Schema(description = "供应商资质文件")
    private List<SupplierAttachmentVO> supplierAttachmentVOList;

}
