package cn.iocoder.yudao.module.pss.api;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.dto.PurchaseDeliveryUpdateDTO;
import cn.iocoder.yudao.module.pss.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author Administrator
 */
@FeignClient(name = ApiConstants.NAME) // TODO 芋艿：fallbackFactory =
@Tag(name = "RPC 服务 - 采购")
public interface PurchaseApi {

    @GetMapping(ApiConstants.PREFIX + "/order/updateOrderStatus")
    @Operation(summary = "更新订单状态")
    CommonResult<Boolean> updateOrderStatus(@RequestParam("id") Long id, @RequestParam("status") Integer status);


    @PostMapping(ApiConstants.PREFIX + "/delivery/deal")
    @Operation(summary = "处理到货单")
    CommonResult<Boolean> deal(@RequestBody PurchaseDeliveryUpdateDTO purchaseDeliveryUpdateDTO);

    @GetMapping(ApiConstants.PREFIX + "/proof/updateProofDocumentStatus")
    @Operation(summary = "更新原材料证件信息状态")
    CommonResult<Boolean> updateProofDocumentStatus(@RequestParam("id") Integer id, @RequestParam("status") Integer status);

    @GetMapping(ApiConstants.PREFIX + "/delivery/updateDeliveryStatus")
    @Operation(summary = "更新到货单状态")
    CommonResult<Boolean> updateDeliveryStatusAndSend(@RequestParam("id") String processInstanceId, @RequestParam("userIdList") List<String> userIdList);

    @GetMapping(ApiConstants.PREFIX + "/count-plan/updateCountPlanStatus")
    @Operation(summary = "更新盘点计划状态")
    CommonResult<Boolean> updateCountPlanStatus(@RequestParam("id") Long id, @RequestParam("status") Integer status);
}
