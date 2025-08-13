package cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 导入配送线路方案 Request VO")
@Data
@Accessors(chain = false)
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryTempExportRespVO {

    @ExcelProperty("门店编码")
    private String storeCode;

    @ExcelProperty("门店名称")
    private String storeName;

    @ExcelProperty("发车序号")
    private Integer departSort;

    @ExcelProperty("物流车信息")
    private String logisticsVehicleInfo;

    @ExcelProperty("分拣线路")
    private Integer branchLine;

    @ExcelProperty("配送序号")
    private Integer deliveryNo;

    @ExcelProperty("配送类别")
    private String type;
}
