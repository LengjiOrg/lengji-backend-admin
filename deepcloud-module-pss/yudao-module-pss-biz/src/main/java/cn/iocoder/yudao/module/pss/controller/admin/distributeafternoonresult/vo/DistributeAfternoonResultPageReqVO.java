package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配结果分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeAfternoonResultPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "日期起")
    private String resultDateStart;

    @Schema(description = "日期止")
    private String resultDateEnd;

}