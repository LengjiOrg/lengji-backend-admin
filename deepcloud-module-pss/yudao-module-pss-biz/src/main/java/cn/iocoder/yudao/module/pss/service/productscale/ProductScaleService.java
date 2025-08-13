package cn.iocoder.yudao.module.pss.service.productscale;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScalePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleSaveReqVO;

/**
 * 成品单个称重 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductScaleService {

    /**
     * 创建成品单个称重
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createProductScale(ProductScaleSaveReqVO createReqVO);

    /**
     * 删除成品单个称重
     *
     * @param id 编号
     */
    void deleteProductScale(Integer id);

    /**
     * 获得成品单个称重明细
     *
     * @param id 编号
     * @return 成品单个称重明细
     */
    ProductScaleRespVO getProductScale(Integer id, String productCode, String productName);

    /**
     * 获得成品单个称重分页
     *
     * @param pageReqVO 分页查询
     * @return 成品单个称重分页
     */
    PageResult<ProductScaleRespVO> getProductScalePage(ProductScalePageReqVO pageReqVO);

    /**
     * 提交成品单个称重
     * @param id 编号
     */
    void submitProductScale(Integer id);

    /**
     * 撤销成品单个称重
     * @param id 编号
     */
    void recallProductScale(Integer id);

}