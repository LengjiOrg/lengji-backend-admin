package cn.iocoder.yudao.module.pss.service.materialbatchinfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo.MaterialBatchInfoDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoSaveReqVO;
import jakarta.validation.Valid;

/**
 * 物料批次记录 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialBatchInfoService {

    /**
     * 创建物料批次记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMaterialBatchInfo(@Valid MaterialBatchInfoSaveReqVO createReqVO);

    /**
     * 更新物料批次记录
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialBatchInfo(@Valid MaterialBatchInfoSaveReqVO updateReqVO);

    /**
     * 删除物料批次记录
     *
     * @param id 编号
     */
    void deleteMaterialBatchInfo(Long id);

    /**
     * 获得物料批次记录
     *
     * @param id 编号
     * @return 物料批次记录
     */
    MaterialBatchInfoDO getMaterialBatchInfo(Long id);

    /**
     * 获得物料批次记录分页
     *
     * @param pageReqVO 分页查询
     * @return 物料批次记录分页
     */
    PageResult<MaterialBatchInfoRespVO> getMaterialBatchInfoPage(MaterialBatchInfoPageReqVO pageReqVO);

}