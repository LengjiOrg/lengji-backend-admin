package cn.iocoder.yudao.module.pss.service.deliveryplan;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplan.DeliveryPlanMapper;
import cn.iocoder.yudao.module.pss.enums.DeliveryPlanStateEnum;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DELIVERY_PLAN_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 配送方案 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class DeliveryPlanServiceImpl implements DeliveryPlanService {

    @Resource
    private DeliveryPlanMapper deliveryPlanMapper;
    @Resource
    private DeliveryPlanManager deliveryPlanManager;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public void deleteDeliveryPlan(Integer id) {
        // 校验存在
        validateDeliveryPlanExists(id);
        // 删除
        deliveryPlanManager.deleteDeliveryPlan(id);
    }

    private void validateDeliveryPlanExists(Integer id) {
        if (deliveryPlanMapper.selectById(id) == null) {
            throw exception(DELIVERY_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public PageResult<DeliveryPlanRespVO> getDeliveryPlanPage(DeliveryPlanPageReqVO pageReqVO) {
        IPage<DeliveryPlanDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<DeliveryPlanDO> result = deliveryPlanMapper.selectPageByVo(page, pageReqVO);
        if (CollUtil.isEmpty(result.getRecords())) {
            return new PageResult<>();
        }
        List<DeliveryPlanRespVO> respList = new ArrayList<>();
        Map<Long, String> userInfoMap = fetchUserInfoMap(result.getRecords(), DeliveryPlanDO::getCreator, DeliveryPlanDO::getUpdater, adminUserApi);
        result.getRecords().forEach(item -> {
            DeliveryPlanRespVO deliveryPlanRespVO = BeanUtil.copyProperties(item, DeliveryPlanRespVO.class);
            deliveryPlanRespVO.setStateNo(item.getState());
            deliveryPlanRespVO.setState(DeliveryPlanStateEnum.getByState(item.getState()));
            deliveryPlanRespVO.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
            deliveryPlanRespVO.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            deliveryPlanRespVO.setDocumentMaker(deliveryPlanRespVO.getCreator());
            respList.add(deliveryPlanRespVO);
        });
        return new PageResult<>(respList, result.getTotal());


    }

    @Override
    public boolean effectPlan(Integer id) {
        // 校验存在
        validateDeliveryPlanExists(id);
        // 查询之前已生效线路
        List<DeliveryPlanDO> deliveryPlanList = deliveryPlanMapper.selectList(new LambdaQueryWrapper<DeliveryPlanDO>().eq(DeliveryPlanDO::getState, DeliveryPlanStateEnum.MORNING_MATCH.getType()));
        // 修改为未生效
        deliveryPlanManager.updatePlanEffect(id, deliveryPlanList);
        return true;
    }


}