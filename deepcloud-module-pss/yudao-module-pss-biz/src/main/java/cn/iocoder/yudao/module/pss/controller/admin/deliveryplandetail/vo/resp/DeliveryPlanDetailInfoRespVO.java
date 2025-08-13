package cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 配送方案详情 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeliveryPlanDetailInfoRespVO {

    @Schema(description = "门店编码")
    @ExcelProperty("门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    @ExcelProperty("门店名称")
    private String storeName;

    @Schema(description = "发车序号")
    @ExcelProperty("发车序号")
    private Integer departSort;

    @Schema(description = "物流车信息")
    @ExcelProperty("物流车信息")
    private String logisticsVehicleInfo;

    @Schema(description = "分拣路线")
    @ExcelProperty("分拣路线")
    private Integer branchLine;

    @Schema(description = "配送序号")
    @ExcelProperty("配送序号")
    private Integer deliveryNo;

    @Schema(description = "配送类型")
    private Integer type;

    @Schema(description = "打印早配标签")
    private Boolean earlyLabel;

    @Schema(description = "打印午配标签")
    private Boolean noonLabel;

    @Schema(description = "打印方干标签")
    private Boolean fangGanLabel;

    @Schema(description = "打印萝卜标签")
    private Boolean radishLabel;

    @Schema(description = "打印豆角标签")
    private Boolean greenBeansLabel;
}
