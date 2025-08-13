package cn.iocoder.yudao.module.pss.dal.dataobject.countplan;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

/**
 * 盘点计划 DO
 *
 * @author 超级管理员
 */
@TableName("pss_count_plan")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountPlanDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 工单编号
     */
    private String planNo;
    /**
     * 盘点日期
     */
    private Date planDate;
    /**
     * 启动盘点时间
     */
    private Date countStartTime;
    /**
     * 备注
     */
    private String description;
    /**
     * 盘点状态
     */
    private String state;
    /**
     * 工作流编号
     */
    private String processInstanceId;
    /**
     * 工作流状态
     */
    private Integer auditStatus;
    /**
     * 历史工作流编号
     */
    private String originProcessInstanceId;
    /**
     * 版本号
     */
    private Integer version;

}