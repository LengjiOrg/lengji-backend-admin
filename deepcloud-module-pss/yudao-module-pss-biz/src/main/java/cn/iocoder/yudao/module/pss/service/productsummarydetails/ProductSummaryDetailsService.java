package cn.iocoder.yudao.module.pss.service.productsummarydetails;

import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productsummarydetails.ProductSummaryDetailsDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 成品产量汇总明细 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductSummaryDetailsService {

    /**
     * 创建成品产量汇总明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductSummaryDetails(@Valid ProductSummaryDetailsSaveReqVO createReqVO);

    /**
     * 更新成品产量汇总明细
     *
     * @param updateReqVO 更新信息
     */
    void updateProductSummaryDetails(@Valid ProductSummaryDetailsSaveReqVO updateReqVO);

    /**
     * 删除成品产量汇总明细
     *
     * @param id 编号
     */
    void deleteProductSummaryDetails(Integer id);

    /**
     * 获得成品产量汇总明细
     *
     * @param id 编号
     * @return 成品产量汇总明细
     */
    ProductSummaryDetailsDO getProductSummaryDetails(Integer id);

    /**
     * 获得成品产量汇总明细列表
     *
     * @param reqVO 查询
     * @return 成品产量汇总明细列表
     */
    List<ProductSummaryDetailsRespVO> getProductSummaryDetailsList(ProductSummaryDetailsReqVO reqVO);

}