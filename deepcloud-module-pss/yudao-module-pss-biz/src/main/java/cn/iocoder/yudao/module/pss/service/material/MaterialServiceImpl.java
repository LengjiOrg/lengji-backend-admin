package cn.iocoder.yudao.module.pss.service.material;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.material.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialclassification.MaterialClassificationDO;
import cn.iocoder.yudao.module.pss.dal.mysql.material.MaterialMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialclassification.MaterialClassificationMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productinfo.ProductInfoMapper;
import cn.iocoder.yudao.module.pss.enums.BatchEnableEnum;
import cn.iocoder.yudao.module.pss.enums.PigProductEnum;
import cn.iocoder.yudao.module.pss.enums.PurchaseOrderTypeEnum;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_CODE_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.PURCHASE_FRESH_TYPE;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.PURCHASE_ORIGIN_TYPE;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 物料基础信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class MaterialServiceImpl implements MaterialService {

    @Resource
    private MaterialMapper materialMapper;

    @Resource
    private MaterialClassificationMapper materialClassificationMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private ProductInfoMapper productInfoMapper;

    @Override
    public Integer createMaterial(MaterialSaveReqVO createReqVO) {
        // 校验物料编码唯一
        validateMaterialCodeUnique(createReqVO);
        // 插入
        MaterialDO material = BeanUtils.toBean(createReqVO, MaterialDO.class);
        materialMapper.insert(material);
        // 返回
        return material.getId();
    }

    private void validateMaterialCodeUnique(MaterialSaveReqVO createReqVO) {
        MaterialDO materialDO = materialMapper.selectOne(MaterialDO::getCode, createReqVO.getCode());
        if (materialDO != null) {
            throw exception(MATERIAL_CODE_EXISTS);
        }
    }

    @Override
    public void updateMaterial(MaterialSaveReqVO updateReqVO) {
        // 校验存在
        validateMaterialExists(updateReqVO.getId());
        // 更新
        MaterialDO updateObj = BeanUtils.toBean(updateReqVO, MaterialDO.class);
        if (StringUtils.isEmpty(updateReqVO.getProcurementType())) {
            updateObj.setProcurementType("");
            updateObj.setFreshType("");
            updateObj.setPigProduct(false);
        } else if (PurchaseOrderTypeEnum.PRIMARY_PURCHASE.getState().equals(updateReqVO.getProcurementType())) {
            updateObj.setOriginType("");
        } else if (PurchaseOrderTypeEnum.AUXILIARY_PURCHASE.getState().equals(updateReqVO.getProcurementType())) {
            updateObj.setFreshType("");
            updateObj.setPigProduct(false);
        } else {
            updateObj.setFreshType("");
            updateObj.setOriginType("");
            updateObj.setPigProduct(false);
        }
        materialMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterial(Integer id) {
        // 校验存在
        validateMaterialExists(id);
        // 删除
        materialMapper.deleteById(id);
    }

    private void validateMaterialExists(Integer id) {
        if (materialMapper.selectById(id) == null) {
            throw exception(MATERIAL_NOT_EXISTS);
        }
    }

    @Override
    public MaterialRespVO getMaterial(Integer id) {
        PageResult<MaterialRespVO> materialPage = this.getMaterialPage(new MaterialPageReqVO().setId(id));
        if (CollUtil.isEmpty(materialPage.getList())) {
            return null;
        }
        return materialPage.getList().get(0);
    }

    @Override
    public PageResult<MaterialRespVO> getMaterialPage(MaterialPageReqVO pageReqVO) {
        if (StringUtils.isNotEmpty(pageReqVO.getClassification())) {
            List<String> classificationTree = this.getClassificationTree(pageReqVO.getClassification());
            pageReqVO.setClassificationList(classificationTree);
        }
        PageResult<MaterialDO> result = materialMapper.selectPage(pageReqVO);
        List<MaterialRespVO> list = BeanUtils.toBean(result.getList(), MaterialRespVO.class);

        if (CollUtil.isNotEmpty(list)) {
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialRespVO::getCreator, MaterialRespVO::getUpdater, adminUserApi);
            List<MaterialClassificationDO> classificationDOList = materialClassificationMapper.selectList();
            Map<String, String> classificationMap = classificationDOList.stream().collect(Collectors.toMap(MaterialClassificationDO::getCode, MaterialClassificationDO::getName));
            list.forEach(item -> {
                item.setBatchEnableName(BatchEnableEnum.getByState(item.getBatchEnable()));
                item.setProcurementTypeName(PurchaseOrderTypeEnum.getByState(item.getProcurementType()));
                item.setClassificationName(classificationMap.get(item.getClassification()));
                item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
                item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
                item.setPigProductName(PigProductEnum.getByState(item.getPigProduct()));
                item.setScaleRequiredName(PigProductEnum.getByState(item.getScaleRequired()));
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }

        return new PageResult<>(list, result.getTotal());
    }

    @Override
    public List<String> getClassificationTree(String rootCode) {
        List<MaterialClassificationDO> all = materialClassificationMapper.selectList();

        // 使用 LinkedHashMap 支持 null key，并保持顺序
        Map<String, List<MaterialClassificationDO>> parentMap = all.stream()
                .collect(Collectors.groupingBy(
                        // 避免 null key
                        item -> Optional.ofNullable(item.getOwner()).orElse("ROOT"),
                        LinkedHashMap::new,
                        Collectors.toList()
                ));

        Set<String> result = new LinkedHashSet<>();
        findChildren(rootCode, parentMap, result);
        return new ArrayList<>(result);
    }

    private void findChildren(String code, Map<String, List<MaterialClassificationDO>> parentMap, Set<String> result) {
        if (!result.add(code)) {
            return;
        }

        List<MaterialClassificationDO> children = parentMap.getOrDefault(code, Collections.emptyList());
        for (MaterialClassificationDO child : children) {
            findChildren(child.getCode(), parentMap, result);
        }
    }

    @Override
    public List<ScaleMaterialRespVO> getByMaterialCodes(String[] materialCodes) {
        MPJLambdaWrapperX<MaterialDO> wrapper = new MPJLambdaWrapperX<>();
        wrapper.leftJoin(MaterialClassificationDO.class, MaterialClassificationDO::getCode,
                        MaterialDO::getClassification)
                .in(MaterialDO::getCode, Arrays.asList(materialCodes))
                .selectAs(MaterialDO::getCode, ScaleMaterialRespVO::getMaterialCode)
                .selectAs(MaterialDO::getName, ScaleMaterialRespVO::getMaterialName)
                .selectAs(MaterialClassificationDO::getCode, ScaleMaterialRespVO::getClassificationCode)
                .selectAs(MaterialClassificationDO::getName, ScaleMaterialRespVO::getClassificationName)
                .selectAs(MaterialClassificationDO::getDescription, ScaleMaterialRespVO::getClassificationDesc)
                .select(MaterialDO::getAlias, MaterialDO::getBatchEnable, MaterialDO::getScaleRequired);

        return materialMapper.selectJoinList(ScaleMaterialRespVO.class, wrapper);
    }

    @Override
    public List<MaterialListRespVO> getMaterialList() {
        // 查询成品当前分类
        MaterialClassificationDO materialClassification = materialClassificationMapper.selectOne(
                new LambdaQueryWrapper<MaterialClassificationDO>().eq(MaterialClassificationDO::getName, "成品"));
        if (materialClassification == null || StringUtils.isEmpty(materialClassification.getCode())) {
            log.info("当前成品下无物料分类信息数据");
            return null;
        }
        MaterialPageReqVO pageReqVO = new MaterialPageReqVO();
        pageReqVO.setClassificationList(this.getClassificationTree(materialClassification.getCode()));
        pageReqVO.setPageSize(PAGE_SIZE_NONE);
        PageResult<MaterialDO> result = materialMapper.selectPage(pageReqVO);
        if (result == null || CollUtil.isEmpty(result.getList())) {
            return null;
        }
        List<MaterialDO> materialList = result.getList();
        List<MaterialListRespVO> respVOList = new ArrayList<>();
        for (MaterialDO materialDO : materialList) {
            MaterialListRespVO respVO = new MaterialListRespVO();
            respVO.setMaterialCode(materialDO.getCode());
            respVO.setMaterialName(materialDO.getName());
            respVOList.add(respVO);
        }
        return respVOList;
    }


}