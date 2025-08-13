package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Request VO")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DistributeCheckScaleInfoVO {

    @Schema(description = "配送类型")
    private Integer type;

    @Schema(description = "配送类型")
    private String typeName;

    @Schema(description = "门店明细")
    private List<DistributeCheckScaleStoreInfoVO> storeInfoVOList;

}