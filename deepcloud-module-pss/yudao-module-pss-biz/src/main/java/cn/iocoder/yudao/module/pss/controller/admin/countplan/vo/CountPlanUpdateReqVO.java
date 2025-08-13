package cn.iocoder.yudao.module.pss.controller.admin.countplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 盘点任务更新 Request VO")
@Data
public class CountPlanUpdateReqVO {

    @Schema(description = "工作流编号")
    private String processInstanceId;

    @Schema(description = "盘点仓库")
    private List<String> warehouseNoList;

}