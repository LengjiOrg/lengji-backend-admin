package cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo;

import cn.iocoder.yudao.module.pss.controller.admin.materialrawconvertconfig.vo.MaterialRawConvertConfigSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 半成品转换参数新增/修改 Request VO")
@Data
public class MaterialConvertConfigSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "成品物料编码")
    private String finalMaterialCode;

    @Schema(description = "半成品物料编码")
    private String semiMaterialCode;

    @Schema(description = "半成品仓库编码")
    private String semiWarehouseNo;

    @Schema(description = "半成品转换成品系数")
    private BigDecimal semiFinalConvertCoefficient;

    @Schema(description = "半成品与成品生产间隔天数(天)")
    private BigDecimal semiFinalProductionGap;

    @Schema(description = "原料参数信息")
    private List<MaterialRawConvertConfigSaveReqVO> rawConvertConfigList;

}