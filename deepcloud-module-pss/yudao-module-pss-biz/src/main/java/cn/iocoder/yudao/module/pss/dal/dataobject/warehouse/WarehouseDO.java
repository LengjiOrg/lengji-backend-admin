package cn.iocoder.yudao.module.pss.dal.dataobject.warehouse;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 基础仓库信息 DO
 *
 * @author 芋道源码
 */
@TableName("pss_warehouse")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String name;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "版本号")
    private Integer version;

}