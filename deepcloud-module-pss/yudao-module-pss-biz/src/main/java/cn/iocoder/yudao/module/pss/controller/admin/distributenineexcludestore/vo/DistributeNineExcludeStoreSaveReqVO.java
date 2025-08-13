package cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配排除门店新增/修改 Request VO")
@Data
public class DistributeNineExcludeStoreSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "九点配结果单号")
    private String resultNo;

    @Schema(description = "排除门店编码")
    private String storeCode;

}