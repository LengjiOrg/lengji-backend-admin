package cn.iocoder.yudao.module.pss.service.materialmodel;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialmodel.MaterialModelDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelSaveReqVO;
import jakarta.validation.Valid;

/**
 * 物料型号字典 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialModelService {

    /**
     * 创建物料型号字典
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialModel(@Valid MaterialModelSaveReqVO createReqVO);

    /**
     * 更新物料型号字典
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialModel(@Valid MaterialModelSaveReqVO updateReqVO);

    /**
     * 删除物料型号字典
     *
     * @param id 编号
     */
    void deleteMaterialModel(Integer id);

    /**
     * 获得物料型号字典
     *
     * @param id 编号
     * @return 物料型号字典
     */
    MaterialModelDO getMaterialModel(Integer id);

    /**
     * 获得物料型号字典分页
     *
     * @param pageReqVO 分页查询
     * @return 物料型号字典分页
     */
    PageResult<MaterialModelDO> getMaterialModelPage(MaterialModelPageReqVO pageReqVO);

}