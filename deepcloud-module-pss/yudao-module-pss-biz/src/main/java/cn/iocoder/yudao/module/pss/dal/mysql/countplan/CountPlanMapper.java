package cn.iocoder.yudao.module.pss.dal.mysql.countplan;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.countplan.CountPlanDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 盘点计划 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CountPlanMapper extends BaseMapperX<CountPlanDO> {

    IPage<CountPlanRespVO> selectPage(IPage<CountPlanRespVO> page, @Param("query") CountPlanPageReqVO pageReqVO);

    List<CountPlanRespVO> selectWithoutPage(@Param("query") CountPlanPageReqVO pageReqVO);
}