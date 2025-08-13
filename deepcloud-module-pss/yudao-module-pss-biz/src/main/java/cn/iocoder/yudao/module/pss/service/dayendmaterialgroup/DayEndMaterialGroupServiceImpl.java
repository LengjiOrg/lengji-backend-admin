package cn.iocoder.yudao.module.pss.service.dayendmaterialgroup;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.dayendmaterialgroup.DayEndMaterialGroupDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage.GroupManageDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehouse.WarehouseDO;
import cn.iocoder.yudao.module.pss.dal.mysql.dayendmaterialgroup.DayEndMaterialGroupMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DAY_END_MATERIAL_GROUP_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DAY_END_WAREHOUSE_MATERIAL_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;


/**
 * 日盘点物料分组 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DayEndMaterialGroupServiceImpl implements DayEndMaterialGroupService {

    @Resource
    private DayEndMaterialGroupMapper dayEndMaterialGroupMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createDayEndMaterialGroup(DayEndMaterialGroupSaveReqVO createReqVO) {
        List<DayEndMaterialGroupVO> groupVOList = createReqVO.getGroupVOList();
        if (CollUtil.isNotEmpty(groupVOList)){
            List<DayEndMaterialGroupDO> list = new ArrayList<>();
            List<DayEndMaterialGroupDO> groupDOList = dayEndMaterialGroupMapper.selectList();
            for (DayEndMaterialGroupVO groupVO : groupVOList) {
                // 校验仓库编码+物料编码唯一
                groupDOList.stream().filter(item -> item.getWarehouseNo().equals(groupVO.getWarehouseNo()) &&
                        item.getMaterialCode().equals(groupVO.getMaterialCode()))
                        .findFirst().ifPresent(item -> {
                            throw exception(DAY_END_WAREHOUSE_MATERIAL_EXISTS, groupVO.getWarehouseNo(), groupVO.getMaterialCode());
                        });
                DayEndMaterialGroupDO dayEndMaterialGroupDO = new DayEndMaterialGroupDO();
                BeanUtils.copyProperties(groupVO, dayEndMaterialGroupDO);
                list.add(dayEndMaterialGroupDO);
            }
            dayEndMaterialGroupMapper.insertBatch(list);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDayEndMaterialGroup(DayEndMaterialGroupSaveReqVO updateReqVO) {
        // 校验存在
        DayEndMaterialGroupDO dayEndMaterialGroupDO = validateDayEndMaterialGroupExists(updateReqVO.getId());
        // 校验仓库编码+物料编码唯一
        if (!dayEndMaterialGroupDO.getWarehouseNo().equals(updateReqVO.getWarehouseNo()) ||
                !dayEndMaterialGroupDO.getMaterialCode().equals(updateReqVO.getMaterialCode())) {
            // 如果仓库编码或物料编码有变更，则需要校验唯一性
            List<DayEndMaterialGroupDO> groupDOList = dayEndMaterialGroupMapper.selectList();
            groupDOList.stream().filter(item -> item.getWarehouseNo().equals(updateReqVO.getWarehouseNo()) &&
                            item.getMaterialCode().equals(updateReqVO.getMaterialCode()))
                    .findFirst().ifPresent(item -> {
                        throw exception(DAY_END_WAREHOUSE_MATERIAL_EXISTS, updateReqVO.getWarehouseNo(), updateReqVO.getMaterialCode());
                    });
        }
        // 更新
        DayEndMaterialGroupDO updateDO = BeanUtils.toBean(updateReqVO, DayEndMaterialGroupDO.class);
        dayEndMaterialGroupMapper.updateById(updateDO);
    }

    @Override
    public void deleteDayEndMaterialGroup(Integer id) {
        // 校验存在
        validateDayEndMaterialGroupExists(id);
        // 删除
        dayEndMaterialGroupMapper.deleteById(id);
    }

    private DayEndMaterialGroupDO validateDayEndMaterialGroupExists(Integer id) {
        DayEndMaterialGroupDO dayEndMaterialGroupDO = dayEndMaterialGroupMapper.selectById(id);
        if (dayEndMaterialGroupDO == null) {
            throw exception(DAY_END_MATERIAL_GROUP_NOT_EXISTS);
        }
        return dayEndMaterialGroupDO;
    }

    @Override
    public DayEndMaterialGroupRespVO getDayEndMaterialGroup(Integer id) {
        PageResult<DayEndMaterialGroupRespVO> result = this.getDayEndMaterialGroupPage(new DayEndMaterialGroupPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        return result.getList().get(0);
    }

    @Override
    public PageResult<DayEndMaterialGroupRespVO> getDayEndMaterialGroupPage(DayEndMaterialGroupPageReqVO pageReqVO) {
        MPJLambdaWrapper<DayEndMaterialGroupDO> queryWrapper = new MPJLambdaWrapperX<DayEndMaterialGroupDO>()
                .leftJoin(GroupManageDO.class, GroupManageDO::getId, DayEndMaterialGroupDO::getGroupId)
                .leftJoin(WarehouseDO.class, WarehouseDO::getWarehouseNo, DayEndMaterialGroupDO::getWarehouseNo)
                .leftJoin(MaterialDO.class, MaterialDO::getCode, DayEndMaterialGroupDO::getMaterialCode)
                .eqIfPresent(DayEndMaterialGroupDO::getId, pageReqVO.getId())
                .eqIfPresent(DayEndMaterialGroupDO::getGroupId, pageReqVO.getGroupId())
                .likeIfPresent(DayEndMaterialGroupDO::getWarehouseNo, pageReqVO.getWarehouseNo())
                .likeIfPresent(WarehouseDO::getName, pageReqVO.getWarehouseName())
                .likeIfPresent(DayEndMaterialGroupDO::getMaterialCode, pageReqVO.getMaterialCode())
                .likeIfPresent(MaterialDO::getName, pageReqVO.getMaterialName())
                .selectAll(DayEndMaterialGroupDO.class)
                .selectAs(WarehouseDO::getName, DayEndMaterialGroupRespVO::getWarehouseName)
                .selectAs(MaterialDO::getName, DayEndMaterialGroupRespVO::getMaterialName)
                .orderByAsc(DayEndMaterialGroupDO::getWarehouseNo, DayEndMaterialGroupDO::getMaterialCode);
        PageResult<DayEndMaterialGroupRespVO> result = dayEndMaterialGroupMapper.selectJoinPage(pageReqVO, DayEndMaterialGroupRespVO.class, queryWrapper);
        if (CollUtil.isNotEmpty(result.getList())){
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getList(), DayEndMaterialGroupRespVO::getCreator, DayEndMaterialGroupRespVO::getUpdater, adminUserApi);
            for (DayEndMaterialGroupRespVO dayEndMaterialGroupRespVO : result.getList()) {
                dayEndMaterialGroupRespVO.setCreator(userInfoMap.get(Long.valueOf(dayEndMaterialGroupRespVO.getCreator())));
                dayEndMaterialGroupRespVO.setUpdater(userInfoMap.get(Long.valueOf(dayEndMaterialGroupRespVO.getUpdater())));
            }
        }
        return result;
    }

}