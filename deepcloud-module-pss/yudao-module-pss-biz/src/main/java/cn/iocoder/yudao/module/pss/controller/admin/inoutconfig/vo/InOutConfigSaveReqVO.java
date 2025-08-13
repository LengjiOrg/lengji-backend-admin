package cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 入库即出库设置新增/修改 Request VO")
@Data
public class InOutConfigSaveReqVO {
    
    @Schema(description = "物料编码")
    private List<String> materialCodeList;

}