package cn.iocoder.yudao.module.pss.dal.dataobject.distributeline;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 配送线路 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_line")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeLineDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 配送类别:1晨配;2早配;3午配;4九点配
     */
    private Integer type;
    /**
     * 分栋路线
     */
    private Integer branchLine;
    /**
     * 门店编码
     */
    private String storeCode;
    /**
     * 配送序号
     */
    private Integer deliveryNo;
    /**
     * 发车序号
     */
    private Integer departSort;
    /**
     * 物流车信息
     */
    private String logisticsVehicleInfo;
    /**
     * 数据来源,1:配送线路方案;2:配送线路
     */
    private String sourceFlag;
    /**
     * 版本号
     */
    private Integer version;

}