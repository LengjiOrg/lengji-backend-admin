package cn.iocoder.yudao.module.pss.service.materialpiecesunitname;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNameSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialpiecesunitname.MaterialPiecesUnitNameDO;
import jakarta.validation.Valid;

/**
 * 件数单位 Service 接口
 *
 * @author 超级管理员
 */
public interface MaterialPiecesUnitNameService {

    /**
     * 创建件数单位
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialPiecesUnitName(@Valid MaterialPiecesUnitNameSaveReqVO createReqVO);

    /**
     * 更新件数单位
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialPiecesUnitName(@Valid MaterialPiecesUnitNameSaveReqVO updateReqVO);

    /**
     * 删除件数单位
     *
     * @param id 编号
     */
    void deleteMaterialPiecesUnitName(Integer id);

    /**
     * 获得件数单位
     *
     * @param id 编号
     * @return 件数单位
     */
    MaterialPiecesUnitNameDO getMaterialPiecesUnitName(Integer id);

    /**
     * 获得件数单位分页
     *
     * @param pageReqVO 分页查询
     * @return 件数单位分页
     */
    PageResult<MaterialPiecesUnitNameDO> getMaterialPiecesUnitNamePage(MaterialPiecesUnitNamePageReqVO pageReqVO);

}