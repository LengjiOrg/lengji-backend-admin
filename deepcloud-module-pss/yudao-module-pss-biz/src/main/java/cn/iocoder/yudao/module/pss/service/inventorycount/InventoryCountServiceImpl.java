package cn.iocoder.yudao.module.pss.service.inventorycount;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycount.InventoryCountDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorycount.InventoryCountMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INVENTORY_COUNT_NOT_EXISTS;

/**
 * 仓库盘点任务 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InventoryCountServiceImpl implements InventoryCountService {

    @Resource
    private InventoryCountMapper inventoryCountMapper;

    @Override
    public Long createInventoryCount(InventoryCountSaveReqVO createReqVO) {
        // 插入
        InventoryCountDO inventoryCount = BeanUtils.toBean(createReqVO, InventoryCountDO.class);
        inventoryCountMapper.insert(inventoryCount);
        // 返回
        return inventoryCount.getId();
    }

    @Override
    public void updateInventoryCount(InventoryCountSaveReqVO updateReqVO) {
        // 校验存在
        validateInventoryCountExists(updateReqVO.getId());
        // 更新
        InventoryCountDO updateObj = BeanUtils.toBean(updateReqVO, InventoryCountDO.class);
        inventoryCountMapper.updateById(updateObj);
    }

    @Override
    public void deleteInventoryCount(Long id) {
        // 校验存在
        validateInventoryCountExists(id);
        // 删除
        inventoryCountMapper.deleteById(id);
    }

    private void validateInventoryCountExists(Long id) {
        if (inventoryCountMapper.selectById(id) == null) {
            throw exception(INVENTORY_COUNT_NOT_EXISTS);
        }
    }

    @Override
    public InventoryCountDO getInventoryCount(Long id) {
        return inventoryCountMapper.selectById(id);
    }

    @Override
    public PageResult<InventoryCountDO> getInventoryCountPage(InventoryCountPageReqVO pageReqVO) {
        return inventoryCountMapper.selectPage(pageReqVO);
    }

}