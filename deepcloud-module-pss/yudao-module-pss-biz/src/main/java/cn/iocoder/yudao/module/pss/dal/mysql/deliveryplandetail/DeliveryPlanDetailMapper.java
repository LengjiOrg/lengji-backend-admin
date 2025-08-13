package cn.iocoder.yudao.module.pss.dal.mysql.deliveryplandetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail.DeliveryPlanDetailDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 配送方案详情 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DeliveryPlanDetailMapper extends BaseMapperX<DeliveryPlanDetailDO> {

    default PageResult<DeliveryPlanDetailDO> selectPage(DeliveryPlanDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeliveryPlanDetailDO>()
                .eqIfPresent(DeliveryPlanDetailDO::getDeliveryPlanId, reqVO.getDeliveryPlanId())
                .eqIfPresent(DeliveryPlanDetailDO::getType, reqVO.getType())
                .likeIfPresent(DeliveryPlanDetailDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(DeliveryPlanDetailDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(DeliveryPlanDetailDO::getDepartSort, reqVO.getDepartSort())
                .likeIfPresent(DeliveryPlanDetailDO::getLogisticsVehicleInfo, reqVO.getLogisticsVehicleInfo())
                .eqIfPresent(DeliveryPlanDetailDO::getBranchLine, reqVO.getBranchLine())
                .eqIfPresent(DeliveryPlanDetailDO::getDeliveryNo, reqVO.getDeliveryNo())
                .orderByAsc(DeliveryPlanDetailDO::getDepartSort, DeliveryPlanDetailDO::getDeliveryNo, DeliveryPlanDetailDO::getStoreCode));
    }

}