package cn.iocoder.yudao.module.pss.dal.mysql.deliveryplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 配送方案 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DeliveryPlanMapper extends BaseMapperX<DeliveryPlanDO> {

    default PageResult<DeliveryPlanDO> selectPage(DeliveryPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeliveryPlanDO>()
                .geIfPresent(DeliveryPlanDO::getCustomTime, reqVO.getCustomStartTime())
                .leIfPresent(DeliveryPlanDO::getCustomTime, reqVO.getCustomEndTime())
                .eqIfPresent(DeliveryPlanDO::getReceiptNo, reqVO.getReceiptNo())
                .likeIfPresent(DeliveryPlanDO::getNotes, reqVO.getNotes())
                .eqIfPresent(DeliveryPlanDO::getState, reqVO.getState())
                .orderByAsc(DeliveryPlanDO::getState)
                .orderByDesc(DeliveryPlanDO::getCustomTime, DeliveryPlanDO::getCreateTime));
    }

    IPage<DeliveryPlanDO> selectPageByVo(IPage<?> page, @Param("query") DeliveryPlanPageReqVO pageReqVO);


}