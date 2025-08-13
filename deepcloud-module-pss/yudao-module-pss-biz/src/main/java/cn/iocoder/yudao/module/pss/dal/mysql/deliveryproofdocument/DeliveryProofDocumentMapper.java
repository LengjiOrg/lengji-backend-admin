package cn.iocoder.yudao.module.pss.dal.mysql.deliveryproofdocument;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierDetailsVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryproofdocument.DeliveryProofDocumentDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 到货单证件信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface DeliveryProofDocumentMapper extends BaseMapperX<DeliveryProofDocumentDO> {

    IPage<DeliveryProofDocumentRespVO> selectPage(IPage<SupplierDetailsVO> page, @Param("query") DeliveryProofDocumentPageReqVO pageReqVO);

    List<DeliveryProofDocumentRespVO> selectWithoutPage(@Param("query") DeliveryProofDocumentPageReqVO pageReqVO);
}