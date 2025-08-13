package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 物流车月台时间 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeliveryPlatformRespVO {


    @Schema(description = "时间")
    private String time;

    @Schema(description = "代表门店名称")
    private List<DeliveryPlatformDetailRespVO> info;

}