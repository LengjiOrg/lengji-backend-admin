package cn.iocoder.yudao.module.pss.service.scalegroupinformation;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 秤分组管理 Service 接口
 *
 * @author 超级管理员
 */
public interface ScaleGroupInformationService {

    /**
     * 创建秤分组管理
     *
     * @param createReqVO 创建信息
     */
    Integer createScaleGroupInformation(@Valid ScaleGroupInformationSaveReqVO createReqVO);

    /**
     * 更新秤分组管理
     *
     * @param updateReqVO 更新信息
     */
    void updateScaleGroupInformation(@Valid ScaleGroupInformationSaveReqVO updateReqVO);

    /**
     * 删除秤分组管理
     *
     * @param id 编号
     */
    void deleteScaleGroupInformation(Integer id);

    /**
     * 获得秤分组管理
     *
     * @param scaleCode 秤编码
     * @param warehouseNo 仓库编号
     * @return 秤分组管理
     */
    ScaleGroupInformationRespVO getScaleGroupInformation(String scaleCode, Integer groupId, String warehouseNo);

    /**
     * 获得秤分组管理分页
     *
     * @param pageReqVO 分页查询
     * @return 秤分组管理分页
     */
    PageResult<ScaleGroupInformationRespVO> getScaleGroupInformationPage(ScaleGroupInformationPageReqVO pageReqVO);

    /**
     * 获得秤分组管理列表
     * @param pageReqVO
     * @return
     */
    List<ScaleGroupInformationRespVO> getScaleGroupInformationWithoutPage(ScaleGroupInformationPageReqVO pageReqVO);
}