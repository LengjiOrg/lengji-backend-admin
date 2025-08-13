package cn.iocoder.yudao.module.pss.service.countplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanUpdateReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountScaleBO;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

/**
 * 盘点计划 Service 接口
 *
 * @author 超级管理员
 */
public interface CountPlanService {

    /**
     * 创建盘点计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCountPlan(@Valid CountPlanSaveReqVO createReqVO);

    /**
     * 更新盘点计划
     *
     * @param updateReqVO 更新信息
     */
    void updateCountPlan(@Valid CountPlanSaveReqVO updateReqVO);

    /**
     * 删除盘点计划
     *
     * @param id 编号
     */
    void deleteCountPlan(Long id);

    /**
     * 获得盘点计划
     *
     * @param id 编号
     * @return 盘点计划
     */
    CountPlanRespVO getCountPlan(Long id);

    /**
     * 获得盘点计划分页
     *
     * @param pageReqVO 分页查询
     * @return 盘点计划分页
     */
    PageResult<CountPlanRespVO> getCountPlanPage(CountPlanPageReqVO pageReqVO);

    List<CountPlanRespVO> getCountPlanWithoutPage(CountPlanPageReqVO pageReqVO);

    void startCountPlan(Long id);

    void cancelCountPlan(Long id);

    Map<String, Object> queryCountingTask(String warehouseNo);

    void commitCounting(InventoryCountScaleBO data);

    void updateCountPlanStatus(Long id, Integer status);

    void updateCountingTask(CountPlanUpdateReqVO updateReqVO);
}