package cn.iocoder.yudao.module.pss.api.storeinfo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author cheng
 */
@Schema(description = "RPC 服务 - 门店的数据 Response DTO")
@Data
public class StoreInfoRespDto {
    /**
     * 主键
     */
    @Schema(description = "主键")
    private Long id;
    /**
     * 门店编码
     */
    @Schema(description = "门店编码")
    private String storeCode;
    /**
     * 门店名称
     */
    @Schema(description = "门店名称")
    private String storeName;
    /**
     * 开业时间
     */
    @Schema(description = "开业时间")
    private LocalDate openTime;
    /**
     * 启用时间
     */
    @Schema(description = "启用时间")
    private LocalDate beginTime;
    /**
     * 是否关店
     */
    @Schema(description = "是否关店")
    private Boolean closeStore;
    /**
     * 不计算占比
     */
    @Schema(description = "不计算占比")
    private Boolean calculateProportion;
    /**
     * 模板门店编码
     */
    @Schema(description = "模板门店编码")
    private String storeTempCode;
    /**
     * 区域
     */
    @Schema(description = "区域")
    private String region;
    /**
     * 详细地址
     */
    @Schema(description = "详细地址")
    private String address;
    /**
     * 业务人员
     */
    @Schema(description = "业务人员")
    private String businessPersonId;
    /**
     * 分区
     */
    @Schema(description = "分区")
    private String storePartition;
    /**
     * 管理区域
     */
    @Schema(description = "管理区域")
    private String regionManage;
    /**
     * 带货门店编码
     */
    @Schema(description = "带货门店编码")
    private String retailStoreCode;
    /**
     * 归属门店编码
     */
    @Schema(description = "归属门店编码")
    private String belongStoreCode;

    /**
     * 打印早配标签
     */
    @Schema(description = "打印早配标签")
    private Boolean earlyLabel;
    /**
     * 打印午配标签
     */
    @Schema(description = "打印午配标签")
    private Boolean noonLabel;
    /**
     * 店长企微账号
     */
    @Schema(description = "店长企微账号")
    private String wechatAccount;

    /**
     * 门店早配比例系数启用开关
     */
    @Schema(description = "门店早配比例系数开关")
    private Boolean morningRateFlag;

    /**
     * 门店早配比例系数
     */
    @Schema(description = "门店早配比例系数")
    private BigDecimal morningRate;
    /**
     * 版本号
     */
    @Schema(description = "版本号")
    private Integer version;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    @Schema(description = "最后更新时间")
    private LocalDateTime updateTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     * <p>
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @Schema(description = "创建者")
    private String creator;
    /**
     * 更新者，目前使用 SysUser 的 id 编号
     * <p>
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @Schema(description = "更新者")
    private String updater;

}
