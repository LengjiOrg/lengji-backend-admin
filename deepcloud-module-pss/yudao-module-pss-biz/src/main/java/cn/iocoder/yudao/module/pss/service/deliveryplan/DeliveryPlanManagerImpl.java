package cn.iocoder.yudao.module.pss.service.deliveryplan;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail.DeliveryPlanDetailDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeline.DistributeLineDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplan.DeliveryPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplandetail.DeliveryPlanDetailMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeline.DistributeLineMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.DeliveryPlanStateEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.module.pss.constants.PssConstants.SOURCE_FLAG_DELIVERY_PLAN;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.SOURCE_FLAG_DISTRIBUTE_LINE;

/**
 * @author cheng
 */
@Service
@Validated
@Slf4j
public class DeliveryPlanManagerImpl implements DeliveryPlanManager {

    @Resource
    private DeliveryPlanMapper deliveryPlanMapper;
    @Resource
    private DeliveryPlanDetailMapper deliveryPlanDetailMapper;
    @Resource
    private PssNoRedisDao noRedisDAO;
    @Resource
    private DistributeLineMapper distributeLineMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePlanEffect(Integer id, List<DeliveryPlanDO> deliveryPlanList) {
        if (CollUtil.isNotEmpty(deliveryPlanList)) {
            deliveryPlanList.forEach(item -> item.setState(DeliveryPlanStateEnum.NINE_MATCH.getType()));
            deliveryPlanMapper.updateBatch(deliveryPlanList);
            if (deliveryPlanList.size() > 1) {
                log.error("当前存在多个已生效线路请排查问题");
            }
        }
        // 更新
        DeliveryPlanDO updateObj = new DeliveryPlanDO();
        updateObj.setId(id);
        updateObj.setState(DeliveryPlanStateEnum.MORNING_MATCH.getType());
        deliveryPlanMapper.updateById(updateObj);

        // 插入到配送线路
        List<DeliveryPlanDetailDO> detailDOList = deliveryPlanDetailMapper.selectList(DeliveryPlanDetailDO::getDeliveryPlanId, id);
        if (CollUtil.isNotEmpty(detailDOList)){
            List<DistributeLineDO> lineDOList = distributeLineMapper.selectList();
            // 过滤出配送线路中 sourceFlag=1 是方案的数据 和 配送线路中 sourceFlag=2 且配送类别和门店编码与配送线路方案一致的数据
            List<Integer> lineIdList = lineDOList.stream()
                    .filter(line -> SOURCE_FLAG_DELIVERY_PLAN.equals(line.getSourceFlag()) ||
                            (SOURCE_FLAG_DISTRIBUTE_LINE.equals(line.getSourceFlag())
                            && detailDOList.stream().anyMatch(detail -> detail.getType().equals(line.getType())
                            && detail.getStoreCode().equals(line.getStoreCode()))))
                    .map(DistributeLineDO::getId).toList();

            // 删除过滤出的数据
            if (CollUtil.isNotEmpty(lineIdList)) {
                distributeLineMapper.deleteByIds(lineIdList);
            }

            // 将 detailDOList 全量保存到配送线路
            List<DistributeLineDO> detailsDOList = BeanUtils.toBean(detailDOList, DistributeLineDO.class, item -> {
                item.setSourceFlag(SOURCE_FLAG_DELIVERY_PLAN);
                item.setId(null);
                item.setCreator(null);
                item.setCreateTime(null);
                item.setUpdater(null);
                item.setUpdateTime(null);
            });
            distributeLineMapper.insertBatch(detailsDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDeliveryPlan(Integer id) {
        // 删除
        deliveryPlanMapper.deleteById(id);
        // 删除详情
        deliveryPlanDetailMapper.delete(new LambdaQueryWrapper<DeliveryPlanDetailDO>().eq(DeliveryPlanDetailDO::getDeliveryPlanId, id));
    }

}
