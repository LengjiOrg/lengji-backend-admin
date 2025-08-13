package cn.iocoder.yudao.module.pss.api.productinfo;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import cn.iocoder.yudao.module.pss.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * @author cheng
 */
@FeignClient(name = ApiConstants.NAME, primary = false)
@Tag(name = "RPC 服务 - 商品信息")
public interface ProductInfoApi {

    /**
     * 获取全部商品信息列表
     * @return 商品信息列表
     */
    @GetMapping(ApiConstants.PREFIX + "/product-info/list")
    @Operation(summary = "获取全部商品信息列表")
    CommonResult<List<ProductInfoDto>> getProductInfoList();

}
