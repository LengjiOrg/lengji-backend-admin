package cn.iocoder.yudao.module.pss.dal.mysql.materialconvertconfig;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialconvertconfig.MaterialConvertConfigDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 半成品转换参数 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface MaterialConvertConfigMapper extends BaseMapperX<MaterialConvertConfigDO> {

    IPage<MaterialConvertConfigRespVO> selectPage(IPage<MaterialConvertConfigRespVO> page, @Param("query") MaterialConvertConfigPageReqVO pageReqVO);

    List<MaterialConvertConfigRespVO> selectWithoutPage(@Param("query") MaterialConvertConfigPageReqVO pageReqVO);

}