package cn.iocoder.yudao.module.pss.service.distributemorningresult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultSaveReqVO;
import jakarta.validation.Valid;

/**
 * 早配结果 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeMorningResultService {

    /**
     * 创建早配结果
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeMorningResult(@Valid DistributeMorningResultSaveReqVO createReqVO);

    /**
     * 更新早配结果
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeMorningResult(@Valid DistributeMorningResultSaveReqVO updateReqVO);

    /**
     * 删除早配结果
     *
     * @param id 编号
     */
    void deleteDistributeMorningResult(Integer id);

    /**
     * 获得早配结果
     *
     * @param id 编号
     * @return 早配结果
     */
    DistributeMorningResultRespVO getDistributeMorningResult(Integer id);

    /**
     * 获得早配结果分页
     *
     * @param pageReqVO 分页查询
     * @return 早配结果分页
     */
    PageResult<DistributeMorningResultRespVO> getDistributeMorningResultPage(DistributeMorningResultPageReqVO pageReqVO);

}