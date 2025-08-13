package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductImportExcelVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * ERP 预测模型-每日各商品销售总量计划记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailySalePlanProductDetailService {

  /**
   * 创建ERP 预测模型-每日各商品销售总量计划记录
   *
   * @param createReqVO 创建信息
   * @return 编号
   */
  Long createForecastDailySalePlanProductDetail(
      @Valid ForecastDailySalePlanProductDetailSaveReqVO createReqVO);

  /**
   * 更新ERP 预测模型-每日各商品销售总量计划记录
   *
   * @param createOrUpdateReqList 更新信息
   */
  List<ForecastDailySalePlanProductDetailRespVO> createOrUpdateForecastDailySalePlanProductDetail(Long planId,
      @Valid List<ForecastDailySalePlanProductDetailSaveReqVO> createOrUpdateReqList);

  /**
   * 删除ERP 预测模型-每日各商品销售总量计划记录
   *
   * @param id 编号
   */
  void deleteForecastDailySalePlanProductDetail(Long id);

  /**
   * 获得ERP 预测模型-每日各商品销售总量计划记录
   *
   * @param id 编号
   * @return ERP 预测模型-每日各商品销售总量计划记录
   */
  ForecastDailySalePlanProductDetailDO getForecastDailySalePlanProductDetail(Long id);

  /**
   * 获得ERP 预测模型-每日各商品销售总量计划记录分页
   *
   * @param pageReqVO 分页查询
   * @return ERP 预测模型-每日各商品销售总量计划记录分页
   */
  PageResult<ForecastDailySalePlanProductDetailDO> getForecastDailySalePlanProductDetailPage(
      ForecastDailySalePlanProductDetailPageReqVO pageReqVO);

  /**
   * 同步ERP 预测模型-同步单天各商品预测量
   *
   * @param reqVO 同步日期条件
   * @return ERP 同步后的各商品销售总量
   */
  List<ForecastDailySalePlanProductDetailRespVO> syncForecastDailyProductDetail(
      ForecastDailySalePlanProductDetailSaveReqVO reqVO);

  /**
   * 导入商品预测总量 Excel
   */
  void importDailyProduct(Long id, List<ForecastDailySalePlanProductImportExcelVO> list);
}