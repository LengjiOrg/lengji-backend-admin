package cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 物料批次记录 DO
 *
 * @author 芋道源码
 */
@TableName("pss_material_batch_info")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialBatchInfoDO extends BaseDO {

    @TableId
    private Long id;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "是否失效")
    private Boolean isActive;

    @Schema(description = "版本号")
    private Integer version;

}