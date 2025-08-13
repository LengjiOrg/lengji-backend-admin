package cn.iocoder.yudao.module.pss.service.materialspec;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialspec.MaterialSpecDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialspec.MaterialSpecMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_SPEC_NAME_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_SPEC_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 物料规格字典 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class MaterialSpecServiceImpl implements MaterialSpecService {

    @Resource
    private MaterialSpecMapper materialSpecMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialSpec(MaterialSpecSaveReqVO createReqVO) {
        // 校验规格名称唯一
        validSpecUnique(createReqVO.getSpec());
        // 插入
        MaterialSpecDO materialSpec = BeanUtils.toBean(createReqVO, MaterialSpecDO.class);
        materialSpecMapper.insert(materialSpec);
        // 返回
        return materialSpec.getId();
    }

    private void validSpecUnique(String spec) {
        MaterialSpecDO specDO = materialSpecMapper.selectOne(MaterialSpecDO::getSpec, spec);
        if (specDO != null) {
            throw exception(MATERIAL_SPEC_NAME_EXISTS);
        }
    }

    @Override
    public void updateMaterialSpec(MaterialSpecSaveReqVO updateReqVO) {
        // 校验存在
        MaterialSpecDO materialSpecDO = validateMaterialSpecExists(updateReqVO.getId());
        // 校验规格名称唯一
        if (!StringUtils.equals(updateReqVO.getSpec(), materialSpecDO.getSpec())){
            validSpecUnique(updateReqVO.getSpec());
        }
        // 更新
        MaterialSpecDO updateObj = BeanUtils.toBean(updateReqVO, MaterialSpecDO.class);
        materialSpecMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialSpec(Integer id) {
        // 校验存在
        validateMaterialSpecExists(id);
        // 删除
        materialSpecMapper.deleteById(id);
    }

    private MaterialSpecDO validateMaterialSpecExists(Integer id) {
        MaterialSpecDO materialSpecDO = materialSpecMapper.selectById(id);
        if (materialSpecDO == null) {
            throw exception(MATERIAL_SPEC_NOT_EXISTS);
        }
        return materialSpecDO;
    }

    @Override
    public MaterialSpecDO getMaterialSpec(Integer id) {
        PageResult<MaterialSpecDO> materialSpecPage = this.getMaterialSpecPage(new MaterialSpecPageReqVO().setId(id));
        if (materialSpecPage.getList().isEmpty()){
            return null;
        }
        return materialSpecPage.getList().get(0);
    }

    @Override
    public PageResult<MaterialSpecDO> getMaterialSpecPage(MaterialSpecPageReqVO pageReqVO) {
        PageResult<MaterialSpecDO> result = materialSpecMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<MaterialSpecDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialSpecDO::getCreator, MaterialSpecDO::getUpdater, adminUserApi);
            for (MaterialSpecDO materialSpecDO : list) {
                materialSpecDO.setCreator(userInfoMap.get(Long.valueOf(materialSpecDO.getCreator())));
                materialSpecDO.setUpdater(userInfoMap.get(Long.valueOf(materialSpecDO.getUpdater())));
            }
        }
        return result;
    }

}