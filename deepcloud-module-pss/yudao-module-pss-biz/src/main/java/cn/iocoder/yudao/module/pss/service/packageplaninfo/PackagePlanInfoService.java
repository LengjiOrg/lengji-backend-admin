package cn.iocoder.yudao.module.pss.service.packageplaninfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.packageplaninfo.PackagePlanInfoDO;
import jakarta.validation.Valid;

/**
 * 包装计划模版信息 Service 接口
 *
 * @author 超级管理员
 */
public interface PackagePlanInfoService {

    /**
     * 创建包装计划模版信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createPackagePlanInfo(@Valid PackagePlanInfoSaveReqVO createReqVO);

    /**
     * 更新包装计划模版信息
     *
     * @param updateReqVO 更新信息
     */
    void updatePackagePlanInfo(@Valid PackagePlanInfoSaveReqVO updateReqVO);

    /**
     * 删除包装计划模版信息
     *
     * @param id 编号
     */
    void deletePackagePlanInfo(Integer id);

    /**
     * 获得包装计划模版信息
     *
     * @param id 编号
     * @return 包装计划模版信息
     */
    PackagePlanInfoDO getPackagePlanInfo(Integer id);

    /**
     * 获得包装计划模版信息分页
     *
     * @param pageReqVO 分页查询
     * @return 包装计划模版信息分页
     */
    PageResult<PackagePlanInfoDO> getPackagePlanInfoPage(PackagePlanInfoPageReqVO pageReqVO);

}