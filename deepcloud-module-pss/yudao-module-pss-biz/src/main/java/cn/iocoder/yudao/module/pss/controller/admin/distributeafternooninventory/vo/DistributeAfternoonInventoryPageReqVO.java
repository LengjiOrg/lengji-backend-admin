package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配库存分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeAfternoonInventoryPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "午配库存单号")
    private String inventoryNo;

    @Schema(description = "日期起")
    private String inventoryDateStart;

    @Schema(description = "日期止")
    private String inventoryDateEnd;

}