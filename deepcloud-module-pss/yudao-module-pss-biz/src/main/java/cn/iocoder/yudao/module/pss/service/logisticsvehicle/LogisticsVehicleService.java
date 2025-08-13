package cn.iocoder.yudao.module.pss.service.logisticsvehicle;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.logisticsvehicle.LogisticsVehicleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 物流车信息 Service 接口
 *
 * @author 超级管理员
 */
public interface LogisticsVehicleService {

    /**
     * 创建物流车信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createLogisticsVehicle(@Valid LogisticsVehicleSaveReqVO createReqVO);

    /**
     * 更新物流车信息
     *
     * @param updateReqVO 更新信息
     */
    void updateLogisticsVehicle(@Valid LogisticsVehicleSaveReqVO updateReqVO);

    /**
     * 删除物流车信息
     *
     * @param id 编号
     */
    void deleteLogisticsVehicle(Integer id);

    /**
     * 获得物流车信息
     *
     * @param id 编号
     * @return 物流车信息
     */
    LogisticsVehicleDO getLogisticsVehicle(Integer id);

    /**
     * 获得物流车信息分页
     *
     * @param pageReqVO 分页查询
     * @return 物流车信息分页
     */
    PageResult<LogisticsVehicleDO> getLogisticsVehiclePage(LogisticsVehiclePageReqVO pageReqVO);

}