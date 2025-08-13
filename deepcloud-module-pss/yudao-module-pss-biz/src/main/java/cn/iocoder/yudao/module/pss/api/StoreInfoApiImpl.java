package cn.iocoder.yudao.module.pss.api;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.pss.api.storeinfo.StoreInfoApi;
import cn.iocoder.yudao.module.pss.api.storeinfo.dto.StoreInfoRespDto;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.service.storeinfo.StoreInfoService;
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
public class StoreInfoApiImpl implements StoreInfoApi {

    @Resource
    private StoreInfoService storeInfoService;

    @Override
    public CommonResult<List<StoreInfoRespDto>> getStoreInfoList() {
        try {
            List<StoreInfoDO> storeInfoList = storeInfoService.getStoreInfoList();
            if (CollUtil.isEmpty(storeInfoList)) {
                return success(null);
            }
            return success(BeanUtil.copyToList(storeInfoList, StoreInfoRespDto.class));
        } catch (Exception e) {
            log.info("RPC 服务 - 查询全部门店信息异常", e);
            return error(new ErrorCode(500, e.getMessage()));
        }
    }


}
