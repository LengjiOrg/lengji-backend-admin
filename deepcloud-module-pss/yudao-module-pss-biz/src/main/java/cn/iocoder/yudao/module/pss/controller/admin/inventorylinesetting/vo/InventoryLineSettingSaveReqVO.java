package cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 库存红黄线设置新增/修改 Request VO")
@Data
public class InventoryLineSettingSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "库存黄线（天）")
    private Integer yellowLine;

    @Schema(description = "库存红线（天）")
    private Integer redLine;

    @Schema(description = "库存红黄线设置")
    private List<InventoryLineSettingSaveReqVO> settingList;

}