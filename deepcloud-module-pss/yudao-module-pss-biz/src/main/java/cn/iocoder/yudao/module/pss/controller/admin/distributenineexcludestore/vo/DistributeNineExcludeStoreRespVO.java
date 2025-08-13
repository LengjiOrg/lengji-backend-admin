package cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配排除门店 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeNineExcludeStoreRespVO {

    @Schema(description = "门店编码")
    @ExcelProperty("门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    @ExcelProperty("门店名称")
    private String storeName;

}