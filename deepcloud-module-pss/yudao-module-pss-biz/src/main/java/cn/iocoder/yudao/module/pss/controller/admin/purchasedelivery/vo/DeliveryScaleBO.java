package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import cn.iocoder.yudao.module.pss.controller.admin.vo.MaterialScaleBO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 采购到货秤称重提交数据
 *
 * @author temol@sina.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryScaleBO extends MaterialScaleBO {

    @NotNull(message = "到货单号不能为空")
    @Schema(description = "到货单号")
    private String deliveryNo;
}
