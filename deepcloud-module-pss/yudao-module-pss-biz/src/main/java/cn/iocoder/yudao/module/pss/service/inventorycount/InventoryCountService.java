package cn.iocoder.yudao.module.pss.service.inventorycount;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycount.InventoryCountDO;
import jakarta.validation.Valid;

/**
 * 仓库盘点任务 Service 接口
 *
 * @author 超级管理员
 */
public interface InventoryCountService {

    /**
     * 创建仓库盘点任务
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInventoryCount(@Valid InventoryCountSaveReqVO createReqVO);

    /**
     * 更新仓库盘点任务
     *
     * @param updateReqVO 更新信息
     */
    void updateInventoryCount(@Valid InventoryCountSaveReqVO updateReqVO);

    /**
     * 删除仓库盘点任务
     *
     * @param id 编号
     */
    void deleteInventoryCount(Long id);

    /**
     * 获得仓库盘点任务
     *
     * @param id 编号
     * @return 仓库盘点任务
     */
    InventoryCountDO getInventoryCount(Long id);

    /**
     * 获得仓库盘点任务分页
     *
     * @param pageReqVO 分页查询
     * @return 仓库盘点任务分页
     */
    PageResult<InventoryCountDO> getInventoryCountPage(InventoryCountPageReqVO pageReqVO);

}