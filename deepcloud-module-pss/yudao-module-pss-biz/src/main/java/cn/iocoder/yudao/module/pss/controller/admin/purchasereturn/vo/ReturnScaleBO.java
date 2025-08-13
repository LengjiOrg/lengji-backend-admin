package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo;

import cn.iocoder.yudao.module.pss.controller.admin.vo.MaterialScaleBO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 采购退货秤称重提交数据
 *
 * @author temol@sina.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReturnScaleBO extends MaterialScaleBO {

    @NotNull(message = "退货单号不能为空")
    @Schema(description = "退货单号")
    private String returnNo;
}
