package cn.iocoder.yudao.module.pss.dal.mysql.inventory;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventory.InventoryDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 物料库存 Mapper
 *
 * @author Administrator
 */
@Mapper
public interface InventoryMapper extends BaseMapperX<InventoryDO> {

    List<InventoryRespVO> getInventoryList(@Param("query") InventoryReqVO reqVO);
}