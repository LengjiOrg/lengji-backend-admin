package cn.iocoder.yudao.module.pss.dal.mysql.inventorylinesetting;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorylinesetting.InventoryLineSettingDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 库存红黄线设置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InventoryLineSettingMapper extends BaseMapperX<InventoryLineSettingDO> {

    default PageResult<InventoryLineSettingDO> selectPage(InventoryLineSettingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InventoryLineSettingDO>()
                .eqIfPresent(InventoryLineSettingDO::getMaterialCode, reqVO.getMaterialCode())
                .orderByDesc(InventoryLineSettingDO::getId));
    }

}