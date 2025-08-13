package cn.iocoder.yudao.module.pss.dal.mysql.scalegroupinformation;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.scalegroupinformation.ScaleGroupInformationDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 秤分组管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ScaleGroupInformationMapper extends BaseMapperX<ScaleGroupInformationDO> {

    IPage<ScaleGroupInformationRespVO> selectPage(IPage<ScaleGroupInformationRespVO> page, @Param("query") ScaleGroupInformationPageReqVO pageReqVO);

    List<ScaleGroupInformationRespVO> selectWithoutPage(@Param("query") ScaleGroupInformationPageReqVO reqVO);

}