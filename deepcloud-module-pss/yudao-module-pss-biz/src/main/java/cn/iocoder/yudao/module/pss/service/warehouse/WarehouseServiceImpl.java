package cn.iocoder.yudao.module.pss.service.warehouse;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehousePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehouseSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.ScaleWarehouseRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.scaleinformation.ScaleInformationDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehouse.WarehouseDO;
import cn.iocoder.yudao.module.pss.dal.mysql.scaleinformation.ScaleInformationMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.warehouse.WarehouseMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 基础仓库信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class WarehouseServiceImpl implements WarehouseService {

    @Resource
    private WarehouseMapper warehouseMapper;

    @Resource
    private ScaleInformationMapper scaleInformationMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createWarehouse(WarehouseSaveReqVO createReqVO) {
        // 仓库编码和仓库名称唯一性校验
        List<WarehouseDO> list = warehouseMapper.selectList();
        validCodeUnique(createReqVO.getWarehouseNo(), list);
        validNameUnique(createReqVO.getName(), list);
        // 插入
        WarehouseDO warehouse = BeanUtils.toBean(createReqVO, WarehouseDO.class);
        warehouseMapper.insert(warehouse);
        // 返回
        return warehouse.getId();
    }

    private void validCodeUnique(String warehouseNo, List<WarehouseDO> list) {
        long codeCount = list.stream().filter(item -> StringUtils.equals(item.getWarehouseNo(), warehouseNo)).count();
        if (codeCount > 0) {
            throw exception(WAREHOUSE_CODE_EXISTS);
        }
    }

    private void validNameUnique(String name, List<WarehouseDO> list) {
        long nameCount = list.stream().filter(item -> StringUtils.equals(item.getName(), name)).count();
        if (nameCount > 0) {
            throw exception(WAREHOUSE_NAME_EXISTS);
        }
    }

    @Override
    public void updateWarehouse(WarehouseSaveReqVO updateReqVO) {
        // 校验存在
        WarehouseDO warehouseDO = validateWarehouseExists(updateReqVO.getId());
        // 仓库编码和仓库名称唯一性校验
        List<WarehouseDO> list = warehouseMapper.selectList();
        if (!warehouseDO.getWarehouseNo().equals(updateReqVO.getWarehouseNo())){
            validCodeUnique(updateReqVO.getWarehouseNo(), list);
        }
        if (!warehouseDO.getName().equals(updateReqVO.getName())){
            validNameUnique(updateReqVO.getName(), list);
        }
        // 更新
        WarehouseDO updateObj = BeanUtils.toBean(updateReqVO, WarehouseDO.class);
        warehouseMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarehouse(Integer id) {
        // 校验存在
        validateWarehouseExists(id);
        // 删除
        warehouseMapper.deleteById(id);
    }

    private WarehouseDO validateWarehouseExists(Integer id) {
        WarehouseDO warehouseDO = warehouseMapper.selectById(id);
        if (warehouseDO == null) {
            throw exception(WAREHOUSE_NOT_EXISTS);
        }
        return warehouseDO;
    }

    @Override
    public WarehouseDO getWarehouse(Integer id) {
        return warehouseMapper.selectById(id);
    }

    @Override
    public PageResult<WarehouseDO> getWarehousePage(WarehousePageReqVO pageReqVO) {
        PageResult<WarehouseDO> result = warehouseMapper.selectPage(pageReqVO);
        if (CollUtil.isNotEmpty(result.getList())){
            List<WarehouseDO> list = result.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, WarehouseDO::getCreator, WarehouseDO::getUpdater, adminUserApi);
            for (WarehouseDO warehouseDO : list) {
                warehouseDO.setCreator(userInfoMap.get(Long.valueOf(warehouseDO.getCreator())));
                warehouseDO.setUpdater(userInfoMap.get(Long.valueOf(warehouseDO.getUpdater())));
            }
        }
        return result;
    }

    @Override
    public List<ScaleWarehouseRespVO> getByScaleCode(String scaleCode) {
        // 1. 查询秤基本信息
        ScaleInformationDO scaleInformationDO = scaleInformationMapper.selectOne(ScaleInformationDO::getScaleCode, scaleCode);
        if (scaleInformationDO == null) {
            return Collections.emptyList();
        }

        // 2. 解析关联的仓库编号
        String warehouses = scaleInformationDO.getWarehouses();
        if (StringUtils.isEmpty(warehouses)) {
            return Collections.emptyList();
        }

        // 3. 查询仓库信息
        String[] warehouseNoList = warehouses.split(",");
        List<WarehouseDO> warehouseDOList = warehouseMapper.selectList(new LambdaQueryWrapperX<WarehouseDO>().in(WarehouseDO::getWarehouseNo, warehouseNoList));

        // 4. 转换 VO 并返回结果
        List<ScaleWarehouseRespVO> warehouseRespVOList = new ArrayList<>();
        warehouseDOList.forEach(warehouseDO -> {
            ScaleWarehouseRespVO scaleWarehouseRespVO = BeanUtils.toBean(warehouseDO, ScaleWarehouseRespVO.class);
            scaleWarehouseRespVO.setWarehouseName(warehouseDO.getName());
            warehouseRespVOList.add(scaleWarehouseRespVO);
        });

        return warehouseRespVOList;
    }

}