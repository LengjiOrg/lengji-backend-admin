package cn.iocoder.yudao.module.system.api.dict.dto;

import cn.iocoder.yudao.framework.common.biz.system.dict.dto.DictDataRespDTO;
import com.fhs.core.trans.vo.VO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "RPC 服务 - DictType 字典 Response DTO")
@Data
public class DictTypeAndDataRespDTO implements VO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "字典名称")
    private String name;

    @Schema(description = "字典类型")
    private String type;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "字典数据列表")
    private List<DictDataRespDTO> dataList;

}
