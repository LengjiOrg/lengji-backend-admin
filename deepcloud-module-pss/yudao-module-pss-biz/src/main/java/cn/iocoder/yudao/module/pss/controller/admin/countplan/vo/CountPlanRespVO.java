package cn.iocoder.yudao.module.pss.controller.admin.countplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 盘点计划 Response VO")
@Data
public class CountPlanRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "工单编号")
    private String planNo;

    @Schema(description = "盘点日期")
    private String planDate;

    @Schema(description = "盘点仓库")
    private String warehouseNos;

    @Schema(description = "盘点仓库")
    private String warehouseNames;

    @Schema(description = "启动盘点时间")
    private String countStartTime;

    @Schema(description = "盘点状态")
    private String state;

    @Schema(description = "盘点状态")
    private String stateName;

    @Schema(description = "审核状态")
    private Integer auditStatus;

    @Schema(description = "审核状态")
    private String auditStatusName;

    @Schema(description = "工作流编号")
    private String processInstanceId;

    @Schema(description = "历史工作流编号")
    private String originProcessInstanceId;

    @Schema(description = "审核按钮状态")
    private Boolean auditButtonFlag;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String updateTime;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String createTime;

    @Schema(description = "物料盘点明细")
    private List<InventoryCountDetailsRespVO> detailsRespVOList;

}