package cn.iocoder.yudao.module.pss.service.materialdayend;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend.MaterialDayEndDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 仓库日盘点记录 Service 接口
 *
 * @author 超级管理员
 */
public interface MaterialDayEndService {

    /**
     * 创建仓库日盘点记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createMaterialDayEnd(@Valid MaterialDayEndSaveReqVO createReqVO);
    /**
     * 通过分组名称开始创建仓库日盘点
     *
     * @param createReqVO 创建信息
     * @return 成功失败
     */
    boolean createMaterialDayEndByGroupName(@Valid MaterialDayEndReqVO createReqVO);

    /**
     * 更新仓库日盘点记录
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterialDayEnd(@Valid MaterialDayEndSaveReqVO updateReqVO);

    /**
     * 删除仓库日盘点记录
     *
     * @param id 编号
     */
    void deleteMaterialDayEnd(Integer id);

    /**
     * 获得仓库日盘点记录
     *
     * @param id 编号
     * @return 仓库日盘点记录
     */
    MaterialDayEndDO getMaterialDayEnd(Integer id);

    /**
     * 获得仓库日盘点记录分页
     *
     * @param pageReqVO 分页查询
     * @return 仓库日盘点记录分页
     */
    PageResult<MaterialDayEndRespVO> getMaterialDayEndPage(MaterialDayEndPageReqVO pageReqVO);

}