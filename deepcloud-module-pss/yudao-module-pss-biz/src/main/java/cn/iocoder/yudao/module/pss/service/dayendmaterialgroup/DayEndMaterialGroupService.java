package cn.iocoder.yudao.module.pss.service.dayendmaterialgroup;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupSaveReqVO;

/**
 * 日盘点物料分组 Service 接口
 *
 * @author 超级管理员
 */
public interface DayEndMaterialGroupService {

    /**
     * 创建日盘点物料分组
     *
     * @param createReqVO 创建信息
     */
    void createDayEndMaterialGroup(DayEndMaterialGroupSaveReqVO createReqVO);

    /**
     * 更新日盘点物料分组
     *
     * @param updateReqVO 更新信息
     */
    void updateDayEndMaterialGroup(DayEndMaterialGroupSaveReqVO updateReqVO);

    /**
     * 删除日盘点物料分组
     *
     * @param id 编号
     */
    void deleteDayEndMaterialGroup(Integer id);

    /**
     * 获得日盘点物料分组
     *
     * @param id 编号
     * @return 日盘点物料分组
     */
    DayEndMaterialGroupRespVO getDayEndMaterialGroup(Integer id);

    /**
     * 获得日盘点物料分组分页
     *
     * @param pageReqVO 分页查询
     * @return 日盘点物料分组分页
     */
    PageResult<DayEndMaterialGroupRespVO> getDayEndMaterialGroupPage(DayEndMaterialGroupPageReqVO pageReqVO);

}