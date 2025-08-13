package cn.iocoder.yudao.module.pss.service.inventorycountdetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycountdetails.InventoryCountDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorycountdetails.InventoryCountDetailsMapper;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INVENTORY_COUNT_DETAILS_NOT_EXISTS;

/**
 * 仓库盘点物料明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InventoryCountDetailsServiceImpl implements InventoryCountDetailsService {

    @Resource
    private InventoryCountDetailsMapper inventoryCountDetailsMapper;

    @Override
    public Long createInventoryCountDetails(InventoryCountDetailsSaveReqVO createReqVO) {
        // 插入
        InventoryCountDetailsDO inventoryCountDetails = BeanUtils.toBean(createReqVO, InventoryCountDetailsDO.class);
        inventoryCountDetailsMapper.insert(inventoryCountDetails);
        // 返回
        return inventoryCountDetails.getId();
    }

    @Override
    public void updateInventoryCountDetails(InventoryCountDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateInventoryCountDetailsExists(updateReqVO.getId());
        // 更新
        LambdaUpdateWrapper<InventoryCountDetailsDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(InventoryCountDetailsDO::getCountQty, updateReqVO.getCountQty())
                .set(InventoryCountDetailsDO::getCountPiecesQty, updateReqVO.getCountPiecesQty())
                .set(InventoryCountDetailsDO::getOperatorId, getLoginUserId())
                .set(InventoryCountDetailsDO::getScaleCode, null)
                .set(InventoryCountDetailsDO::getCountTime, LocalDateTime.now())
                .set(InventoryCountDetailsDO::getIsCount, true)
                .eq(InventoryCountDetailsDO::getId, updateReqVO.getId());
        inventoryCountDetailsMapper.update(updateWrapper);
    }

    @Override
    public void deleteInventoryCountDetails(Long id) {
        // 校验存在
        validateInventoryCountDetailsExists(id);
        // 删除
        inventoryCountDetailsMapper.deleteById(id);
    }

    private void validateInventoryCountDetailsExists(Long id) {
        if (inventoryCountDetailsMapper.selectById(id) == null) {
            throw exception(INVENTORY_COUNT_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public InventoryCountDetailsRespVO getInventoryCountDetails(Long id) {
        List<InventoryCountDetailsRespVO> result = this.getInventoryCountDetailsList(new InventoryCountDetailsReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<InventoryCountDetailsRespVO> getInventoryCountDetailsList(InventoryCountDetailsReqVO reqVO) {
        List<InventoryCountDetailsRespVO> respVOList = inventoryCountDetailsMapper.getInventoryCountDetailsList(reqVO);
        if (CollUtil.isNotEmpty(respVOList)){
            for (InventoryCountDetailsRespVO respVO : respVOList) {
                respVO.setStateName(PssStateEnum.getByState(respVO.getState()));
            }
        }
        return respVOList;
    }

}