package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo;

import cn.iocoder.yudao.module.pss.controller.admin.vo.MaterialScaleBO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 调拨单数据
 *
 * @author temol@sina.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferScaleBO extends MaterialScaleBO {
    @NotNull(message = "调拨单号不能为空")
    @Schema(description = "调拨单号")
    private String transferNo;
}
