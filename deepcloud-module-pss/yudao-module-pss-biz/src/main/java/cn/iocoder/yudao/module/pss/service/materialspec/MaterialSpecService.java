package cn.iocoder.yudao.module.pss.service.materialspec;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialspec.MaterialSpecDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecSaveReqVO;
import jakarta.validation.Valid;

/**
 * 物料规格字典 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialSpecService {

    /**
     * 创建物料规格字典
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialSpec(@Valid MaterialSpecSaveReqVO createReqVO);

    /**
     * 更新物料规格字典
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialSpec(@Valid MaterialSpecSaveReqVO updateReqVO);

    /**
     * 删除物料规格字典
     *
     * @param id 编号
     */
    void deleteMaterialSpec(Integer id);

    /**
     * 获得物料规格字典
     *
     * @param id 编号
     * @return 物料规格字典
     */
    MaterialSpecDO getMaterialSpec(Integer id);

    /**
     * 获得物料规格字典分页
     *
     * @param pageReqVO 分页查询
     * @return 物料规格字典分页
     */
    PageResult<MaterialSpecDO> getMaterialSpecPage(MaterialSpecPageReqVO pageReqVO);

}