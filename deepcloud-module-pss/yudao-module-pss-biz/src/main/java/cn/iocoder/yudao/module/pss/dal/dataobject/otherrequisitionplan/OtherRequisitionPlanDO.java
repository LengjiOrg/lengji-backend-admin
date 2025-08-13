package cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplan;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 其他物料出库计划 DO
 *
 * @author 超级管理员
 */
@TableName("pss_other_requisition_plan")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtherRequisitionPlanDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "申请单号")
    private String requisitionNo;

    @Schema(description = "计划出库日期")
    private String businessDate;

    @Schema(description = "申请部门")
    private String applicantDepartment;

    @Schema(description = "出库类型")
    private String requisitionType;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "版本号")
    private Integer version;

}