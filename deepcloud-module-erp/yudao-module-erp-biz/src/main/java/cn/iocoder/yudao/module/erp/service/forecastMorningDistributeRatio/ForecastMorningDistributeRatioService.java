package cn.iocoder.yudao.module.erp.service.forecastMorningDistributeRatio;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastMorningDistributeRatio.ForecastMorningDistributeRatioDO;
import jakarta.validation.Valid;

/**
 * ERP 预测模型-早配比例系数关系记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastMorningDistributeRatioService {

    /**
     * 创建ERP 预测模型-早配比例系数关系记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastMorningDistributeRatio(@Valid ForecastMorningDistributeRatioSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-早配比例系数关系记录
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastMorningDistributeRatio(@Valid ForecastMorningDistributeRatioSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-早配比例系数关系记录
     *
     * @param id 编号
     */
    void deleteForecastMorningDistributeRatio(Long id);

    /**
     * 获得ERP 预测模型-早配比例系数关系记录
     *
     * @param id 编号
     * @return ERP 预测模型-早配比例系数关系记录
     */
    ForecastMorningDistributeRatioDO getForecastMorningDistributeRatio(Long id);

    /**
     * 获得ERP 预测模型-早配比例系数关系记录分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-早配比例系数关系记录分页
     */
    PageResult<ForecastMorningDistributeRatioDO> getForecastMorningDistributeRatioPage(ForecastMorningDistributeRatioPageReqVO pageReqVO);

}