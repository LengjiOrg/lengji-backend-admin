package cn.iocoder.yudao.module.pss.service.productinfo;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 商品信息 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductInfoService {

    /**
     * 创建商品信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductInfo(@Valid ProductInfoSaveReqVO createReqVO);

    /**
     * 更新商品信息
     *
     * @param updateReqVO 更新信息
     */
    void updateProductInfo(@Valid ProductInfoSaveReqVO updateReqVO);

    /**
     * 删除商品信息
     *
     * @param id 编号
     */
    void deleteProductInfo(Long id);

    /**
     * 获得商品信息
     *
     * @param id 编号
     * @return 商品信息
     */
    ProductInfoGetRespVO getProductInfo(Long id);

    /**
     * 获得商品信息分页
     *
     * @param pageReqVO 分页查询
     * @return 商品信息分页
     */
    PageResult<ProductInfoRespVO> getProductInfoPage(ProductInfoPageReqVO pageReqVO);

    /**
     * 查询所有信息
     */
    List<ProductInfoDO> getProductInfoList();


}