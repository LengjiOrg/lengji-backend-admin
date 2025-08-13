package cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplandetail;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

/**
 * 出库申请详情 DO
 *
 * @author 超级管理员
 */
@TableName("pss_other_requisition_plan_detail")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtherRequisitionPlanDetailDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "申请单号")
    private String requisitionNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "申请数量")
    private BigDecimal plannedQty;

    @Schema(description = "申请件数")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "已领数量")
    private BigDecimal actualQty;

    @Schema(description = "已领件数")
    private BigDecimal actualPiecesQty;

    @Schema(description = "完结状态")
    private String storeStatus;

    @Schema(description = "版本号")
    private Integer version;

}