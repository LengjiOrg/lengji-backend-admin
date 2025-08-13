package cn.iocoder.yudao.module.pss.service.storeinfo;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.storeinfo.StoreInfoMapper;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.STORE_INFO_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.STORE_INFO_NOT_EXISTS;

/**
 * 门店信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class StoreInfoServiceImpl implements StoreInfoService {

    @Resource
    private StoreInfoMapper storeInfoMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Long createStoreInfo(StoreInfoSaveReqVO createReqVO) {
        StoreInfoDO storeInfoDO = storeInfoMapper.selectOne(
                new LambdaQueryWrapper<StoreInfoDO>().eq(StoreInfoDO::getStoreCode, createReqVO.getStoreCode()));
        if (storeInfoDO != null) {
            throw exception(STORE_INFO_EXISTS);
        }
        // 插入
        StoreInfoDO storeInfo = BeanUtils.toBean(createReqVO, StoreInfoDO.class);
        storeInfoMapper.insert(storeInfo);
        // 返回
        return storeInfo.getId();
    }

    @Override
    public void updateStoreInfo(StoreInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateStoreInfoExists(updateReqVO.getId());
        // 更新
        StoreInfoDO updateObj = BeanUtils.toBean(updateReqVO, StoreInfoDO.class);
        storeInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteStoreInfo(Long id) {
        // 校验存在
        validateStoreInfoExists(id);
        // 删除
        storeInfoMapper.deleteById(id);
    }

    private void validateStoreInfoExists(Long id) {
        if (storeInfoMapper.selectById(id) == null) {
            throw exception(STORE_INFO_NOT_EXISTS);
        }
    }

    @Override
    public StoreInfoGetRespVO getStoreInfo(Long id) {
        StoreInfoDO storeInfoDO = storeInfoMapper.selectById(id);
        StoreInfoGetRespVO result = BeanUtils.toBean(storeInfoDO, StoreInfoGetRespVO.class);
        fillStoreInfo(storeInfoDO, result);
        return result;
    }

    private void fillStoreInfo(StoreInfoDO storeInfoDO, StoreInfoGetRespVO result) {
        List<String> codeList = Stream.of(result.getRetailStoreCode(), result.getStoreTempCode(), result.getBelongStoreCode()).filter(Objects::nonNull).distinct().toList();
        Map<String, String> storeMap = getStoreMapByList(codeList);
        if (CollUtil.isNotEmpty(storeMap)) {
            if (StrUtil.isNotBlank(result.getRetailStoreCode())) {
                result.setRetailStoreName(storeMap.get(result.getRetailStoreCode()));
            }
            if (StrUtil.isNotBlank(result.getBelongStoreCode())) {
                result.setBelongStoreName(storeMap.get(result.getBelongStoreCode()));
            }
            if (StrUtil.isNotBlank(result.getStoreTempCode())) {
                result.setStoreTempName(storeMap.get(result.getStoreTempCode()));
            }
        }
        if (StrUtil.isNotEmpty(storeInfoDO.getBusinessPersonId())) {
            CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(storeInfoDO.getBusinessPersonId()));
            if (user.isSuccess() && user.getData() != null) {
                AdminUserRespDTO adminUserRespDTO = user.getData();
                result.setBusinessPerson(adminUserRespDTO.getNickname());
                result.setBusinessPersonAccount(adminUserRespDTO.getUsername());
            }
        }
    }

    @Override
    public PageResult<StoreInfoRespVO> getStoreInfoPage(StoreInfoPageReqVO pageReqVO) {
        IPage<StoreInfoAllRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<StoreInfoAllRespVO> storeInfoPageResult = storeInfoMapper.selectInfoPage(page, pageReqVO);
        if (storeInfoPageResult == null || CollUtil.isEmpty(storeInfoPageResult.getRecords())) {
            return new PageResult<>();
        }
        List<StoreInfoRespVO> result = new ArrayList<>();
        List<StoreInfoAllRespVO> storeList = storeInfoPageResult.getRecords();
        // 获取所有商品code
        Map<String, String> storeMap = getStoreMapByStoreList(storeList);
        // 获取用户信息
        Map<Long, String> userInfoMap = getUserInfoMap(storeList);
        storeList.forEach(item -> {
            StoreInfoRespVO respVO = fillStoreInfo(item, userInfoMap, storeMap);
            result.add(respVO);
        });

        return new PageResult<>(result, storeInfoPageResult.getTotal());
    }

    private Map<Long, String> getUserInfoMap(List<StoreInfoAllRespVO> storeList) {
        Set<Long> userIdSet = storeList.stream().flatMap(item -> Stream.of(item.getCreator(), item.getUpdater()))
                .filter(Objects::nonNull)
                .map(Long::valueOf)
                .collect(Collectors.toSet());
        Map<Long, String> userInfoMap = adminUserApi.getUserList(new ArrayList<>(userIdSet)).getCheckedData().stream().collect(Collectors.toMap(AdminUserRespDTO::getId, AdminUserRespDTO::getNickname));
        return userInfoMap;
    }

    /**
     * 通过code 获取店铺名称
     *
     * @param storeList
     * @return key code value name
     */
    private Map<String, String> getStoreMapByStoreList(List<StoreInfoAllRespVO> storeList) {
        List<String> storeCodeList = storeList.stream().flatMap(item -> Stream.of(item.getRetailStoreCode(), item.getStoreTempCode(), item.getBelongStoreCode()))
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();
        return getStoreMapByList(storeCodeList);
    }

    private Map<String, String> getStoreMapByList(List<String> storeCodeList) {
        if (CollUtil.isEmpty(storeCodeList)) {
            return null;
        }
        List<StoreInfoDO> storeInfoListByCode = storeInfoMapper.selectList(new LambdaQueryWrapper<StoreInfoDO>().in(StoreInfoDO::getStoreCode, storeCodeList));
        Map<String, String> storeMap = null;
        if (CollUtil.isNotEmpty(storeInfoListByCode)) {
            storeMap = storeInfoListByCode.stream().collect(Collectors.toMap(StoreInfoDO::getStoreCode, StoreInfoDO::getStoreName));
        }
        return storeMap;
    }

    private StoreInfoRespVO fillStoreInfo(StoreInfoAllRespVO item, Map<Long, String> userInfoMap, Map<String, String> storeMap) {
        StoreInfoRespVO respVO = BeanUtils.toBean(item, StoreInfoRespVO.class);
        respVO.setCloseStore(CommonUtils.convertBooleanToString(item.getCloseStore()));
        respVO.setCalculateProportion(CommonUtils.convertBooleanToString(item.getCalculateProportion()));
        respVO.setEarlyLabel(CommonUtils.convertBooleanToString(item.getEarlyLabel()));
        respVO.setNoonLabel(CommonUtils.convertBooleanToString(item.getNoonLabel()));
        respVO.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
        respVO.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
        respVO.setCreateTime(LocalDateTimeUtil.formatNormal(item.getCreateTime()));
        respVO.setUpdateTime(LocalDateTimeUtil.formatNormal(item.getUpdateTime()));
        if (CollUtil.isNotEmpty(storeMap)) {
            if (StrUtil.isNotEmpty(item.getStoreTempCode())) {
                respVO.setStoreTempName(storeMap.get(item.getStoreTempCode()));
            }
            if (StrUtil.isNotEmpty(item.getBelongStoreCode())) {
                respVO.setRetailStoreName(storeMap.get(item.getBelongStoreCode()));
            }
            if (StrUtil.isNotEmpty(item.getRetailStoreCode())) {
                respVO.setBelongStoreName(storeMap.get(item.getRetailStoreCode()));
            }
        }
        return respVO;
    }

    @Override
    public List<StoreInfoDO> getStoreInfoList() {
        return storeInfoMapper.selectList();
    }

}