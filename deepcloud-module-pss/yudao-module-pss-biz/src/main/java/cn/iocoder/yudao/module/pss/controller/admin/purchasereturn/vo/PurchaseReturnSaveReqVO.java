package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 采购退货单新增/修改 Request VO")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseReturnSaveReqVO extends PurchaseReturnBatchInfoVO {

    @Schema(description = "采购退货单id")
    private Integer id;

    @Schema(description = "采购退货批次数据")
    private List<PurchaseReturnBatchInfoVO> batchInfoVOList;

}