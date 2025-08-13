package cn.iocoder.yudao.module.pss.dal.mysql.scaleinformation;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.scaleinformation.ScaleInformationDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 秤基本信息 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ScaleInformationMapper extends BaseMapperX<ScaleInformationDO> {

    IPage<ScaleInformationRespVO> selectPage(IPage<ScaleInformationRespVO> page, @Param("query") ScaleInformationPageReqVO pageReqVO);

    List<ScaleInformationRespVO> selectWithoutPage(@Param("query") ScaleInformationPageReqVO pageReqVO);
}