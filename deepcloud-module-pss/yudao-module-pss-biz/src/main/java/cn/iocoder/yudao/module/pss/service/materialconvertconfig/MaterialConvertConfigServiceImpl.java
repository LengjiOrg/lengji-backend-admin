package cn.iocoder.yudao.module.pss.service.materialconvertconfig;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialrawconvertconfig.vo.MaterialRawConvertConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialrawconvertconfig.vo.MaterialRawConvertConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialconvertconfig.MaterialConvertConfigDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialrawconvertconfig.MaterialRawConvertConfigDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialconvertconfig.MaterialConvertConfigMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialrawconvertconfig.MaterialRawConvertConfigMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 半成品转换参数 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class MaterialConvertConfigServiceImpl implements MaterialConvertConfigService {

    @Resource
    private MaterialConvertConfigMapper materialConvertConfigMapper;

    @Resource
    private MaterialRawConvertConfigMapper materialRawConvertConfigMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createMaterialConvertConfig(MaterialConvertConfigSaveReqVO createReqVO) {
        // 校验成品物料编码是否存在
        validateFinalMaterialCodeExists(createReqVO.getFinalMaterialCode());
        // 插入物料转换参数
        MaterialConvertConfigDO materialConvertConfig = BeanUtils.toBean(createReqVO, MaterialConvertConfigDO.class);
        materialConvertConfigMapper.insert(materialConvertConfig);
        saveMaterialRawConvertConfig(createReqVO);
        // 返回
        return materialConvertConfig.getId();
    }

    private void saveMaterialRawConvertConfig(MaterialConvertConfigSaveReqVO createReqVO) {
        // 插入原料转换参数
        List<MaterialRawConvertConfigSaveReqVO> rawConvertConfigList = createReqVO.getRawConvertConfigList();
        if (CollUtil.isNotEmpty(rawConvertConfigList)){
            // 校验原料物料编码+仓库编码唯一
            Set<String> rawMaterialCodeWarehouseNoSet = rawConvertConfigList.stream()
                    .map(item -> item.getRawMaterialCode() + "_" + item.getRawWarehouseNo())
                    .collect(Collectors.toSet());
            if (rawMaterialCodeWarehouseNoSet.size() != rawConvertConfigList.size()) {
                // 找出重复的物料编码和仓库编码组合
                Map<String, List<MaterialRawConvertConfigSaveReqVO>> duplicateMap = rawConvertConfigList.stream()
                        .collect(Collectors.groupingBy(item -> item.getRawMaterialCode() + "_" + item.getRawWarehouseNo()))
                        .entrySet().stream()
                        .filter(entry -> entry.getValue().size() > 1)
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

                // 获取第一个重复项的物料编码和仓库编码用于错误提示
                if (!duplicateMap.isEmpty()) {
                    MaterialRawConvertConfigSaveReqVO firstDuplicate = duplicateMap.values().iterator().next().get(0);
                    throw exception(MATERIAL_WAREHOUSE_CONFIG_REPEAT, firstDuplicate.getRawMaterialCode(), firstDuplicate.getRawWarehouseNo());
                }
            }

            List<MaterialRawConvertConfigDO> list = BeanUtils.toBean(rawConvertConfigList, MaterialRawConvertConfigDO.class, item -> {
                item.setFinalMaterialCode(createReqVO.getFinalMaterialCode());
            });
            materialRawConvertConfigMapper.insertBatch(list);
        }
    }

    private void validateFinalMaterialCodeExists(String finalMaterialCode) {
        List<MaterialConvertConfigDO> result = materialConvertConfigMapper.selectList(MaterialConvertConfigDO::getFinalMaterialCode, finalMaterialCode);
        if (CollUtil.isNotEmpty(result)){
            throw exception(MATERIAL_CONVERT_CONFIG_EXISTS, finalMaterialCode);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateMaterialConvertConfig(MaterialConvertConfigSaveReqVO updateReqVO) {
        // 校验存在
        MaterialConvertConfigDO materialConvertConfigDO = validateMaterialConvertConfigExists(updateReqVO.getId());
        if (!materialConvertConfigDO.getFinalMaterialCode().equals(updateReqVO.getFinalMaterialCode())){
            validateFinalMaterialCodeExists(updateReqVO.getFinalMaterialCode());
        }
        // 更新物料转换参数
        LambdaUpdateWrapper<MaterialConvertConfigDO> updateWrapper = new LambdaUpdateWrapper<MaterialConvertConfigDO>()
                .set(MaterialConvertConfigDO::getFinalMaterialCode, updateReqVO.getFinalMaterialCode())
                .set(MaterialConvertConfigDO::getSemiMaterialCode, updateReqVO.getSemiMaterialCode())
                .set(MaterialConvertConfigDO::getSemiWarehouseNo, updateReqVO.getSemiWarehouseNo())
                .set(MaterialConvertConfigDO::getSemiFinalConvertCoefficient, updateReqVO.getSemiFinalConvertCoefficient())
                .set(MaterialConvertConfigDO::getSemiFinalProductionGap, updateReqVO.getSemiFinalProductionGap())
                .eq(MaterialConvertConfigDO::getId, updateReqVO.getId());
        materialConvertConfigMapper.update(null, updateWrapper);
        // 删除原原料转换参数
        materialRawConvertConfigMapper.delete(MaterialRawConvertConfigDO::getFinalMaterialCode, updateReqVO.getFinalMaterialCode());
        // 插入原料转换参数
        saveMaterialRawConvertConfig(updateReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteMaterialConvertConfig(Integer id) {
        // 校验存在
        MaterialConvertConfigDO materialConvertConfigDO = validateMaterialConvertConfigExists(id);
        // 删除物料转换参数
        materialConvertConfigMapper.deleteById(id);
        // 删除原料转换参数
        materialRawConvertConfigMapper.delete(MaterialRawConvertConfigDO::getFinalMaterialCode, materialConvertConfigDO.getFinalMaterialCode());
    }

    private MaterialConvertConfigDO validateMaterialConvertConfigExists(Integer id) {
        MaterialConvertConfigDO materialConvertConfigDO = materialConvertConfigMapper.selectById(id);
        if (materialConvertConfigDO == null) {
            throw exception(MATERIAL_CONVERT_CONFIG_NOT_EXISTS);
        }
        return materialConvertConfigDO;
    }

    @Override
    public MaterialConvertConfigRespVO getMaterialConvertConfig(Integer id) {
        List<MaterialConvertConfigRespVO> result = this.getMaterialConvertConfigWithoutPage(new MaterialConvertConfigPageReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        MaterialConvertConfigRespVO respVO = result.get(0);
        respVO.setRawConvertConfigRespVOList(BeanUtils.toBean(result, MaterialRawConvertConfigRespVO.class));
        return respVO;
    }

    @Override
    public PageResult<MaterialConvertConfigRespVO> getMaterialConvertConfigPage(MaterialConvertConfigPageReqVO pageReqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<MaterialConvertConfigRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());

        // 执行分页查询
        IPage<MaterialConvertConfigRespVO> result = materialConvertConfigMapper.selectPage(page, pageReqVO);

        List<MaterialConvertConfigRespVO> records = result.getRecords();
        if (CollUtil.isNotEmpty(records)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(records, MaterialConvertConfigRespVO::getCreator, MaterialConvertConfigRespVO::getUpdater, adminUserApi);
            records.forEach(item -> {
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }
        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<MaterialConvertConfigRespVO> getMaterialConvertConfigWithoutPage(MaterialConvertConfigPageReqVO pageReqVO) {
        List<MaterialConvertConfigRespVO> result = materialConvertConfigMapper.selectWithoutPage(pageReqVO);
        if (CollUtil.isNotEmpty(result)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, MaterialConvertConfigRespVO::getCreator, MaterialConvertConfigRespVO::getUpdater, adminUserApi);
            result.forEach(item -> {
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }
        return result;
    }

}