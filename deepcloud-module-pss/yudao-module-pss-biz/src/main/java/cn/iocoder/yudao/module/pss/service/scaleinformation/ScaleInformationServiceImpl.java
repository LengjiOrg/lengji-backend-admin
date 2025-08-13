package cn.iocoder.yudao.module.pss.service.scaleinformation;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.scaleinformation.ScaleInformationDO;
import cn.iocoder.yudao.module.pss.dal.mysql.scaleinformation.ScaleInformationMapper;
import cn.iocoder.yudao.module.pss.service.scalegroupinformation.ScaleGroupInformationService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.SCALE_CODE_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.SCALE_INFORMATION_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 秤基本信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ScaleInformationServiceImpl implements ScaleInformationService {

    @Resource
    private ScaleInformationMapper scaleInformationMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private ScaleGroupInformationService scaleGroupInformationService;


    @Override
    public List<String> queryDayEndGroupsByScaleCode(ScaleInformationInfoVO createReqVO) {
        List<ScaleGroupInformationRespVO> respVOList = scaleGroupInformationService.getScaleGroupInformationWithoutPage(new ScaleGroupInformationPageReqVO().setScaleCode(createReqVO.getScaleCode()));
        return respVOList.stream().map(ScaleGroupInformationRespVO::getGroupName).distinct().toList();
    }

    @Override
    public Integer createScaleInformation(ScaleInformationSaveReqVO createReqVO) {
        // 校验秤编码是否存在
        validateScaleCodeExists(createReqVO.getScaleCode());
        // 插入
        ScaleInformationDO scaleInformation = BeanUtils.toBean(createReqVO, ScaleInformationDO.class);
        scaleInformationMapper.insert(scaleInformation);
        // 返回
        return scaleInformation.getId();
    }

    private void validateScaleCodeExists(String scaleCode) {
        ScaleInformationDO scaleInformationDO = scaleInformationMapper.selectOne(ScaleInformationDO::getScaleCode, scaleCode);
        if (scaleInformationDO != null) {
            throw exception(SCALE_CODE_EXISTS);
        }
    }

    @Override
    public void updateScaleInformation(ScaleInformationSaveReqVO updateReqVO) {
        // 校验存在
        ScaleInformationDO scaleInformationDO = validateScaleInformationExists(updateReqVO.getId());
        // 校验秤编码是否存在
        if (!scaleInformationDO.getScaleCode().equals(updateReqVO.getScaleCode())){
            validateScaleCodeExists(updateReqVO.getScaleCode());
        }
        // 更新
        ScaleInformationDO updateObj = BeanUtils.toBean(updateReqVO, ScaleInformationDO.class);
        scaleInformationMapper.updateById(updateObj);
    }

    @Override
    public void deleteScaleInformation(Integer id) {
        // 校验存在
        validateScaleInformationExists(id);
        // 删除
        scaleInformationMapper.deleteById(id);
    }

    private ScaleInformationDO validateScaleInformationExists(Integer id) {
        ScaleInformationDO scaleInformationDO = scaleInformationMapper.selectById(id);
        if (scaleInformationDO == null) {
            throw exception(SCALE_INFORMATION_NOT_EXISTS);
        }
        return scaleInformationDO;
    }

    @Override
    public ScaleInformationRespVO getScaleInformation(Integer id) {
        ScaleInformationDO scaleInformationDO = scaleInformationMapper.selectById(id);
        ScaleInformationRespVO respVO = BeanUtils.toBean(scaleInformationDO, ScaleInformationRespVO.class);
        List<ScaleInformationRespVO> respVOList = this.getScaleInformationWithoutPage(new ScaleInformationPageReqVO().setId(id));
        respVO.setWarehouseRespVOList(BeanUtils.toBean(respVOList, WarehouseRespVO.class));
        return respVO;
    }

    @Override
    public PageResult<ScaleInformationRespVO> getScaleInformationPage(ScaleInformationPageReqVO pageReqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<ScaleInformationRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());

        // 执行分页查询
        IPage<ScaleInformationRespVO> result = scaleInformationMapper.selectPage(page, pageReqVO);

        List<ScaleInformationRespVO> records = result.getRecords();
        if (CollUtil.isNotEmpty(records)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(records, ScaleInformationRespVO::getCreator, ScaleInformationRespVO::getUpdater, adminUserApi);
            records.forEach(item -> {
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<ScaleInformationRespVO> getScaleInformationWithoutPage(ScaleInformationPageReqVO pageReqVO) {
        List<ScaleInformationRespVO> result = scaleInformationMapper.selectWithoutPage(pageReqVO);
        if (CollUtil.isNotEmpty(result)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, ScaleInformationRespVO::getCreator, ScaleInformationRespVO::getUpdater, adminUserApi);
            result.forEach(item -> {
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }
        return result;
    }

    @Override
    public List<ScaleInformationRespVO> getScaleInformationList(ScaleInformationPageReqVO reqVO) {
        LambdaQueryWrapperX<ScaleInformationDO> query = new LambdaQueryWrapperX<ScaleInformationDO>()
                .likeIfPresent(ScaleInformationDO::getScaleCode, reqVO.getScaleCode());
        List<ScaleInformationDO> list = scaleInformationMapper.selectList(query);
        return BeanUtils.toBean(list, ScaleInformationRespVO.class);
    }

}