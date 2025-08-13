package cn.iocoder.yudao.module.pss.api.storeinfo;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.api.storeinfo.dto.StoreInfoRespDto;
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
@Tag(name = "RPC 服务 - 门店信息")
public interface StoreInfoApi {

    /**
     * 获取全部门店信息列表
     *
     * @return 门店信息
     */
    @GetMapping(ApiConstants.PREFIX + "/store-info/list")
    @Operation(summary = "获取全部门店信息列表")
    CommonResult<List<StoreInfoRespDto>> getStoreInfoList();

}
