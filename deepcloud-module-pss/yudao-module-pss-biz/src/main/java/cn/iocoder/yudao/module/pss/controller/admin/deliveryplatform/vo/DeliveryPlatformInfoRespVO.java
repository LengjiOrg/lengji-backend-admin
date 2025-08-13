package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 物流车月台时间 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeliveryPlatformInfoRespVO {


    @Schema(description = "时间")
    private List<String> time;

    @Schema(description = "代表门店名称")
    private List<DeliveryPlatformDetailRespVO> info;


}
