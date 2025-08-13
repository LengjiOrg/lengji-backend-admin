package cn.iocoder.yudao.module.pss.service.materialbrand;

import cn.iocoder.yudao.framework.common.pojo.PageResult;

import cn.iocoder.yudao.module.pss.dal.dataobject.materialbrand.MaterialBrandDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandSaveReqVO;
import jakarta.validation.Valid;

/**
 * 品牌字典 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialBrandService {

    /**
     * 创建品牌字典
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialBrand(@Valid MaterialBrandSaveReqVO createReqVO);

    /**
     * 更新品牌字典
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialBrand(@Valid MaterialBrandSaveReqVO updateReqVO);

    /**
     * 删除品牌字典
     *
     * @param id 编号
     */
    void deleteMaterialBrand(Integer id);

    /**
     * 获得品牌字典
     *
     * @param id 编号
     * @return 品牌字典
     */
    MaterialBrandDO getMaterialBrand(Integer id);

    /**
     * 获得品牌字典分页
     *
     * @param pageReqVO 分页查询
     * @return 品牌字典分页
     */
    PageResult<MaterialBrandDO> getMaterialBrandPage(MaterialBrandPageReqVO pageReqVO);

}