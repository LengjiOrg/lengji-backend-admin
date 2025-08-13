package cn.iocoder.yudao.module.pss.service.groupmanage;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.dayendmaterialgroup.DayEndMaterialGroupDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage.GroupManageDO;
import cn.iocoder.yudao.module.pss.dal.mysql.dayendmaterialgroup.DayEndMaterialGroupMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.groupmanage.GroupManageMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;

/**
 * 分组管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class GroupManageServiceImpl implements GroupManageService {

    @Resource
    private GroupManageMapper groupManageMapper;

    @Resource
    private DayEndMaterialGroupMapper dayEndMaterialGroupMapper;

    @Override
    public Integer createGroupManage(GroupManageSaveReqVO createReqVO) {
        // 校验分组名称是否重复
        validateGroupNameExists(createReqVO.getGroupName());
        // 插入
        GroupManageDO groupManage = BeanUtils.toBean(createReqVO, GroupManageDO.class);
        groupManageMapper.insert(groupManage);
        // 返回
        return groupManage.getId();
    }

    private void validateGroupNameExists(String groupName) {
        GroupManageDO groupManage = groupManageMapper.selectOne(GroupManageDO::getGroupName, groupName);
        if (groupManage != null) {
            throw exception(GROUP_NAME_EXISTS);
        }
    }

    @Override
    public void updateGroupManage(GroupManageSaveReqVO updateReqVO) {
        // 校验存在
        GroupManageDO groupManageDO = validateGroupManageExists(updateReqVO.getId());
        // 校验分组名称是否重复
        if (!groupManageDO.getGroupName().equals(updateReqVO.getGroupName())){
            validateGroupNameExists(updateReqVO.getGroupName());
        }
        // 更新
        GroupManageDO updateObj = BeanUtils.toBean(updateReqVO, GroupManageDO.class);
        groupManageMapper.updateById(updateObj);
    }

    @Override
    public void deleteGroupManage(Integer id) {
        // 校验存在
        validateGroupManageExists(id);
        // 校验分组是否与仓库绑定
        validateDayEndMaterialGroup(id);
        // 删除
        groupManageMapper.deleteById(id);
    }

    private void validateDayEndMaterialGroup(Integer id) {
        List<DayEndMaterialGroupDO> groupDOList = dayEndMaterialGroupMapper.selectList(DayEndMaterialGroupDO::getGroupId, id);
        if (CollUtil.isNotEmpty(groupDOList)) {
            throw exception(GROUP_WAREHOUSE_EXISTS);
        }
    }

    private GroupManageDO validateGroupManageExists(Integer id) {
        GroupManageDO groupManageDO = groupManageMapper.selectById(id);
        if (groupManageDO == null) {
            throw exception(GROUP_MANAGE_NOT_EXISTS);
        }
        return groupManageDO;
    }

    @Override
    public GroupManageDO getGroupManage(Integer id) {
        return groupManageMapper.selectById(id);
    }

    @Override
    public List<GroupManageDO> getGroupManageList(GroupManageReqVO reqVO) {
        LambdaQueryWrapperX<GroupManageDO> queryWrapper = new LambdaQueryWrapperX<>();
        queryWrapper.likeIfPresent(GroupManageDO::getGroupName, reqVO.getGroupName());
        return groupManageMapper.selectList(queryWrapper);
    }

}