package cn.iocoder.yudao.module.pss.dal.mysql.inventorycountdetails;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycountdetails.InventoryCountDetailsDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仓库盘点物料明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InventoryCountDetailsMapper extends BaseMapperX<InventoryCountDetailsDO> {

    List<InventoryCountDetailsRespVO> getInventoryCountDetailsList(@Param("query") InventoryCountDetailsReqVO reqVO);
}