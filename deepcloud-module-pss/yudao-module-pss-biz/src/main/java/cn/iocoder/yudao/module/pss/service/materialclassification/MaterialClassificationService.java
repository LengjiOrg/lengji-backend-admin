package cn.iocoder.yudao.module.pss.service.materialclassification;

import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationQueryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 物料分类信息 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialClassificationService {

    /**
     * 创建物料分类信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialClassification(@Valid MaterialClassificationSaveReqVO createReqVO);

    /**
     * 更新物料分类信息
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialClassification(@Valid MaterialClassificationSaveReqVO updateReqVO);

    /**
     * 删除物料分类信息
     *
     * @param id 编号
     */
    void deleteMaterialClassification(Integer id);

    /**
     * 获得物料分类信息
     *
     * @param id 编号
     * @return 物料分类信息
     */
    MaterialClassificationRespVO getMaterialClassification(Integer id);

    /**
     * 获得物料分类信息
     *
     * @param  reqVO 查询
     * @return 物料分类信息
     */
    List<MaterialClassificationRespVO> getMaterialClassificationList(MaterialClassificationQueryReqVO reqVO);

    List<MaterialClassificationExportVO> getExportData(MaterialClassificationQueryReqVO reqVO);
}