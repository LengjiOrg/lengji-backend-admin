package cn.iocoder.yudao.module.pss.dal.mysql.groupmanage;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage.GroupManageDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 分组管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface GroupManageMapper extends BaseMapperX<GroupManageDO> {

    default PageResult<GroupManageDO> selectPage(GroupManageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GroupManageDO>()
                .likeIfPresent(GroupManageDO::getGroupName, reqVO.getGroupName())
                .orderByDesc(GroupManageDO::getId));
    }

}