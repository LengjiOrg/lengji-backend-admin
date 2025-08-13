package cn.iocoder.yudao.module.erp.service.forecastHoliday;

import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidayPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidaySaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 预测模型-节假日维护 Service 接口
 *
 * @author zong peng
 */
public interface ForecastHolidayService {

    /**
     * 创建ERP 预测模型-节假日维护
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastHoliday(@Valid ForecastHolidaySaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-节假日维护
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastHoliday(@Valid ForecastHolidaySaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-节假日维护
     *
     * @param id 编号
     */
    void deleteForecastHoliday(Long id);

    /**
     * 获得ERP 预测模型-节假日维护
     *
     * @param id 编号
     * @return ERP 预测模型-节假日维护
     */
    ForecastHolidayDO getForecastHoliday(Long id);

    /**
     * 获得ERP 预测模型-节假日维护分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-节假日维护分页
     */
    PageResult<ForecastHolidayDO> getForecastHolidayPage(ForecastHolidayPageReqVO pageReqVO);

}