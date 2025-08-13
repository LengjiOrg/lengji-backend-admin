package cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 日盘点物料分组新增/修改 Request VO")
@Data
public class DayEndMaterialGroupSaveReqVO extends DayEndMaterialGroupVO{

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "仓库物料分组列表")
    private List<DayEndMaterialGroupVO> groupVOList;

}