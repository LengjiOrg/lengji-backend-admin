package cn.iocoder.yudao.module.pss.service.materialunitname;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNameSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialunitname.MaterialUnitNameDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialunitname.MaterialUnitNameMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_UNIT_NAME_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_UNIT_NAME__EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 数量单位 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class MaterialUnitNameServiceImpl implements MaterialUnitNameService {

    @Resource
    private MaterialUnitNameMapper materialUnitNameMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialUnitName(MaterialUnitNameSaveReqVO createReqVO) {
        // 校验名称唯一性
        validUnitNameUnique(createReqVO.getUnitName());
        // 插入
        MaterialUnitNameDO materialUnitName = BeanUtils.toBean(createReqVO, MaterialUnitNameDO.class);
        materialUnitNameMapper.insert(materialUnitName);
        // 返回
        return materialUnitName.getId();
    }

    private void validUnitNameUnique(String unitName) {
        MaterialUnitNameDO materialUnitName = materialUnitNameMapper.selectOne(MaterialUnitNameDO::getUnitName, unitName);
        if (materialUnitName != null) {
            throw exception(MATERIAL_UNIT_NAME__EXISTS);
        }
    }

    @Override
    public void updateMaterialUnitName(MaterialUnitNameSaveReqVO updateReqVO) {
        // 校验存在
        MaterialUnitNameDO materialUnitNameDO = validateMaterialUnitNameExists(updateReqVO.getId());
        // 校验名称唯一性
        if (!StringUtils.equals(updateReqVO.getUnitName(), materialUnitNameDO.getUnitName())){
            validUnitNameUnique(updateReqVO.getUnitName());
        }
        // 更新
        MaterialUnitNameDO updateObj = BeanUtils.toBean(updateReqVO, MaterialUnitNameDO.class);
        materialUnitNameMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialUnitName(Integer id) {
        // 校验存在
        validateMaterialUnitNameExists(id);
        // 删除
        materialUnitNameMapper.deleteById(id);
    }

    private MaterialUnitNameDO validateMaterialUnitNameExists(Integer id) {
        MaterialUnitNameDO materialUnitNameDO = materialUnitNameMapper.selectById(id);
        if (materialUnitNameDO == null) {
            throw exception(MATERIAL_UNIT_NAME_NOT_EXISTS);
        }
        return materialUnitNameDO;
    }

    @Override
    public MaterialUnitNameDO getMaterialUnitName(Integer id) {
        PageResult<MaterialUnitNameDO> materialUnitNamePage = this.getMaterialUnitNamePage(new MaterialUnitNamePageReqVO().setId(id));
        if (materialUnitNamePage.getList().isEmpty()){
            return null;
        }
        return materialUnitNamePage.getList().get(0);
    }

    @Override
    public PageResult<MaterialUnitNameDO> getMaterialUnitNamePage(MaterialUnitNamePageReqVO pageReqVO) {
        PageResult<MaterialUnitNameDO> result = materialUnitNameMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<MaterialUnitNameDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialUnitNameDO::getCreator, MaterialUnitNameDO::getUpdater, adminUserApi);
            for (MaterialUnitNameDO materialUnitNameDO : list) {
                materialUnitNameDO.setCreator(userInfoMap.get(Long.valueOf(materialUnitNameDO.getCreator())));
                materialUnitNameDO.setUpdater(userInfoMap.get(Long.valueOf(materialUnitNameDO.getUpdater())));
            }
        }
        return result;
    }

}