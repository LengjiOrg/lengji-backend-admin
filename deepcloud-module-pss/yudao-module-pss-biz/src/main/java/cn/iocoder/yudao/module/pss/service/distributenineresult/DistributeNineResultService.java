package cn.iocoder.yudao.module.pss.service.distributenineresult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultSaveReqVO;
import jakarta.validation.Valid;

/**
 * 九点配结果 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeNineResultService {

    /**
     * 创建九点配结果
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeNineResult(@Valid DistributeNineResultSaveReqVO createReqVO);

    /**
     * 更新九点配结果
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeNineResult(@Valid DistributeNineResultSaveReqVO updateReqVO);

    /**
     * 删除九点配结果
     *
     * @param id 编号
     */
    void deleteDistributeNineResult(Integer id);

    /**
     * 获得九点配结果
     *
     * @param id 编号
     * @return 九点配结果
     */
    DistributeNineResultRespVO getDistributeNineResult(Integer id);

    /**
     * 获得九点配结果分页
     *
     * @param pageReqVO 分页查询
     * @return 九点配结果分页
     */
    PageResult<DistributeNineResultRespVO> getDistributeNineResultPage(DistributeNineResultPageReqVO pageReqVO);

}