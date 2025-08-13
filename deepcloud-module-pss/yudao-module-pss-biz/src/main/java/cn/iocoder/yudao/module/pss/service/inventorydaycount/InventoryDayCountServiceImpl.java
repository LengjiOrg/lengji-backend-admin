package cn.iocoder.yudao.module.pss.service.inventorydaycount;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount.InventoryDayCountDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaycount.InventoryDayCountMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INVENTORY_DAY_COUNT_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 节点库存盘点明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InventoryDayCountServiceImpl implements InventoryDayCountService {

    @Resource
    private InventoryDayCountMapper inventoryDayCountMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createInventoryDayCount(InventoryDayCountSaveReqVO createReqVO) {
        // 插入
        InventoryDayCountDO inventoryDayCount = BeanUtils.toBean(createReqVO, InventoryDayCountDO.class);
        inventoryDayCountMapper.insert(inventoryDayCount);
        // 返回
        return inventoryDayCount.getId();
    }

    @Override
    public void updateInventoryDayCount(InventoryDayCountSaveReqVO updateReqVO) {
        // 校验存在
        validateInventoryDayCountExists(updateReqVO.getId());
        // 更新
        LambdaUpdateWrapper<InventoryDayCountDO> updateWrapper = new LambdaUpdateWrapper<InventoryDayCountDO>()
                .set(InventoryDayCountDO::getModifyFlag, true)
                .eq(InventoryDayCountDO::getId, updateReqVO);
        inventoryDayCountMapper.update(null, updateWrapper);
    }

    @Override
    public void deleteInventoryDayCount(Integer id) {
        // 校验存在
        validateInventoryDayCountExists(id);
        // 删除
        inventoryDayCountMapper.deleteById(id);
    }

    private void validateInventoryDayCountExists(Integer id) {
        if (inventoryDayCountMapper.selectById(id) == null) {
            throw exception(INVENTORY_DAY_COUNT_NOT_EXISTS);
        }
    }

    @Override
    public InventoryDayCountDO getInventoryDayCount(Integer id) {
        return inventoryDayCountMapper.selectById(id);
    }

    @Override
    public PageResult<InventoryDayCountRespVO> getInventoryDayCountPage(InventoryDayCountPageReqVO pageReqVO) {
        PageResult<InventoryDayCountDO> pageResult = inventoryDayCountMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(pageResult.getList())){
            List<InventoryDayCountDO> list = pageResult.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, InventoryDayCountDO::getCreator, InventoryDayCountDO::getUpdater, adminUserApi);
            for (InventoryDayCountDO inventoryDayCountDO : list) {
                inventoryDayCountDO.setCreator(userInfoMap.get(Long.valueOf(inventoryDayCountDO.getCreator())));
                inventoryDayCountDO.setUpdater(userInfoMap.get(Long.valueOf(inventoryDayCountDO.getUpdater())));
            }
        }
        return new PageResult<>(BeanUtils.toBean(pageResult.getList(), InventoryDayCountRespVO.class), pageResult.getTotal());
    }

}