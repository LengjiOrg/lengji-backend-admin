package cn.iocoder.yudao.module.pss.service.distributeafternoonresult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultSaveReqVO;
import jakarta.validation.Valid;

/**
 * 午配结果 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeAfternoonResultService {

    /**
     * 创建午配结果
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeAfternoonResult(@Valid DistributeAfternoonResultSaveReqVO createReqVO);

    /**
     * 更新午配结果
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeAfternoonResult(@Valid DistributeAfternoonResultSaveReqVO updateReqVO);

    /**
     * 删除午配结果
     *
     * @param id 编号
     */
    void deleteDistributeAfternoonResult(Integer id);

    /**
     * 获得午配结果
     *
     * @param id 编号
     * @return 午配结果
     */
    DistributeAfternoonResultRespVO getDistributeAfternoonResult(Integer id);

    /**
     * 获得午配结果分页
     *
     * @param pageReqVO 分页查询
     * @return 午配结果分页
     */
    PageResult<DistributeAfternoonResultRespVO> getDistributeAfternoonResultPage(DistributeAfternoonResultPageReqVO pageReqVO);

}