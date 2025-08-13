package cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 出入库明细记录 DO
 *
 * @author 超级管理员
 */
@TableName("pss_inbound_outbound_record")
@KeySequence("pss_inbound_outbound_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InboundOutboundRecordDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料批次号
     */
    private String batchNum;
    /**
     * 仓库编号
     */
    private String warehouseNo;
    /**
     * 出入库数量
     */
    private BigDecimal quantity;
    /**
     * 出入库件数
     */
    private BigDecimal piecesQty;
    /**
     * 业务类别
     */
    private String businessType;
    /**
     * 来源单据号
     */
    private String sourceNo;
    /**
     * 业务描述
     */
    private String description;
    /**
     * 业务发生时间
     */
    private LocalDateTime operationTime;
    /**
     * 版本号
     */
    private Integer version;
    /**
     * 员工编号
     */
    private String userNo;
    /**
     * 秤编码
     */
    private String scaleCode;

}