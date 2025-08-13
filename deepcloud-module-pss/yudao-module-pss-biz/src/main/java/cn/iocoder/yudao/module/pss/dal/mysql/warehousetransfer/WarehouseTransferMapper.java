package cn.iocoder.yudao.module.pss.dal.mysql.warehousetransfer;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.WarehouseTransferPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.WarehouseTransferRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.WarehouseTransferScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehousetransfer.WarehouseTransferDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 调拨计划单 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface WarehouseTransferMapper extends BaseMapperX<WarehouseTransferDO> {
    /**
     * 分页查询采购订单明细（返回 VO）
     */
    IPage<WarehouseTransferRespVO> selectPage(IPage<?> page, @Param("query") WarehouseTransferPageReqVO pageReqVO);

    List<WarehouseTransferRespVO> selectWithoutPage(@Param("query") WarehouseTransferPageReqVO pageReqVO);

    List<WarehouseTransferScaleVO> queryByWarehouse(@Param("warehouseNo") String warehouseNo);
}