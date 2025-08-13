package cn.iocoder.yudao.module.pss.controller.admin.countplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 盘点计划新增/修改 Request VO")
@Data
public class CountPlanSaveReqVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "盘点日期")
    private Date planDate;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "盘点仓库")
    private List<String> warehouseNoList;

}