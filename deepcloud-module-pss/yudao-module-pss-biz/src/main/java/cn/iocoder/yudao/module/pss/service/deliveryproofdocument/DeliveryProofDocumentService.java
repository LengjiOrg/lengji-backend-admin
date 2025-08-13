package cn.iocoder.yudao.module.pss.service.deliveryproofdocument;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 到货单证件信息 Service 接口
 *
 * @author 芋道源码
 */
public interface DeliveryProofDocumentService {

    /**
     * 创建到货单证件信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDeliveryProofDocument(@Valid DeliveryProofDocumentSaveReqVO createReqVO);

    /**
     * 更新到货单证件信息
     *
     * @param updateReqVO 更新信息
     */
    void updateDeliveryProofDocument(@Valid DeliveryProofDocumentSaveReqVO updateReqVO);

    /**
     * 删除到货单证件信息
     *
     * @param id 编号
     */
    void deleteDeliveryProofDocument(Integer id);

    /**
     * 获得到货单证件信息
     *
     * @param id 编号
     * @return 到货单证件信息
     */
    DeliveryProofDocumentRespVO getDeliveryProofDocument(Integer id);

    /**
     * 获得到货单证件信息分页
     *
     * @param pageReqVO 分页查询
     * @return 到货单证件信息分页
     */
    PageResult<DeliveryProofDocumentRespVO> selectPage(DeliveryProofDocumentPageReqVO pageReqVO);

    List<DeliveryProofDocumentRespVO> selectWithoutPage(DeliveryProofDocumentPageReqVO pageReqVO);

    void updateProofDocumentStatus(Integer id, Integer status);

    void submit(Integer id);
}