package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请详情分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OtherRequisitionPlanDetailReqVO extends PageParam {

    @Schema(description = "申请单号")
    private String requisitionNo;

}