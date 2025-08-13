package cn.iocoder.yudao.module.pss.service.weightdetails;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import jakarta.validation.Valid;

/**
 * 称重明细 Service 接口
 *
 * @author 超级管理员
 */
public interface WeightDetailsService {

    /**
     * 创建称重明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWeightDetails(@Valid WeightDetailsSaveReqVO createReqVO);

    /**
     * 更新称重明细
     *
     * @param updateReqVO 更新信息
     */
    void updateWeightDetails(@Valid WeightDetailsSaveReqVO updateReqVO);

    /**
     * 删除称重明细
     *
     * @param id 编号
     */
    void deleteWeightDetails(Integer id);

    /**
     * 获得称重明细
     *
     * @param id 编号
     * @return 称重明细
     */
    WeightDetailsDO getWeightDetails(Integer id);

    /**
     * 获得称重明细分页
     *
     * @param pageReqVO 分页查询
     * @return 称重明细分页
     */
    PageResult<WeightDetailsDO> getWeightDetailsPage(WeightDetailsPageReqVO pageReqVO);

}