package cn.iocoder.yudao.module.pss.service.materialorigin;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialorigin.MaterialOriginDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialorigin.MaterialOriginMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_ORIGIN_NAME_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_ORIGIN_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 物料产地字典 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class MaterialOriginServiceImpl implements MaterialOriginService {

    @Resource
    private MaterialOriginMapper materialOriginMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialOrigin(MaterialOriginSaveReqVO createReqVO) {
        // 校验产地名称唯一
        validOriginUnique(createReqVO.getOrigin());
        // 插入
        MaterialOriginDO materialOrigin = BeanUtils.toBean(createReqVO, MaterialOriginDO.class);
        materialOriginMapper.insert(materialOrigin);
        // 返回
        return materialOrigin.getId();
    }

    private void validOriginUnique(String origin) {
        MaterialOriginDO originDO = materialOriginMapper.selectOne(MaterialOriginDO::getOrigin, origin);
        if (originDO != null) {
            throw exception(MATERIAL_ORIGIN_NAME_EXISTS);
        }
    }

    @Override
    public void updateMaterialOrigin(MaterialOriginSaveReqVO updateReqVO) {
        // 校验存在
        MaterialOriginDO materialOriginDO = validateMaterialOriginExists(updateReqVO.getId());
        // 校验产地名称唯一
        if (!StringUtils.equals(updateReqVO.getOrigin(), materialOriginDO.getOrigin())){
            validOriginUnique(updateReqVO.getOrigin());
        }
        // 更新
        MaterialOriginDO updateObj = BeanUtils.toBean(updateReqVO, MaterialOriginDO.class);
        materialOriginMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialOrigin(Integer id) {
        // 校验存在
        validateMaterialOriginExists(id);
        // 删除
        materialOriginMapper.deleteById(id);
    }

    private MaterialOriginDO validateMaterialOriginExists(Integer id) {
        MaterialOriginDO materialOriginDO = materialOriginMapper.selectById(id);
        if (materialOriginDO == null) {
            throw exception(MATERIAL_ORIGIN_NOT_EXISTS);
        }
        return materialOriginDO;
    }

    @Override
    public MaterialOriginDO getMaterialOrigin(Integer id) {
        PageResult<MaterialOriginDO> materialOriginPage = this.getMaterialOriginPage(new MaterialOriginPageReqVO().setId(id));
        if (materialOriginPage.getList().isEmpty()){
            return null;
        }
        return materialOriginPage.getList().get(0);
    }

    @Override
    public PageResult<MaterialOriginDO> getMaterialOriginPage(MaterialOriginPageReqVO pageReqVO) {
        PageResult<MaterialOriginDO> result = materialOriginMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<MaterialOriginDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialOriginDO::getCreator, MaterialOriginDO::getUpdater, adminUserApi);
            for (MaterialOriginDO materialOriginDO : list) {
                materialOriginDO.setCreator(userInfoMap.get(Long.valueOf(materialOriginDO.getCreator())));
                materialOriginDO.setUpdater(userInfoMap.get(Long.valueOf(materialOriginDO.getUpdater())));
            }
        }
        return result;
    }

}