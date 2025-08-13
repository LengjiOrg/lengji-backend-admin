package cn.iocoder.yudao.module.pss.service.material;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.material.vo.*;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 物料基础信息 Service 接口
 *
 * @author 芋道源码
 */
public interface MaterialService {

    /**
     * 创建物料基础信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterial(@Valid MaterialSaveReqVO createReqVO);

    /**
     * 更新物料基础信息
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterial(@Valid MaterialSaveReqVO updateReqVO);

    /**
     * 删除物料基础信息
     *
     * @param id 编号
     */
    void deleteMaterial(Integer id);

    /**
     * 获得物料基础信息
     *
     * @param id 编号
     * @return 物料基础信息
     */
    MaterialRespVO getMaterial(Integer id);

    /**
     * 获得物料基础信息分页
     *
     * @param pageReqVO 分页查询
     * @return 物料基础信息分页
     */
    PageResult<MaterialRespVO> getMaterialPage(MaterialPageReqVO pageReqVO);

    /**
     * 获取物料详细信息
     *
     * @param materialCodes 物料编码
     * @return 物料信息列表
     */
    List<ScaleMaterialRespVO> getByMaterialCodes(String[] materialCodes);

    /**
     * 获取物料分类树
     *
     * @param classification 分类
     * @return 物料分类树
     */
    List<String> getClassificationTree(String classification);

    /**
     * 查询编码下所有物料
     *
     * @return 物料分类树
     */
    List<MaterialListRespVO> getMaterialList();
}