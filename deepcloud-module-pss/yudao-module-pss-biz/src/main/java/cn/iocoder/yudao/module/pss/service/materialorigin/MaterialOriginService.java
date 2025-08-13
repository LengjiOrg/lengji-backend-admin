package cn.iocoder.yudao.module.pss.service.materialorigin;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialorigin.MaterialOriginDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginSaveReqVO;
import jakarta.validation.Valid;

/**
 * 物料产地字典 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialOriginService {

    /**
     * 创建物料产地字典
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialOrigin(@Valid MaterialOriginSaveReqVO createReqVO);

    /**
     * 更新物料产地字典
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialOrigin(@Valid MaterialOriginSaveReqVO updateReqVO);

    /**
     * 删除物料产地字典
     *
     * @param id 编号
     */
    void deleteMaterialOrigin(Integer id);

    /**
     * 获得物料产地字典
     *
     * @param id 编号
     * @return 物料产地字典
     */
    MaterialOriginDO getMaterialOrigin(Integer id);

    /**
     * 获得物料产地字典分页
     *
     * @param pageReqVO 分页查询
     * @return 物料产地字典分页
     */
    PageResult<MaterialOriginDO> getMaterialOriginPage(MaterialOriginPageReqVO pageReqVO);

}