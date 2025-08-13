package cn.iocoder.yudao.module.pss.service.materialpiecesunitname;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNameSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialpiecesunitname.MaterialPiecesUnitNameDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialpiecesunitname.MaterialPiecesUnitNameMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_PIECES_UNIT_NAME_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_PIECES_UNIT_NAME_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 件数单位 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class MaterialPiecesUnitNameServiceImpl implements MaterialPiecesUnitNameService {

    @Resource
    private MaterialPiecesUnitNameMapper materialPiecesUnitNameMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialPiecesUnitName(MaterialPiecesUnitNameSaveReqVO createReqVO) {
        // 校验名称唯一
        validPiecesUnitNameUnique(createReqVO.getUnitName());
        // 插入
        MaterialPiecesUnitNameDO materialPiecesUnitName = BeanUtils.toBean(createReqVO, MaterialPiecesUnitNameDO.class);
        materialPiecesUnitNameMapper.insert(materialPiecesUnitName);
        // 返回
        return materialPiecesUnitName.getId();
    }

    private void validPiecesUnitNameUnique(String unitName) {
        MaterialPiecesUnitNameDO materialPiecesUnitNameDO = materialPiecesUnitNameMapper.selectOne(MaterialPiecesUnitNameDO::getUnitName, unitName);
        if (materialPiecesUnitNameDO != null) {
            throw exception(MATERIAL_PIECES_UNIT_NAME_EXISTS);
        }
    }

    @Override
    public void updateMaterialPiecesUnitName(MaterialPiecesUnitNameSaveReqVO updateReqVO) {
        // 校验存在
        MaterialPiecesUnitNameDO materialPiecesUnitNameDO = validateMaterialPiecesUnitNameExists(updateReqVO.getId());
        // 校验名称唯一
        if (!StringUtils.equals(updateReqVO.getUnitName(), materialPiecesUnitNameDO.getUnitName())){
            validPiecesUnitNameUnique(updateReqVO.getUnitName());
        }
        // 更新
        MaterialPiecesUnitNameDO updateObj = BeanUtils.toBean(updateReqVO, MaterialPiecesUnitNameDO.class);
        materialPiecesUnitNameMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialPiecesUnitName(Integer id) {
        // 校验存在
        validateMaterialPiecesUnitNameExists(id);
        // 删除
        materialPiecesUnitNameMapper.deleteById(id);
    }

    private MaterialPiecesUnitNameDO validateMaterialPiecesUnitNameExists(Integer id) {
        MaterialPiecesUnitNameDO materialPiecesUnitNameDO = materialPiecesUnitNameMapper.selectById(id);
        if (materialPiecesUnitNameDO == null) {
            throw exception(MATERIAL_PIECES_UNIT_NAME_NOT_EXISTS);
        }
        return materialPiecesUnitNameDO;
    }

    @Override
    public MaterialPiecesUnitNameDO getMaterialPiecesUnitName(Integer id) {
        PageResult<MaterialPiecesUnitNameDO> materialPiecesUnitNamePage = this.getMaterialPiecesUnitNamePage(new MaterialPiecesUnitNamePageReqVO().setId(id));
        if (materialPiecesUnitNamePage.getList().isEmpty()){
            return null;
        }
        return materialPiecesUnitNamePage.getList().get(0);
    }

    @Override
    public PageResult<MaterialPiecesUnitNameDO> getMaterialPiecesUnitNamePage(MaterialPiecesUnitNamePageReqVO pageReqVO) {
        PageResult<MaterialPiecesUnitNameDO> result = materialPiecesUnitNameMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<MaterialPiecesUnitNameDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialPiecesUnitNameDO::getCreator, MaterialPiecesUnitNameDO::getUpdater, adminUserApi);
            for (MaterialPiecesUnitNameDO materialPiecesUnitNameDO : list) {
                materialPiecesUnitNameDO.setCreator(userInfoMap.get(Long.valueOf(materialPiecesUnitNameDO.getCreator())));
                materialPiecesUnitNameDO.setUpdater(userInfoMap.get(Long.valueOf(materialPiecesUnitNameDO.getUpdater())));
            }
        }
        return result;
    }

}