package cn.iocoder.yudao.module.pss.dal.dataobject.distributecheck;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 分拣与复核差异 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_check")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeCheckDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 日期
     */
    private String resultDate;
    /**
     * 配送类别:1晨配;2早配;3午配;4九点配
     */
    private Integer type;
    /**
     * 门店编码
     */
    private String storeCode;
    /**
     * 车重量
     */
    private BigDecimal carWeight;
    /**
     * 盒重量
     */
    private BigDecimal boxWeight;
    /**
     * 盒数量
     */
    private BigDecimal boxPiecesQty;
    /**
     * 净重量
     */
    private BigDecimal netWeight;
    /**
     * 单品重量
     */
    private String scaleCode;
    /**
     * 差异
     */
    private String operatorId;
    /**
     * 版本号
     */
    private Integer version;

}