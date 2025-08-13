package cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import lombok.Data;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 门店信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreInfoRespVO {

    @Schema(description = "主键")
    private Long id;

    @Schema(description = "门店编码")
    @ExcelProperty("门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    @ExcelProperty("门店名称")
    private String storeName;

    @Schema(description = "开业时间")
    @ExcelProperty("开业时间")
    private String openTime;

    @Schema(description = "启用时间")
    @ExcelProperty("启用时间")
    private String beginTime;

    @Schema(description = "是否关店")
    @ExcelProperty("是否关店")
    private String closeStore;

    @Schema(description = "不计算占比")
    @ExcelProperty("不计算占比")
    private String calculateProportion;

    @Schema(description = "模板门店编码")
    @ExcelProperty("模板门店编码")
    private String storeTempCode;

    @Schema(description = "模板门店名称")
    @ExcelProperty("模板门店名称")
    private String storeTempName;

    @Schema(description = "区域")
    @ExcelProperty("区域")
    private String region;

    @Schema(description = "详细地址")
    @ExcelProperty("详细地址")
    private String address;

    @Schema(description = "业务人员主键")
    private String businessPersonId;

    @Schema(description = "业务人员")
    @ExcelProperty("业务人员")
    private String businessPerson;

    @Schema(description = "业务人员账号")
    @ExcelProperty("业务人员账号")
    private String businessPersonAccount;

    @Schema(description = "分区")
    @ExcelProperty("分区")
    private String storePartition;

    @Schema(description = "管理区域")
    @ExcelProperty("管理区域")
    private String regionManage;

    @Schema(description = "带货门店编码")
    @ExcelProperty("带货门店编码")
    private String retailStoreCode;

    @Schema(description = "带货门店名称")
    @ExcelProperty("带货门店名称")
    private String retailStoreName;

    @Schema(description = "归属门店编码")
    @ExcelProperty("归属门店编码")
    private String belongStoreCode;

    @Schema(description = "归属门店名称")
    @ExcelProperty("归属门店名称")
    private String belongStoreName;

    @Schema(description = "打印早配标签")
    @ExcelProperty("打印早配标签")
    private String earlyLabel;

    @Schema(description = "打印午配标签")
    @ExcelProperty("打印午配标签")
    private String noonLabel;

    @Schema(description = "店长企微账号")
    @ExcelProperty("店长企微账号")
    private String wechatAccount;

    @Schema(description = "门店早配比例系数开关")
    @ExcelProperty("门店早配比例系数开关")
    private Boolean morningRateFlag;

    @Schema(description = "门店早配比例系数")
    @ExcelProperty("门店早配比例系数")
    private BigDecimal morningRate;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createTime;

    @Schema(description = "更新人")
    @ExcelProperty("更新人")
    private String updater;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private String updateTime;

}