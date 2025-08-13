package cn.iocoder.yudao.module.pss.service.distributeline;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeBoxRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLinePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLineRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLineSaveReqVO;

import java.util.List;

/**
 * 配送线路 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeLineService {

    /**
     * 创建配送线路
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeLine(DistributeLineSaveReqVO createReqVO);

    /**
     * 更新配送线路
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeLine(DistributeLineSaveReqVO updateReqVO);

    /**
     * 删除配送线路
     *
     * @param id 编号
     */
    void deleteDistributeLine(Integer id);

    /**
     * 获得配送线路
     *
     * @param id 编号
     * @return 配送线路
     */
    DistributeLineRespVO getDistributeLine(Integer id);

    /**
     * 获得配送线路分页
     *
     * @param pageReqVO 分页查询
     * @return 配送线路分页
     */
    PageResult<DistributeLineRespVO> getDistributeLinePage(DistributeLinePageReqVO pageReqVO);

    /**
     * 早配盒子数量预估
     * @param resultDate 计划日期
     * @param type 配送类型
     * @return 早配盒子数量预估
     */
    List<DistributeBoxRespVO> calculateDistributeBox(String resultDate, Integer type);
}