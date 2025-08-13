package cn.iocoder.yudao.module.pss.service.packageplaninfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.packageplaninfo.PackagePlanInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.packageplaninfo.PackagePlanInfoMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PACKAGE_PLAN_INFO_NOT_EXISTS;

/**
 * 包装计划模版信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class PackagePlanInfoServiceImpl implements PackagePlanInfoService {

    @Resource
    private PackagePlanInfoMapper packagePlanInfoMapper;

    @Override
    public Integer createPackagePlanInfo(PackagePlanInfoSaveReqVO createReqVO) {
        // 插入
        PackagePlanInfoDO packagePlanInfo = BeanUtils.toBean(createReqVO, PackagePlanInfoDO.class);
        packagePlanInfoMapper.insert(packagePlanInfo);
        // 返回
        return packagePlanInfo.getId();
    }

    @Override
    public void updatePackagePlanInfo(PackagePlanInfoSaveReqVO updateReqVO) {
        // 校验存在
        validatePackagePlanInfoExists(updateReqVO.getId());
        // 更新
        PackagePlanInfoDO updateObj = BeanUtils.toBean(updateReqVO, PackagePlanInfoDO.class);
        packagePlanInfoMapper.updateById(updateObj);
    }

    @Override
    public void deletePackagePlanInfo(Integer id) {
        // 校验存在
        validatePackagePlanInfoExists(id);
        // 删除
        packagePlanInfoMapper.deleteById(id);
    }

    private void validatePackagePlanInfoExists(Integer id) {
        if (packagePlanInfoMapper.selectById(id) == null) {
            throw exception(PACKAGE_PLAN_INFO_NOT_EXISTS);
        }
    }

    @Override
    public PackagePlanInfoDO getPackagePlanInfo(Integer id) {
        return packagePlanInfoMapper.selectById(id);
    }

    @Override
    public PageResult<PackagePlanInfoDO> getPackagePlanInfoPage(PackagePlanInfoPageReqVO pageReqVO) {
        return packagePlanInfoMapper.selectPage(pageReqVO);
    }

}