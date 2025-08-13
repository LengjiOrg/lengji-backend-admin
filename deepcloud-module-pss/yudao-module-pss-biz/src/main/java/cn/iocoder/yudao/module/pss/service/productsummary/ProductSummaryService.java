package cn.iocoder.yudao.module.pss.service.productsummary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummarySaveReqVO;
import jakarta.validation.Valid;

/**
 * 成品产量汇总 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductSummaryService {

    /**
     * 创建成品产量汇总
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductSummary(@Valid ProductSummarySaveReqVO createReqVO);

    /**
     * 更新成品产量汇总
     *
     * @param updateReqVO 更新信息
     */
    void updateProductSummary(@Valid ProductSummarySaveReqVO updateReqVO);

    /**
     * 删除成品产量汇总
     *
     * @param id 编号
     */
    void deleteProductSummary(Integer id);

    /**
     * 获得成品产量汇总
     *
     * @param id 编号
     * @return 成品产量汇总
     */
    ProductSummaryRespVO getProductSummary(Integer id, String productCode, String productName);

    /**
     * 获得成品产量汇总分页
     *
     * @param pageReqVO 分页查询
     * @return 成品产量汇总分页
     */
    PageResult<ProductSummaryRespVO> getProductSummaryPage(ProductSummaryPageReqVO pageReqVO);

}