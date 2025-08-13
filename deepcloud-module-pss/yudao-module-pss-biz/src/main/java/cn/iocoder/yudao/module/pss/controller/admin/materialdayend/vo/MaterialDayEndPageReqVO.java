package cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库日盘点记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialDayEndPageReqVO extends PageParam {

    @Schema(description = "盘点分组")
    private String groupName;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "日盘开始日期")
    private String endStartDate;

    @Schema(description = "日盘结束日期")
    private String endEndDate;

    @Schema(description = "盘点开始时间")
    private String operationStartTime;

    @Schema(description = "盘点结束时间")
    private String operationEndTime;

}