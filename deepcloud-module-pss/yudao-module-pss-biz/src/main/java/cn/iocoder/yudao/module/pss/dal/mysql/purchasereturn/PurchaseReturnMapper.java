package cn.iocoder.yudao.module.pss.dal.mysql.purchasereturn;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.PurchaseReturnBatchInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.PurchaseReturnPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.PurchaseReturnRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.PurchaseReturnScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchasereturn.PurchaseReturnDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 采购退货单 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface PurchaseReturnMapper extends BaseMapperX<PurchaseReturnDO> {

    IPage<PurchaseReturnRespVO> selectPage(IPage<?> page, @Param("query") PurchaseReturnPageReqVO reqVO);

    List<PurchaseReturnRespVO> selectWithoutPage(@Param("query") PurchaseReturnPageReqVO pageReqVO);

    List<PurchaseReturnBatchInfoVO> getReturnBatchInfo(@Param("id") Long id);

    List<PurchaseReturnScaleVO> queryByWarehouse(@Param("warehouseNo") String warehouseNo);
}