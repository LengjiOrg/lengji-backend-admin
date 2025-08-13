package cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 配送方案详情 DO
 *
 * @author 超级管理员
 */
@TableName("pss_delivery_plan_detail")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPlanDetailDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 配送方案id
     */
    private Integer deliveryPlanId;
    /**
     * 类型1晨配2早配3午配4九点配
     */
    private Integer type;
    /**
     * 门店编码
     */
    private String storeCode;
    /**
     * 门店名称
     */
    private String storeName;
    /**
     * 发车序号
     */
    private Integer departSort;
    /**
     * 物流车信息
     */
    private String logisticsVehicleInfo;
    /**
     * 分拣路线
     */
    private Integer branchLine;
    /**
     * 配送序号
     */
    private Integer deliveryNo;
    /**
     * 版本号
     */
    private Integer version;

}