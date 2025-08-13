package cn.iocoder.yudao.module.pss.service.distributeafternoonresultdetails;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultScaleRespVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 午配结果明细 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeAfternoonResultDetailsService {

    /**
     * 创建午配结果明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeAfternoonResultDetails(@Valid DistributeAfternoonResultDetailsSaveReqVO createReqVO);

    /**
     * 更新午配结果明细
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeAfternoonResultDetails(@Valid DistributeAfternoonResultDetailsSaveReqVO updateReqVO);

    /**
     * 删除午配结果明细
     *
     * @param id 编号
     */
    void deleteDistributeAfternoonResultDetails(Integer id);

    /**
     * 获得午配结果明细
     *
     * @param id 编号
     * @return 午配结果明细
     */
    DistributeAfternoonResultDetailsRespVO getDistributeAfternoonResultDetails(Integer id);

    /**
     * 获得午配结果明细列表
     *
     * @param reqVO 查询
     * @return 午配结果明细列表
     */
    List<DistributeAfternoonResultDetailsRespVO> getDistributeAfternoonResultDetailsList(DistributeAfternoonResultDetailsReqVO reqVO);

    /**
     * 获得午配称重返回分页
     *
     * @param reqVO 分页查询
     * @return 午配称重返回分页
     */
    PageResult<DistributeAfternoonResultScaleRespVO> getDistributeAfternoonResultDetailsPage(DistributeAfternoonResultDetailsReqVO reqVO);
}