package cn.iocoder.yudao.module.pss.service.distributemorningresultdetails;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultScaleRespVO;

import java.util.List;

/**
 * 早配结果明细 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeMorningResultDetailsService {

    /**
     * 创建早配结果明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeMorningResultDetails(DistributeMorningResultDetailsSaveReqVO createReqVO);

    /**
     * 更新早配结果明细
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeMorningResultDetails(DistributeMorningResultDetailsSaveReqVO updateReqVO);

    /**
     * 删除早配结果明细
     *
     * @param id 编号
     */
    void deleteDistributeMorningResultDetails(Integer id);

    /**
     * 获得早配结果明细
     *
     * @param id 编号
     * @return 早配结果明细
     */
    DistributeMorningResultDetailsRespVO getDistributeMorningResultDetails(Integer id);

    /**
     * 获得早配结果明细列表
     *
     * @param reqVO 查询
     * @return 早配结果明细列表
     */
    List<DistributeMorningResultDetailsRespVO> getDistributeMorningResultDetailsList(DistributeMorningResultDetailsReqVO reqVO);

    /**
     * 获得早配称重返回分页
     *
     * @param reqVO 分页查询
     * @return 早配称重返回分页
     */
    PageResult<DistributeMorningResultScaleRespVO> getDistributeMorningResultDetailsPage(DistributeMorningResultDetailsReqVO reqVO);
}