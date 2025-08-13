package cn.iocoder.yudao.module.pss.api;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.service.productinfo.ProductInfoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author cheng
 */
@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class ProductInfoApiImpl implements ProductInfoApi {

    @Resource
    private ProductInfoService productInfoService;

    @Override
    public CommonResult<List<ProductInfoDto>> getProductInfoList() {
        try {
            List<ProductInfoDO> productInfoList = productInfoService.getProductInfoList();
            if (CollUtil.isEmpty(productInfoList)) {
                return success(null);
            }
            return success(BeanUtil.copyToList(productInfoList, ProductInfoDto.class));
        } catch (Exception e) {
            log.error("查询商品信息异常", e);
            return error(new ErrorCode(500, e.getMessage()));
        }
    }

}
