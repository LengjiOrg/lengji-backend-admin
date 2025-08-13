package cn.iocoder.yudao.module.pss.service.materialconvertconfig;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 物料转换参数 Service 接口
 *
 * @author 超级管理员
 */
public interface MaterialConvertConfigService {

    /**
     * 创建物料转换参数
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialConvertConfig(@Valid MaterialConvertConfigSaveReqVO createReqVO);

    /**
     * 更新物料转换参数
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialConvertConfig(@Valid MaterialConvertConfigSaveReqVO updateReqVO);

    /**
     * 删除物料转换参数
     *
     * @param id 编号
     */
    void deleteMaterialConvertConfig(Integer id);

    /**
     * 获得物料转换参数
     *
     * @param id 编号
     * @return 半成品转换参数
     */
    MaterialConvertConfigRespVO getMaterialConvertConfig(Integer id);

    /**
     * 获得物料转换参数分页
     *
     * @param pageReqVO 分页查询
     * @return 半成品转换参数分页
     */
    PageResult<MaterialConvertConfigRespVO> getMaterialConvertConfigPage(MaterialConvertConfigPageReqVO pageReqVO);

    /**
     * 获得物料转换参数列表
     *
     * @param pageReqVO 查询
     * @return 半成品转换参数列表
     */
    List<MaterialConvertConfigRespVO> getMaterialConvertConfigWithoutPage(MaterialConvertConfigPageReqVO pageReqVO);

}