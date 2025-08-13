package cn.iocoder.yudao.module.pss.service.scaleinformation;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 秤基本信息 Service 接口
 *
 * @author 超级管理员
 */
public interface ScaleInformationService {

    /**
     * 通过秤编号查询日盘物料分组
     *
     * @param
     * @return 编号
     */
    List<String> queryDayEndGroupsByScaleCode(@Valid ScaleInformationInfoVO createReqVO);
    /**
     * 创建秤基本信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createScaleInformation(@Valid ScaleInformationSaveReqVO createReqVO);

    /**
     * 更新秤基本信息
     *
     * @param updateReqVO 更新信息
     */
    void updateScaleInformation(@Valid ScaleInformationSaveReqVO updateReqVO);

    /**
     * 删除秤基本信息
     *
     * @param id 编号
     */
    void deleteScaleInformation(Integer id);

    /**
     * 获得秤基本信息
     *
     * @param id 编号
     * @return 秤基本信息
     */
    ScaleInformationRespVO getScaleInformation(Integer id);

    /**
     * 获得秤基本信息分页
     *
     * @param pageReqVO 分页查询
     * @return 秤基本信息分页
     */
    PageResult<ScaleInformationRespVO> getScaleInformationPage(ScaleInformationPageReqVO pageReqVO);

    /**
     * 获得秤基本信息列表
     *
     * @param reqVO 查询
     * @return 秤基本信息列表
     */
    List<ScaleInformationRespVO> getScaleInformationWithoutPage(ScaleInformationPageReqVO reqVO);

    /**
     * 获得秤基本信息列表
     *
     * @param reqVO 列表查询
     * @return 秤基本信息列表
     */
    List<ScaleInformationRespVO> getScaleInformationList(ScaleInformationPageReqVO reqVO);
}