package cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * @author cheng
 */
@Data
public class StoreInfoAllRespVO {

    /**
     * 主键
     */
    private Long id;
    /**
     * 门店编码
     */
    private String storeCode;
    /**
     * 门店名称
     */
    private String storeName;
    /**
     * 开业时间
     */
    private String openTime;
    /**
     * 启用时间
     */
    private String beginTime;
    /**
     * 是否关店
     */
    private Boolean closeStore;
    /**
     * 不计算占比
     */
    private Boolean calculateProportion;
    /**
     * 模板门店编码
     */
    private String storeTempCode;
    /**
     * 区域
     */
    private String region;
    /**
     * 详细地址
     */
    private String address;
    /**
     * 业务人员主键
     */
    private String businessPersonId;
    /**
     * 业务人员昵称
     */
    private String businessPerson;
    /**
     * 业务人员账号
     */
    private String businessPersonAccount;
    /**
     * 分区
     */
    private String storePartition;
    /**
     * 管理区域
     */
    private String regionManage;
    /**
     * 带货门店编码
     */
    private String retailStoreCode;
    /**
     * 带货门店名称
     */
    private String retailStoreName;
    /**
     * 归属门店编码
     */
    private String belongStoreCode;
    /**
     * 归属门店名称
     */
    private String belongStoreName;
    /**
     * 打印早配标签
     */
    private Boolean earlyLabel;
    /**
     * 打印午配标签
     */
    private Boolean noonLabel;
    /**
     * 店长企微账号
     */
    private String wechatAccount;

    /**
     * 门店早配比例系数启用开关
     */
    private Boolean morningRateFlag;

    /**
     * 门店早配比例系数
     */
    private BigDecimal morningRate;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 更新人
     */
    private String updater;
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
