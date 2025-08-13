package cn.iocoder.yudao.module.pss.service.logisticsvehicle;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo.LogisticsVehiclePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo.LogisticsVehicleSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.logisticsvehicle.LogisticsVehicleDO;
import cn.iocoder.yudao.module.pss.dal.mysql.logisticsvehicle.LogisticsVehicleMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.LOGISTICS_VEHICLE_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 物流车信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class LogisticsVehicleServiceImpl implements LogisticsVehicleService {

    @Resource
    private LogisticsVehicleMapper logisticsVehicleMapper;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createLogisticsVehicle(LogisticsVehicleSaveReqVO createReqVO) {
        // 插入
        LogisticsVehicleDO logisticsVehicle = BeanUtils.toBean(createReqVO, LogisticsVehicleDO.class);
        logisticsVehicleMapper.insert(logisticsVehicle);
        // 返回
        return logisticsVehicle.getId();
    }

    @Override
    public void updateLogisticsVehicle(LogisticsVehicleSaveReqVO updateReqVO) {
        // 校验存在
        validateLogisticsVehicleExists(updateReqVO.getId());
        // 更新
        LogisticsVehicleDO updateObj = BeanUtils.toBean(updateReqVO, LogisticsVehicleDO.class);
        logisticsVehicleMapper.updateById(updateObj);
    }

    @Override
    public void deleteLogisticsVehicle(Integer id) {
        // 校验存在
        validateLogisticsVehicleExists(id);
        // 删除
        logisticsVehicleMapper.deleteById(id);
    }

    private void validateLogisticsVehicleExists(Integer id) {
        if (logisticsVehicleMapper.selectById(id) == null) {
            throw exception(LOGISTICS_VEHICLE_NOT_EXISTS);
        }
    }

    @Override
    public LogisticsVehicleDO getLogisticsVehicle(Integer id) {
        return logisticsVehicleMapper.selectById(id);
    }

    @Override
    public PageResult<LogisticsVehicleDO> getLogisticsVehiclePage(LogisticsVehiclePageReqVO pageReqVO) {
        PageResult<LogisticsVehicleDO> result = logisticsVehicleMapper.selectPage(pageReqVO);
        if (CollUtil.isEmpty(result.getList())) {
            return result;
        }
        Map<Long, String> userInfoMap = fetchUserInfoMap(result.getList(), LogisticsVehicleDO::getCreator, LogisticsVehicleDO::getUpdater, adminUserApi);
        result.getList().forEach(item -> {
            item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
            item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
        });
        return new PageResult<>(result.getList(), result.getTotal());
    }

}