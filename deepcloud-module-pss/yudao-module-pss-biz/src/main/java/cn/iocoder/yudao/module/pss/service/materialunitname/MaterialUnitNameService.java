package cn.iocoder.yudao.module.pss.service.materialunitname;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNameSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialunitname.MaterialUnitNameDO;
import jakarta.validation.Valid;

/**
 * 数量单位 Service 接口
 *
 * @author 超级管理员
 */
public interface MaterialUnitNameService {

    /**
     * 创建数量单位
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialUnitName(@Valid MaterialUnitNameSaveReqVO createReqVO);

    /**
     * 更新数量单位
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialUnitName(@Valid MaterialUnitNameSaveReqVO updateReqVO);

    /**
     * 删除数量单位
     *
     * @param id 编号
     */
    void deleteMaterialUnitName(Integer id);

    /**
     * 获得数量单位
     *
     * @param id 编号
     * @return 数量单位
     */
    MaterialUnitNameDO getMaterialUnitName(Integer id);

    /**
     * 获得数量单位分页
     *
     * @param pageReqVO 分页查询
     * @return 数量单位分页
     */
    PageResult<MaterialUnitNameDO> getMaterialUnitNamePage(MaterialUnitNamePageReqVO pageReqVO);

}