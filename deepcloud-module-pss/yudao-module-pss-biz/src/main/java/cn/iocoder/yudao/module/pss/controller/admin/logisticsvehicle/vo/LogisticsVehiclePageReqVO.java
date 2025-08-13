package cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 物流车信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LogisticsVehiclePageReqVO extends PageParam {

    @Schema(description = "车牌号")
    private String plateNumber;

    @Schema(description = "驾驶员")
    private String driver;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "是否分页")
    private Boolean choosePage;
}