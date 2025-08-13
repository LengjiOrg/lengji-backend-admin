package cn.iocoder.yudao.module.pss.service.distributepackageplan;

import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 早配结果包装计划 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributePackagePlanService {

    /**
     * 创建早配结果包装计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributePackagePlan(@Valid DistributePackagePlanSaveReqVO createReqVO);

    /**
     * 更新早配结果包装计划
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributePackagePlan(@Valid DistributePackagePlanSaveReqVO updateReqVO);

    /**
     * 删除早配结果包装计划
     *
     * @param id 编号
     */
    void deleteDistributePackagePlan(Integer id);

    /**
     * 获得早配结果包装计划
     *
     * @param id 编号
     * @return 早配结果包装计划
     */
    DistributePackagePlanRespVO getDistributePackagePlan(Integer id);

    /**
     * 获得早配结果包装计划列表
     *
     * @param reqVO 查询
     * @return 早配结果包装计划列表
     */
    List<DistributePackagePlanRespVO> getDistributePackagePlanList(DistributePackagePlanReqVO reqVO);

}