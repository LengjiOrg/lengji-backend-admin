package cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果包装计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributePackagePlanReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "早配结果单号")
    private String morningResultNo;

}