package cn.iocoder.yudao.module.pss.service.distributenineresultdetails;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultScaleRespVO;

import java.util.List;

/**
 * 九点配结果明细 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeNineResultDetailsService {

    /**
     * 创建九点配结果明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeNineResultDetails(DistributeNineResultDetailsSaveReqVO createReqVO);

    /**
     * 更新九点配结果明细
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeNineResultDetails(DistributeNineResultDetailsSaveReqVO updateReqVO);

    /**
     * 删除九点配结果明细
     *
     * @param id 编号
     */
    void deleteDistributeNineResultDetails(Integer id);

    /**
     * 获得九点配结果明细
     *
     * @param id 编号
     * @return 九点配结果明细
     */
    DistributeNineResultDetailsRespVO getDistributeNineResultDetails(Integer id);

    /**
     * 获得九点配结果明细列表
     *
     * @param reqVO 查询
     * @return 九点配结果明细列表
     */
    List<DistributeNineResultDetailsRespVO> getDistributeNineResultDetailsList(DistributeNineResultDetailsReqVO reqVO);

    /**
     * 获得九点配称重返回分页
     *
     * @param reqVO 分页查询
     * @return 九点配称重返回分页
     */
    PageResult<DistributeNineResultScaleRespVO> getDistributeNineResultDetailsPage(DistributeNineResultDetailsReqVO reqVO);
}