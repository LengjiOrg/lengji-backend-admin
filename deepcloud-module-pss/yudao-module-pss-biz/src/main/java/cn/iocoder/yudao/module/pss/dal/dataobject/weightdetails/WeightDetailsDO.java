package cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 称重明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_weight_details")
@KeySequence("pss_weight_details_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeightDetailsDO extends BaseDO {

    /**
     * Id
     */
    @TableId
    private Integer id;
    /**
     * 版本号
     */
    private Integer version;
    /**
     * 来源单据号
     */
    private String sourceNo;
    /**
     * 净重量
     */
    private BigDecimal netWeight;
    /**
     * 件数
     */
    private BigDecimal piecesQty;
    /**
     * 推车皮重
     */
    private BigDecimal tareTrolley;
    /**
     * 包装皮重
     */
    private BigDecimal tarePackage;
    /**
     * 秤台编码
     */
    private String scaleCode;
    /**
     * 称重时间
     */
    private LocalDateTime scaleTime;
    /**
     * 操作员编号
     */
    private String operatorId;

}