package cn.iocoder.yudao.module.pss.service.inventorydaycount;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount.InventoryDayCountDO;
import jakarta.validation.Valid;

/**
 * 节点库存盘点明细 Service 接口
 *
 * @author 超级管理员
 */
public interface InventoryDayCountService {

    /**
     * 创建节点库存盘点明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createInventoryDayCount(@Valid InventoryDayCountSaveReqVO createReqVO);

    /**
     * 更新节点库存盘点明细
     *
     * @param updateReqVO 更新信息
     */
    void updateInventoryDayCount(@Valid InventoryDayCountSaveReqVO updateReqVO);

    /**
     * 删除节点库存盘点明细
     *
     * @param id 编号
     */
    void deleteInventoryDayCount(Integer id);

    /**
     * 获得节点库存盘点明细
     *
     * @param id 编号
     * @return 节点库存盘点明细
     */
    InventoryDayCountDO getInventoryDayCount(Integer id);

    /**
     * 获得节点库存盘点明细分页
     *
     * @param pageReqVO 分页查询
     * @return 节点库存盘点明细分页
     */
    PageResult<InventoryDayCountRespVO> getInventoryDayCountPage(InventoryDayCountPageReqVO pageReqVO);

}