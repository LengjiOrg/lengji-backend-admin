package cn.iocoder.yudao.module.pss.dal.dataobject.supplier;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 供应商DO
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("pss_supplier")
public class SupplierDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "供应商编号")
    private String code;

    @Schema(description = "供应商名称")
    private String name;

    @Schema(description = "供应商分类")
    private String category;

    @Schema(description = "合作周期")
    private String type;

    @Schema(description = "启用状态")
    private String isActive;

    @Schema(description = "入库配置")
    private String inboundConfig;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "类别")
    private String property;

    @Schema(description = "曾用名")
    private String originName;

    @Schema(description = "版本号")
    private Integer version;

}
