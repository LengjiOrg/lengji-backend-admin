package cn.iocoder.yudao.module.pss.service.inboundoutboundrecord;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordMapper;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import cn.iocoder.yudao.module.pss.enums.QueryTypeEnum;
import cn.iocoder.yudao.module.pss.service.inventory.InventoryService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INBOUND_OUTBOUND_RECORD_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 出入库明细记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class InboundOutboundRecordServiceImpl implements InboundOutboundRecordService {

    @Resource
    private InboundOutboundRecordMapper inboundOutboundRecordMapper;

    @Resource
    private InventoryService inventoryService;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Long createInboundOutboundRecord(InboundOutboundRecordSaveReqVO createReqVO) {
        // 插入
        InboundOutboundRecordDO inboundOutboundRecord = BeanUtils.toBean(createReqVO, InboundOutboundRecordDO.class);
        inboundOutboundRecordMapper.insert(inboundOutboundRecord);
        // 返回
        return inboundOutboundRecord.getId();
    }

    @Override
    public void updateInboundOutboundRecord(InboundOutboundRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateInboundOutboundRecordExists(updateReqVO.getId());
        // 更新
        InboundOutboundRecordDO updateObj = BeanUtils.toBean(updateReqVO, InboundOutboundRecordDO.class);
        inboundOutboundRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteInboundOutboundRecord(Long id) {
        // 校验存在
        validateInboundOutboundRecordExists(id);
        // 删除
        inboundOutboundRecordMapper.deleteById(id);
    }

    private void validateInboundOutboundRecordExists(Long id) {
        if (inboundOutboundRecordMapper.selectById(id) == null) {
            throw exception(INBOUND_OUTBOUND_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public InboundOutboundRecordDO getInboundOutboundRecord(Long id) {
        return inboundOutboundRecordMapper.selectById(id);
    }

    @Override
    public PageResult<InboundOutboundRecordRespVO> getInboundOutboundRecordPage(InboundOutboundRecordPageReqVO pageReqVO) {
        IPage<InboundOutboundRecordRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        // 联表查询
        IPage<InboundOutboundRecordRespVO> result = inboundOutboundRecordMapper.selectPage(page, pageReqVO);
        if (CollectionUtils.isEmpty(result.getRecords())) {
            log.info("无法获取到出入库记录");
            return new PageResult<>();
        }
        // 获取用户信息
        Map<Long, String> userInfoMap = fetchUserInfoMap(result.getRecords(), InboundOutboundRecordRespVO::getCreator, InboundOutboundRecordRespVO::getUpdater, adminUserApi);
        result.getRecords().forEach(item -> {
            item.setQuantity(item.getQuantity().abs());
            // 出库数量特殊处理 -- 出库数量取相反数（正数变负数，负数变正数）
            item.setPiecesQty(QueryTypeEnum.OUT_BOUND.getState().equals(pageReqVO.getQueryType()) ? item.getPiecesQty().negate() : item.getPiecesQty());

            item.setBusinessType(InboundBusinessTypeEnum.getByState(item.getBusinessType()));
            if (StrUtil.isNotEmpty(item.getUserNo()) && item.getUserNo().contains(",")) {
                List<String> userNos = StrUtil.split(item.getUserNo(), ",").stream().distinct().toList();
                if (userNos.size() == 1) {
                    item.setUserNo(userNos.get(0));
                }
            }
            if (StrUtil.isNotEmpty(item.getScaleCode()) && item.getScaleCode().contains(",")) {
                List<String> scales = StrUtil.split(item.getScaleCode(), ",").stream().distinct().toList();
                if (scales.size() == 1) {
                    item.setScaleCode(scales.get(0));
                }
            }
            item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
            item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
        });
        return new PageResult<>(result.getRecords(), result.getTotal());
    }


    @Override
    public void doInboundOutbound(InboundOutboundRecordDO recordDO) {
        inboundOutboundRecordMapper.insert(recordDO);
        inventoryService.updateInventory(recordDO.getMaterialCode(), recordDO.getBatchNum(),
                recordDO.getWarehouseNo(), recordDO.getQuantity(), recordDO.getPiecesQty());
    }
}