package cn.iocoder.yudao.module.pss.service.inventorylinesetting;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorylinesetting.InventoryLineSettingDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorylinesetting.InventoryLineSettingMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INVENTORY_LINE_SETTING_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INVENTORY_LINE_SETTING_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 库存红黄线设置 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InventoryLineSettingServiceImpl implements InventoryLineSettingService {

    @Resource
    private InventoryLineSettingMapper inventoryLineSettingMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public void createInventoryLineSetting(InventoryLineSettingSaveReqVO createReqVO) {
        List<InventoryLineSettingSaveReqVO> settingList = createReqVO.getSettingList();
        List<String> materialCodeList = settingList.stream().map(InventoryLineSettingSaveReqVO::getMaterialCode).toList();
        validExists(materialCodeList);
        // 插入
        List<InventoryLineSettingDO> settingDOList = BeanUtils.toBean(settingList, InventoryLineSettingDO.class);
        inventoryLineSettingMapper.insert(settingDOList);
    }

    private void validExists(List<String> materialCodeList) {
        InventoryLineSettingPageReqVO reqVO = new InventoryLineSettingPageReqVO();
        reqVO.setPageSize(PAGE_SIZE_NONE);
        List<InventoryLineSettingRespVO> list = this.getInventoryLineSettingPage(reqVO).getList();
        if (CollUtil.isNotEmpty(list)) {
            Map<String, String> existMaterialMap = list.stream().collect(Collectors.toMap(InventoryLineSettingRespVO::getMaterialCode, InventoryLineSettingRespVO::getMaterialName));
            for (String materialCode : materialCodeList) {
                if (existMaterialMap.containsKey(materialCode)){
                    throw exception(INVENTORY_LINE_SETTING_EXISTS, existMaterialMap.get(materialCode));
                }
            }
        }
    }

    @Override
    public void updateInventoryLineSetting(InventoryLineSettingSaveReqVO updateReqVO) {
        // 校验存在
        InventoryLineSettingDO inventoryLineSettingDO = validateInventoryLineSettingExists(updateReqVO.getId());
        if (!inventoryLineSettingDO.getMaterialCode().equals(updateReqVO.getMaterialCode())){
            validExists(Collections.singletonList(updateReqVO.getMaterialCode()));
        }
        // 更新
        InventoryLineSettingDO updateObj = BeanUtils.toBean(updateReqVO, InventoryLineSettingDO.class);
        inventoryLineSettingMapper.updateById(updateObj);
    }

    @Override
    public void deleteInventoryLineSetting(Integer id) {
        // 校验存在
        validateInventoryLineSettingExists(id);
        // 删除
        inventoryLineSettingMapper.deleteById(id);
    }

    private InventoryLineSettingDO validateInventoryLineSettingExists(Integer id) {
        InventoryLineSettingDO inventoryLineSettingDO = inventoryLineSettingMapper.selectById(id);
        if (inventoryLineSettingDO == null) {
            throw exception(INVENTORY_LINE_SETTING_NOT_EXISTS);
        }
        return inventoryLineSettingDO;
    }

    @Override
    public InventoryLineSettingRespVO getInventoryLineSetting(Integer id) {
        PageResult<InventoryLineSettingRespVO> result = this.getInventoryLineSettingPage(new InventoryLineSettingPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())) {
            return null;
        }
        return result.getList().get(0);
    }

    @Override
    public PageResult<InventoryLineSettingRespVO> getInventoryLineSettingPage(InventoryLineSettingPageReqVO pageReqVO) {
        MPJLambdaWrapper<InventoryLineSettingDO> wrapper = new MPJLambdaWrapper<InventoryLineSettingDO>()
                .leftJoin(MaterialDO.class, MaterialDO::getCode, InventoryLineSettingDO::getMaterialCode)
                .eqIfExists(InventoryLineSettingDO::getId, pageReqVO.getId())
                .likeIfExists(InventoryLineSettingDO::getMaterialCode, pageReqVO.getMaterialCode())
                .likeIfExists(MaterialDO::getName, pageReqVO.getMaterialName())
                .selectAll(InventoryLineSettingDO.class)
                .selectAs(MaterialDO::getName, InventoryLineSettingRespVO::getMaterialName)
                .orderByAsc(InventoryLineSettingDO::getMaterialCode);
        PageResult<InventoryLineSettingRespVO> result = inventoryLineSettingMapper.selectJoinPage(pageReqVO, InventoryLineSettingRespVO.class, wrapper);
        if (CollUtil.isNotEmpty(result.getList())){
            List<InventoryLineSettingRespVO> list = result.getList();
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, InventoryLineSettingRespVO::getCreator, InventoryLineSettingRespVO::getUpdater, adminUserApi);
            for (InventoryLineSettingRespVO respVO : list) {
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return result;
    }

}