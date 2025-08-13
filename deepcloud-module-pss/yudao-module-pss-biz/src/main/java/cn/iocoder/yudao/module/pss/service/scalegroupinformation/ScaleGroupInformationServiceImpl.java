package cn.iocoder.yudao.module.pss.service.scalegroupinformation;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.material.vo.MaterialListRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.GroupInformationVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.scalegroupinformation.ScaleGroupInformationDO;
import cn.iocoder.yudao.module.pss.dal.mysql.scalegroupinformation.ScaleGroupInformationMapper;
import cn.iocoder.yudao.module.pss.service.dayendmaterialgroup.DayEndMaterialGroupService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 秤分组管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ScaleGroupInformationServiceImpl implements ScaleGroupInformationService {

    @Resource
    private ScaleGroupInformationMapper scaleGroupInformationMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DayEndMaterialGroupService dayEndMaterialGroupService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createScaleGroupInformation(ScaleGroupInformationSaveReqVO createReqVO) {
        // 秤编码唯一性校验
        validateScaleCodeUnique(createReqVO.getScaleCode());
        // 校验同一个分组，不可被分配到多个秤中
        validateGroupUnique(createReqVO, null);
        return scaleGroupInformationMapper.insert(BeanUtils.toBean(createReqVO, ScaleGroupInformationDO.class));
    }

    private void validateGroupUnique(ScaleGroupInformationSaveReqVO reqVO, Integer excludeId) {
        String scaleCode = reqVO.getScaleCode();
        String groupInfo = reqVO.getGroupInfo();

        // 如果分组信息为空，无需校验
        if (StringUtils.isEmpty(groupInfo)) {
            return;
        }

        // 解析分组ID列表
        String[] groupIdArray = groupInfo.split(",");
        for (String groupIdStr : groupIdArray) {

            // 查询使用了该分组ID的所有秤信息
            LambdaQueryWrapper<ScaleGroupInformationDO> queryWrapper = new LambdaQueryWrapper<ScaleGroupInformationDO>()
                    .like(ScaleGroupInformationDO::getGroupInfo, groupIdStr.trim());
            List<ScaleGroupInformationDO> existingList = scaleGroupInformationMapper.selectList(queryWrapper);

            // 检查是否有其他秤使用了该分组ID
            boolean isGroupUsedByOtherScale = existingList.stream()
                    .filter(item -> !item.getScaleCode().equals(scaleCode))
                    .filter(item -> excludeId == null || !excludeId.equals(item.getId()))
                    .anyMatch(item -> Arrays.asList(item.getGroupInfo().split(","))
                            .contains(groupIdStr.trim()));

            if (isGroupUsedByOtherScale) {
                throw exception(SCALE_GROUP_INFORMATION_EXISTS);
            }
        }
    }

    private void validateScaleCodeUnique(String scaleCode) {
        List<ScaleGroupInformationDO> list = scaleGroupInformationMapper.selectList(ScaleGroupInformationDO::getScaleCode, scaleCode);
        if (CollUtil.isNotEmpty(list)) {
            throw exception(SCALE_CODE_EXISTS);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateScaleGroupInformation(ScaleGroupInformationSaveReqVO updateReqVO) {
        ScaleGroupInformationDO scaleGroupInformationDO = validateScaleGroupInformationExists(updateReqVO.getId());
        if (!updateReqVO.getScaleCode().equals(scaleGroupInformationDO.getScaleCode())){
            validateScaleCodeUnique(updateReqVO.getScaleCode());
        }
        if (!updateReqVO.getScaleCode().equals(scaleGroupInformationDO.getScaleCode())
                || !updateReqVO.getGroupInfo().equals(scaleGroupInformationDO.getGroupInfo())){
            // 传入排除ID参数，避免更新时误判
            validateGroupUnique(updateReqVO, updateReqVO.getId());
        }
        scaleGroupInformationMapper.updateById(BeanUtils.toBean(updateReqVO, ScaleGroupInformationDO.class));
    }

    @Override
    public void deleteScaleGroupInformation(Integer id) {
        validateScaleGroupInformationExists(id);
        scaleGroupInformationMapper.deleteById(id);
    }

    private ScaleGroupInformationDO validateScaleGroupInformationExists(Integer id) {
        ScaleGroupInformationDO scaleGroupInformationDO = scaleGroupInformationMapper.selectById(id);
        if (scaleGroupInformationDO == null) {
            throw exception(SCALE_GROUP_INFORMATION_NOT_EXISTS);
        }
        return scaleGroupInformationDO;
    }

    @Override
    public ScaleGroupInformationRespVO getScaleGroupInformation(String scaleCode, Integer groupId, String warehouseNo) {
        List<ScaleGroupInformationRespVO> respVOList = this.getScaleGroupInformationWithoutPage(new ScaleGroupInformationPageReqVO()
                .setScaleCode(scaleCode)
                .setGroupId(groupId)
                .setWarehouseNo(warehouseNo));
        if (CollUtil.isEmpty(respVOList)){
            return null;
        }
        ScaleGroupInformationRespVO result = respVOList.get(0);
        if (groupId == null){
            List<GroupInformationVO> groupInfoList = BeanUtils.toBean(respVOList, GroupInformationVO.class).stream().distinct().toList();
            result.setGroupInfoList(groupInfoList);
            result.setGroupId(null);
            result.setGroupName(null);
        }
        if (StringUtils.isNotEmpty(warehouseNo)){
            DayEndMaterialGroupPageReqVO reqVO = new DayEndMaterialGroupPageReqVO();
            reqVO.setPageSize(PAGE_SIZE_NONE);
            reqVO.setGroupId(groupId);
            reqVO.setWarehouseNo(warehouseNo);
            PageResult<DayEndMaterialGroupRespVO> dayEndMaterialGroupPage = dayEndMaterialGroupService.getDayEndMaterialGroupPage(reqVO);
            result.setMaterialList(BeanUtils.toBean(dayEndMaterialGroupPage.getList(), MaterialListRespVO.class));
        } else {
            result.setWarehouseNo(null);
            result.setWarehouseName(null);
        }
        return result;
    }

    @Override
    public PageResult<ScaleGroupInformationRespVO> getScaleGroupInformationPage(ScaleGroupInformationPageReqVO pageReqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<ScaleGroupInformationRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());

        // 执行分页查询
        IPage<ScaleGroupInformationRespVO> result = scaleGroupInformationMapper.selectPage(page, pageReqVO);

        List<ScaleGroupInformationRespVO> records = result.getRecords();
        if (CollUtil.isNotEmpty(records)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(records, ScaleGroupInformationRespVO::getCreator, ScaleGroupInformationRespVO::getUpdater, adminUserApi);
            records.forEach(item -> {
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<ScaleGroupInformationRespVO> getScaleGroupInformationWithoutPage(ScaleGroupInformationPageReqVO reqVO) {
        List<ScaleGroupInformationRespVO> records = scaleGroupInformationMapper.selectWithoutPage(reqVO);
        if (CollUtil.isNotEmpty(records)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(records, ScaleGroupInformationRespVO::getCreator, ScaleGroupInformationRespVO::getUpdater, adminUserApi);
            records.forEach(item -> {
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }
        return records;
    }

}