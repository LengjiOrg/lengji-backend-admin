package cn.iocoder.yudao.module.pss.service.materialbrand;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbrand.MaterialBrandDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialbrand.MaterialBrandMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_BRAND_NAME_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_BRAND_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;


/**
 * 品牌字典 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class MaterialBrandServiceImpl implements MaterialBrandService {

    @Resource
    private MaterialBrandMapper materialBrandMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialBrand(MaterialBrandSaveReqVO createReqVO) {
        // 校验品牌名称是否重复
        validBrandUnique(createReqVO.getBrand());
        // 插入
        MaterialBrandDO materialBrand = BeanUtils.toBean(createReqVO, MaterialBrandDO.class);
        materialBrandMapper.insert(materialBrand);
        // 返回
        return materialBrand.getId();
    }

    private void validBrandUnique(String brand) {
        MaterialBrandDO brandDO = materialBrandMapper.selectOne(MaterialBrandDO::getBrand, brand);
        if (brandDO != null) {
            throw exception(MATERIAL_BRAND_NAME_EXISTS);
        }
    }

    @Override
    public void updateMaterialBrand(MaterialBrandSaveReqVO updateReqVO) {
        // 校验存在
        MaterialBrandDO materialBrandDO = validateMaterialBrandExists(updateReqVO.getId());
        // 校验品牌名称是否重复
        if (!StringUtils.equals(updateReqVO.getBrand(), materialBrandDO.getBrand())){
            validBrandUnique(updateReqVO.getBrand());
        }
        // 更新
        MaterialBrandDO updateObj = BeanUtils.toBean(updateReqVO, MaterialBrandDO.class);
        materialBrandMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialBrand(Integer id) {
        // 校验存在
        validateMaterialBrandExists(id);
        // 删除
        materialBrandMapper.deleteById(id);
    }

    private MaterialBrandDO validateMaterialBrandExists(Integer id) {
        MaterialBrandDO materialBrandDO = materialBrandMapper.selectById(id);
        if (materialBrandDO == null) {
            throw exception(MATERIAL_BRAND_NOT_EXISTS);
        }
        return materialBrandDO;
    }

    @Override
    public MaterialBrandDO getMaterialBrand(Integer id) {
        PageResult<MaterialBrandDO> materialBrandPage = this.getMaterialBrandPage(new MaterialBrandPageReqVO().setId(id));
        if (CollUtil.isEmpty(materialBrandPage.getList())){
            return null;
        }
        return materialBrandPage.getList().get(0);
    }

    @Override
    public PageResult<MaterialBrandDO> getMaterialBrandPage(MaterialBrandPageReqVO pageReqVO) {
        PageResult<MaterialBrandDO> result = materialBrandMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<MaterialBrandDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, MaterialBrandDO::getCreator, MaterialBrandDO::getUpdater, adminUserApi);
            for (MaterialBrandDO materialBrandDO : list) {
                materialBrandDO.setCreator(userInfoMap.get(Long.valueOf(materialBrandDO.getCreator())));
                materialBrandDO.setUpdater(userInfoMap.get(Long.valueOf(materialBrandDO.getUpdater())));
            }
        }
        return result;
    }

}