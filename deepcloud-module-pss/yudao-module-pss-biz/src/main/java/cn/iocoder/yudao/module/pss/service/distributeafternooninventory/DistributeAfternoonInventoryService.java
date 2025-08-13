package cn.iocoder.yudao.module.pss.service.distributeafternooninventory;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventorySaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsReqVO;

/**
 * 午配库存 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeAfternoonInventoryService {

    /**
     * 创建午配库存
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeAfternoonInventory(DistributeAfternoonInventorySaveReqVO createReqVO);

    /**
     * 更新午配库存
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeAfternoonInventory(DistributeAfternoonInventorySaveReqVO updateReqVO);

    /**
     * 删除午配库存
     *
     * @param id 编号
     */
    void deleteDistributeAfternoonInventory(Integer id);

    /**
     * 获得午配库存
     *
     * @param reqVO 查询条件
     * @return 午配库存
     */
    DistributeAfternoonInventoryRespVO getDistributeAfternoonInventory(DistributeAfternoonInventoryDetailsReqVO reqVO);

    /**
     * 获得午配库存分页
     *
     * @param pageReqVO 分页查询
     * @return 午配库存分页
     */
    PageResult<DistributeAfternoonInventoryRespVO> getDistributeAfternoonInventoryPage(DistributeAfternoonInventoryPageReqVO pageReqVO);

}