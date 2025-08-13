package cn.iocoder.yudao.module.pss.service.warehouse;

import java.util.*;

import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehousePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehouseSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.ScaleWarehouseRespVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehouse.WarehouseDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 基础仓库信息 Service 接口
 *
 * @author 芋道源码
 */
public interface WarehouseService {

    /**
     * 创建基础仓库信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createWarehouse(@Valid WarehouseSaveReqVO createReqVO);

    /**
     * 更新基础仓库信息
     *
     * @param updateReqVO 更新信息
     */
    void updateWarehouse(@Valid WarehouseSaveReqVO updateReqVO);

    /**
     * 删除基础仓库信息
     *
     * @param id 编号
     */
    void deleteWarehouse(Integer id);

    /**
     * 获得基础仓库信息
     *
     * @param id 编号
     * @return 基础仓库信息
     */
    WarehouseDO getWarehouse(Integer id);

    /**
     * 获得基础仓库信息分页
     *
     * @param pageReqVO 分页查询
     * @return 基础仓库信息分页
     */
    PageResult<WarehouseDO> getWarehousePage(WarehousePageReqVO pageReqVO);

    /**
     * 根据秤编号获取对应仓库列表
     *
     * @param scaleCode 秤编号
     * @return 返回数据对象
     */
    List<ScaleWarehouseRespVO> getByScaleCode(String scaleCode);

}