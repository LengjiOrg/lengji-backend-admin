package cn.iocoder.yudao.module.pss.service.materialrelation;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialrelation.MaterialRelationDO;
import jakarta.validation.Valid;

/**
 * 物料属性关联关系 Service 接口
 *
 * @author 超级管理员
 */
public interface MaterialRelationService {

    /**
     * 创建物料属性关联关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialRelation(@Valid MaterialRelationSaveReqVO createReqVO);

    /**
     * 更新物料属性关联关系
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialRelation(@Valid MaterialRelationSaveReqVO updateReqVO);

    /**
     * 删除物料属性关联关系
     *
     * @param id 编号
     */
    void deleteMaterialRelation(Integer id);

    /**
     * 获得物料属性关联关系
     *
     * @param id 编号
     * @return 物料属性关联关系
     */
    MaterialRelationDO getMaterialRelation(Integer id);

    /**
     * 获得物料属性关联关系分页
     *
     * @param pageReqVO 分页查询
     * @return 物料属性关联关系分页
     */
    PageResult<MaterialRelationDO> getMaterialRelationPage(MaterialRelationPageReqVO pageReqVO);

}