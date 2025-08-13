package cn.iocoder.yudao.module.pss.service.distributeninemodifyproduct;

import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 九点配调整商品编码 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeNineModifyProductService {

    /**
     * 创建九点配调整商品编码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeNineModifyProduct(@Valid DistributeNineModifyProductSaveReqVO createReqVO);

    /**
     * 更新九点配调整商品编码
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeNineModifyProduct(@Valid DistributeNineModifyProductSaveReqVO updateReqVO);

    /**
     * 删除九点配调整商品编码
     *
     * @param id 编号
     */
    void deleteDistributeNineModifyProduct(Integer id);

    /**
     * 获得九点配调整商品编码
     *
     * @param id 编号
     * @return 九点配调整商品编码
     */
    DistributeNineModifyProductRespVO getDistributeNineModifyProduct(Integer id);

    /**
     * 获得九点配调整商品编码列表
     *
     * @param reqVO 查询
     * @return 九点配调整商品编码列表
     */
    List<DistributeNineModifyProductRespVO> getDistributeNineModifyProductList(DistributeNineModifyProductReqVO reqVO);

}