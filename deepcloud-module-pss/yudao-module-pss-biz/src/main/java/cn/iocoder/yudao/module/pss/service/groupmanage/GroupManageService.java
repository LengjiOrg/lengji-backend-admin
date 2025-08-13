package cn.iocoder.yudao.module.pss.service.groupmanage;

import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage.GroupManageDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 分组管理 Service 接口
 *
 * @author 超级管理员
 */
public interface GroupManageService {

    /**
     * 创建分组管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createGroupManage(@Valid GroupManageSaveReqVO createReqVO);

    /**
     * 更新分组管理
     *
     * @param updateReqVO 更新信息
     */
    void updateGroupManage(@Valid GroupManageSaveReqVO updateReqVO);

    /**
     * 删除分组管理
     *
     * @param id 编号
     */
    void deleteGroupManage(Integer id);

    /**
     * 获得分组管理
     *
     * @param id 编号
     * @return 分组管理
     */
    GroupManageDO getGroupManage(Integer id);

    /**
     * 获得分组管理列表
     *
     * @param reqVO 查询
     * @return 分组管理列表
     */
    List<GroupManageDO> getGroupManageList(GroupManageReqVO reqVO);

}