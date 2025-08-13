package cn.iocoder.yudao.module.pss.service.inventorylinesetting;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingSaveReqVO;
import jakarta.validation.Valid;

/**
 * 库存红黄线设置 Service 接口
 *
 * @author 超级管理员
 */
public interface InventoryLineSettingService {

    /**
     * 创建库存红黄线设置
     *
     * @param createReqVO 创建信息
     */
    void createInventoryLineSetting(@Valid InventoryLineSettingSaveReqVO createReqVO);

    /**
     * 更新库存红黄线设置
     *
     * @param updateReqVO 更新信息
     */
    void updateInventoryLineSetting(@Valid InventoryLineSettingSaveReqVO updateReqVO);

    /**
     * 删除库存红黄线设置
     *
     * @param id 编号
     */
    void deleteInventoryLineSetting(Integer id);

    /**
     * 获得库存红黄线设置
     *
     * @param id 编号
     * @return 库存红黄线设置
     */
    InventoryLineSettingRespVO getInventoryLineSetting(Integer id);

    /**
     * 获得库存红黄线设置分页
     *
     * @param pageReqVO 分页查询
     * @return 库存红黄线设置分页
     */
    PageResult<InventoryLineSettingRespVO> getInventoryLineSettingPage(InventoryLineSettingPageReqVO pageReqVO);

}