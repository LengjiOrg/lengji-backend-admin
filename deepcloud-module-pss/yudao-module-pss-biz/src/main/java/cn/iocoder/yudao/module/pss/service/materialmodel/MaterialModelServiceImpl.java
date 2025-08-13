package cn.iocoder.yudao.module.pss.service.materialmodel;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialmodel.MaterialModelDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialmodel.MaterialModelMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_MODEL_NAME_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_MODEL_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 物料型号字典 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class MaterialModelServiceImpl implements MaterialModelService {

    @Resource
    private MaterialModelMapper materialModelMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialModel(MaterialModelSaveReqVO createReqVO) {
        // 校验型号名称是否重复
        validModelUnique(createReqVO.getModel());
        // 插入
        MaterialModelDO materialModel = BeanUtils.toBean(createReqVO, MaterialModelDO.class);
        materialModelMapper.insert(materialModel);
        // 返回
        return materialModel.getId();
    }

    private void validModelUnique(String model) {
        MaterialModelDO modelDO = materialModelMapper.selectOne(MaterialModelDO::getModel, model);
        if (modelDO != null) {
            throw exception(MATERIAL_MODEL_NAME_EXISTS);
        }
    }

    @Override
    public void updateMaterialModel(MaterialModelSaveReqVO updateReqVO) {
        // 校验存在
        MaterialModelDO materialModelDO = validateMaterialModelExists(updateReqVO.getId());
        // 校验物料型号名称是否重复
        if (!StringUtils.equals(updateReqVO.getModel(), materialModelDO.getModel())){
            validModelUnique(updateReqVO.getModel());
        }
        // 更新
        MaterialModelDO updateObj = BeanUtils.toBean(updateReqVO, MaterialModelDO.class);
        materialModelMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialModel(Integer id) {
        // 校验存在
        validateMaterialModelExists(id);
        // 删除
        materialModelMapper.deleteById(id);
    }

    private MaterialModelDO validateMaterialModelExists(Integer id) {
        MaterialModelDO materialModelDO = materialModelMapper.selectById(id);
        if (materialModelDO == null) {
            throw exception(MATERIAL_MODEL_NOT_EXISTS);
        }
        return materialModelDO;
    }

    @Override
    public MaterialModelDO getMaterialModel(Integer id) {
        PageResult<MaterialModelDO> materialModelPage = this.getMaterialModelPage(new MaterialModelPageReqVO().setId(id));
        if (CollUtil.isEmpty(materialModelPage.getList())){
            return null;
        }
        return materialModelPage.getList().get(0);
    }

    @Override
    public PageResult<MaterialModelDO> getMaterialModelPage(MaterialModelPageReqVO pageReqVO) {
        PageResult<MaterialModelDO> result = materialModelMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<MaterialModelDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialModelDO::getCreator, MaterialModelDO::getUpdater, adminUserApi);
            for (MaterialModelDO materialModelDO : list) {
                materialModelDO.setCreator(userInfoMap.get(Long.valueOf(materialModelDO.getCreator())));
                materialModelDO.setUpdater(userInfoMap.get(Long.valueOf(materialModelDO.getUpdater())));
            }
        }
        return result;
    }

}