package cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 仓库日盘点记录 DO
 *
 * @author 超级管理员
 */
@TableName("pss_material_day_end")
@Data
public class MaterialDayEndDO extends BaseDO {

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
     * 物料编码
     */
    private String materialCode;
    /**
     * 仓库编号
     */
    private String warehouseNo;
    /**
     * 分组id
     */
    private Integer groupId;
    /**
     * 当前业务日期
     */
    private LocalDate businessDate;
    /**
     * 日盘截止日期
     */
    private LocalDate endDate;
    /**
     * 操作秤编号
     */
    private String scaleCode;
    /**
     * 日盘操作时间
     */
    private LocalDateTime operationTime;
}