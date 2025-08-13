package cn.iocoder.yudao.module.pss.dal.mysql.productionpot;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionpot.ProductionPotDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 生产计划凑锅 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ProductionPotMapper extends BaseMapperX<ProductionPotDO> {

    default PageResult<ProductionPotDO> selectPage(ProductionPotPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionPotDO>()
                .eqIfPresent(ProductionPotDO::getId, reqVO.getId())
                .geIfPresent(ProductionPotDO::getProductionDate, reqVO.getProductionDateStart())
                .leIfPresent(ProductionPotDO::getProductionDate, reqVO.getProductionDateEnd())
                .geIfPresent(ProductionPotDO::getCurDate, reqVO.getCurDateStart())
                .leIfPresent(ProductionPotDO::getCurDate, reqVO.getCurDateEnd())
                .eqIfPresent(ProductionPotDO::getState, reqVO.getState())
                .orderByDesc(ProductionPotDO::getId));
    }

}