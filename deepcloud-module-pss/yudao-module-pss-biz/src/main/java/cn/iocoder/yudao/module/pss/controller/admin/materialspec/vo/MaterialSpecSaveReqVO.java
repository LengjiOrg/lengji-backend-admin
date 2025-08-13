package cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料规格字典新增/修改 Request VO")
@Data
public class MaterialSpecSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "规格名称")
    private String spec;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}