package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeMorningResultPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "早配结果单号")
    private String resultNo;

    @Schema(description = "日期起")
    private String resultDateStart;

    @Schema(description = "日期止")
    private String resultDateEnd;

}