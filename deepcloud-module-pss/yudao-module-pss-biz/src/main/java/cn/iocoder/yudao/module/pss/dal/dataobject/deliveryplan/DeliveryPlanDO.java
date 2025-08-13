package cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 配送方案 DO
 *
 * @author 超级管理员
 */
@TableName("pss_delivery_plan")
@KeySequence("pss_delivery_plan_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPlanDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 定制日期
     */
    private LocalDate customTime;
    /**
     * 单据号
     */
    private String receiptNo;
    /**
     * 备注
     */
    private String notes;
    /**
     * 生效状态
     */
    private Integer state;
    /**
     * 版本号
     */
    private Integer version;

}