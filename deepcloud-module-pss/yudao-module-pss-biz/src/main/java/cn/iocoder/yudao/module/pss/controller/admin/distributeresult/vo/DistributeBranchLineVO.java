package cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Response VO")
@Data
public class DistributeBranchLineVO {

    @Schema(description = "配送类型")
    private Integer distributeType;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "线路集合")
    private List<Integer> lines;
}