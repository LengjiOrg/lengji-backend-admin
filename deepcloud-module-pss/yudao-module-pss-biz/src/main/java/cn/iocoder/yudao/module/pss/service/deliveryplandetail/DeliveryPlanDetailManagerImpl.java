package cn.iocoder.yudao.module.pss.service.deliveryplandetail;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DelieryPlanDetailSaveListReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail.DeliveryPlanDetailDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplan.DeliveryPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplandetail.DeliveryPlanDetailMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.DeliveryPlanStateEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * @author Administrator
 */
@Service
@Validated
@Slf4j
public class DeliveryPlanDetailManagerImpl implements DeliveryPlanDetailManager {

    @Resource
    private DeliveryPlanDetailMapper deliveryPlanDetailMapper;

    @Resource
    private DeliveryPlanMapper deliveryPlanMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer insertOrUpdateInfo(DelieryPlanDetailSaveListReqVO createReqVO, Collection<DeliveryPlanDetailSaveReqVO> lists) {
        Integer deliveryPlanId;
        if (createReqVO.getDeliveryPlanId() != null) {
            deliveryPlanId = createReqVO.getDeliveryPlanId();
            DeliveryPlanDO deliveryPlanDO = new DeliveryPlanDO();
            deliveryPlanDO.setId(deliveryPlanId);
            deliveryPlanDO.setNotes(createReqVO.getNotes());
            deliveryPlanDO.setCustomTime(LocalDateTimeUtil.parseDate(createReqVO.getCustomTime()));
            deliveryPlanDO.setUpdater(String.valueOf(getLoginUserId()));
            deliveryPlanMapper.updateById(deliveryPlanDO);
            // 删除全部的计划详情数据
            deliveryPlanDetailMapper.delete(new LambdaQueryWrapper<DeliveryPlanDetailDO>().eq(DeliveryPlanDetailDO::getDeliveryPlanId, createReqVO.getDeliveryPlanId()));
        } else {
            DeliveryPlanDO deliveryPlanDO = new DeliveryPlanDO();
            deliveryPlanDO.setNotes(createReqVO.getNotes());
            deliveryPlanDO.setCustomTime(LocalDateTimeUtil.parseDate(createReqVO.getCustomTime()));
            deliveryPlanDO.setReceiptNo(pssNoRedisDao.generateDeliveryPlanNo(PssNoRedisDao.DELIVERY_PLAN_NO_PREFIX));
            deliveryPlanDO.setCreator(String.valueOf(getLoginUserId()));
            deliveryPlanDO.setUpdater(String.valueOf(getLoginUserId()));
            deliveryPlanDO.setState(DeliveryPlanStateEnum.NINE_MATCH.getType());
            deliveryPlanMapper.insert(deliveryPlanDO);
            deliveryPlanId = deliveryPlanDO.getId();
        }
        if (CollUtil.isNotEmpty(lists)) {
            // 插入
            List<DeliveryPlanDetailDO> deliveryPlanDetailList = BeanUtil.copyToList(lists, DeliveryPlanDetailDO.class);
            deliveryPlanDetailList.forEach(item -> {
                item.setDeliveryPlanId(deliveryPlanId);
            });
            deliveryPlanDetailMapper.insertBatch(deliveryPlanDetailList);
            log.info("本次路线方案详情一共插入[{}]条数据", deliveryPlanDetailList.size());
        }
        return deliveryPlanId;
    }
}
