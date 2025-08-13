package cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 门店信息 DO
 *
 * @author 超级管理员
 */
@TableName("pss_store_info")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoreInfoDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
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
     * 业务人员
     */
    private String businessPersonId;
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
     * 归属门店编码
     */
    private String belongStoreCode;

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
     * 版本号
     */
    private Integer version;

}