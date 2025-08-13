package cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配排除门店分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeNineExcludeStoreReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "九点配结果单号")
    private String resultNo;

    @Schema(description = "排除门店编码")
    private String storeCode;

    @Schema(description = "排除门店名称")
    private String storeName;

}