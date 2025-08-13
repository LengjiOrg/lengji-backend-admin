package cn.iocoder.yudao.framework.common.biz.system.dict.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "RPC 服务 - 字典数据 Response DTO")
@Data
public class DictDataRespDTO {

    @Schema(description = "字典标签")
    private String label;

    @Schema(description = "字典值")
    private String value;

    @Schema(description = "字典类型")
    private String dictType;

    // 参见 CommonStatusEnum 枚举
    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "字典排序")
    private Integer sort;

}
