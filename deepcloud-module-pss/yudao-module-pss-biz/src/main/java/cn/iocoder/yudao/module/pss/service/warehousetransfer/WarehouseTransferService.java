package cn.iocoder.yudao.module.pss.service.warehousetransfer;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.*;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 调拨计划单 Service 接口
 *
 * @author 芋道源码
 */
public interface WarehouseTransferService {

    /**
     * 创建调拨计划单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWarehouseTransfer(@Valid WarehouseTransferSaveReqVO createReqVO);

    /**
     * 更新调拨计划单
     *
     * @param updateReqVO 更新信息
     */
    void updateWarehouseTransfer(@Valid WarehouseTransferSaveReqVO updateReqVO);

    /**
     * 删除调拨计划单
     *
     * @param id 编号
     */
    void deleteWarehouseTransfer(Integer id);

    /**
     * 获得调拨计划单
     *
     * @param id 编号
     * @return 调拨计划单
     */
    WarehouseTransferRespVO getWarehouseTransfer(Integer id);

    /**
     * 获得调拨计划单分页
     *
     * @param pageReqVO 分页查询
     * @return 调拨计划单分页
     */
    PageResult<WarehouseTransferRespVO> getWarehouseTransferPage(WarehouseTransferPageReqVO pageReqVO);

    /**
     * 获得调拨计划单不分页
     *
     * @param pageReqVO 分页查询
     * @return 调拨计划单分页
     */
    List<WarehouseTransferRespVO> getWarehouseTransferWithoutPage(WarehouseTransferPageReqVO pageReqVO);

    /**
     * 根据仓库编号获取调拨计划单
     *
     * @param warehouseNo 仓库编号，调入或调出仓库
     * @return 计划单列表
     */
    List<WarehouseTransferScaleVO> queryByWarehouse(String warehouseNo);

    /**
     * 提交调拨称重出入库数据
     *
     * @param data 称重数据
     */
    void commitTransferWeight(TransferScaleBO data);
}