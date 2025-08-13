package cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplatform;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 物流车月台时间 DO
 *
 * @author 超级管理员
 */
@TableName("pss_delivery_platform")
@KeySequence("pss_delivery_platform_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPlatformDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 晨配时间
     */
    private String morningTime;
    /**
     * 早配时间
     */
    private String earlyTime;
    /**
     * 午配时间
     */
    private String noonTime;
    /**
     * 版本号
     */
    private Integer version;

}