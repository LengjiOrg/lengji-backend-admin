package cn.iocoder.yudao.module.pss.dal.dataobject.logisticsvehicle;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 物流车信息 DO
 *
 * @author 超级管理员
 */
@TableName("pss_logistics_vehicle")
@KeySequence("pss_logistics_vehicle_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogisticsVehicleDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 车牌号
     */
    private String plateNumber;
    /**
     * 驾驶员
     */
    private String driver;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 版本号
     */
    private Integer version;

}