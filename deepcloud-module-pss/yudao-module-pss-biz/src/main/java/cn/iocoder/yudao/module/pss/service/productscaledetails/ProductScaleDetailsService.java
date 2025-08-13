package cn.iocoder.yudao.module.pss.service.productscaledetails;

import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productscaledetails.ProductScaleDetailsDO;

import java.util.List;

/**
 * 成品单个称重明细 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductScaleDetailsService {

    /**
     * 创建成品单个称重明细
     *
     * @param createReqVO 创建信息
     */
    ProductScaleDetailsDO createProductScaleDetails(ProductScaleDetailsSaveReqVO createReqVO);

    /**
     * 更新成品单个称重明细
     *
     * @param updateReqVO 更新信息
     */
    void updateProductScaleDetails(ProductScaleDetailsSaveReqVO updateReqVO);

    /**
     * 获得成品单个称重明细列表
     *
     * @param reqVO 查询
     * @return 成品单个称重明细列表
     */
    List<ProductScaleDetailsRespVO> getProductScaleDetailsList(ProductScaleDetailsReqVO reqVO);

    /**
     * 查询成品单个称重商品列表
     * @return 商品列表
     */
    List<ProductRespVO> queryScaleProductList();

    /**
     * 提交成品单个称重结果
     * @param reqVO 提交信息
     */
    void submitScaleResult(ProductScaleReqVO reqVO);
}