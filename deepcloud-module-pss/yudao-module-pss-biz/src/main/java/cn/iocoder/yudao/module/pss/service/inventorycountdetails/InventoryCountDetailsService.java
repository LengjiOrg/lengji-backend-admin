package cn.iocoder.yudao.module.pss.service.inventorycountdetails;

import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 仓库盘点物料明细 Service 接口
 *
 * @author 超级管理员
 */
public interface InventoryCountDetailsService {

    /**
     * 创建仓库盘点物料明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInventoryCountDetails(@Valid InventoryCountDetailsSaveReqVO createReqVO);

    /**
     * 更新仓库盘点物料明细
     *
     * @param updateReqVO 更新信息
     */
    void updateInventoryCountDetails(@Valid InventoryCountDetailsSaveReqVO updateReqVO);

    /**
     * 删除仓库盘点物料明细
     *
     * @param id 编号
     */
    void deleteInventoryCountDetails(Long id);

    /**
     * 获得仓库盘点物料明细
     *
     * @param id 编号
     * @return 仓库盘点物料明细
     */
    InventoryCountDetailsRespVO getInventoryCountDetails(Long id);

    /**
     * 获得仓库盘点物料明细列表
     *
     * @param reqVO 查询
     * @return 仓库盘点物料明细列表
     */
    List<InventoryCountDetailsRespVO> getInventoryCountDetailsList(InventoryCountDetailsReqVO reqVO);

}