package cn.iocoder.yudao.module.pss.service.materialrelation;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialrelation.MaterialRelationDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialrelation.MaterialRelationMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_RELATION_NOT_EXISTS;

/**
 * 物料属性关联关系 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class MaterialRelationServiceImpl implements MaterialRelationService {

    @Resource
    private MaterialRelationMapper materialRelationMapper;

    @Override
    public Integer createMaterialRelation(MaterialRelationSaveReqVO createReqVO) {
        // 插入
        MaterialRelationDO materialRelation = BeanUtils.toBean(createReqVO, MaterialRelationDO.class);
        materialRelationMapper.insert(materialRelation);
        // 返回
        return materialRelation.getId();
    }

    @Override
    public void updateMaterialRelation(MaterialRelationSaveReqVO updateReqVO) {
        // 校验存在
        validateMaterialRelationExists(updateReqVO.getId());
        // 更新
        MaterialRelationDO updateObj = BeanUtils.toBean(updateReqVO, MaterialRelationDO.class);
        materialRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialRelation(Integer id) {
        // 校验存在
        validateMaterialRelationExists(id);
        // 删除
        materialRelationMapper.deleteById(id);
    }

    private void validateMaterialRelationExists(Integer id) {
        if (materialRelationMapper.selectById(id) == null) {
            throw exception(MATERIAL_RELATION_NOT_EXISTS);
        }
    }

    @Override
    public MaterialRelationDO getMaterialRelation(Integer id) {
        return materialRelationMapper.selectById(id);
    }

    @Override
    public PageResult<MaterialRelationDO> getMaterialRelationPage(MaterialRelationPageReqVO pageReqVO) {
        return materialRelationMapper.selectPage(pageReqVO);
    }

}