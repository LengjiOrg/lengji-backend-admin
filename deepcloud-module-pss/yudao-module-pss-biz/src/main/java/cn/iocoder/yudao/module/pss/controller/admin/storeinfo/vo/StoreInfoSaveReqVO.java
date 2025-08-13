package cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 门店信息新增/修改 Request VO")
@Data
public class StoreInfoSaveReqVO {

    @Schema(description = "主键")
    private Long id;

    @Schema(description = "门店编码")
    @NotEmpty(message = "门店编码不能为空")
    private String storeCode;

    @Schema(description = "门店名称")
    @NotEmpty(message = "门店名称不能为空")
    private String storeName;

    @Schema(description = "开业时间")
    private LocalDate openTime;

    @Schema(description = "启用时间")
    private LocalDate beginTime;

    @Schema(description = "是否关店")
    @NotNull(message = "是否关店不能为空")
    private Boolean closeStore;

    @Schema(description = "不计算占比")
    @NotNull(message = "不计算占比不能为空")
    private Boolean calculateProportion;

    @Schema(description = "模板门店编码")
    private String storeTempCode;

    @Schema(description = "区域")
    @NotEmpty(message = "区域不能为空")
    private String region;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "业务人员主键")
    private String businessPersonId;

    @Schema(description = "分区")
    private String storePartition;

    @Schema(description = "管理区域")
    private String regionManage;

    @Schema(description = "带货门店编码")
    private String retailStoreCode;

    @Schema(description = "归属门店编码")
    private String belongStoreCode;

    @Schema(description = "打印早配标签")
    @NotNull(message = "打印早配标签不能为空")
    private Boolean earlyLabel;

    @Schema(description = "打印午配标签")
    @NotNull(message = "打印午配标签不能为空")
    private Boolean noonLabel;

    @Schema(description = "店长企微账号")
    private String wechatAccount;

    @Schema(description = "门店早配比例系数开关")
    private Boolean morningRateFlag;

    @Schema(description = "门店早配比例系数")
    private BigDecimal morningRate;

}