package cn.iocoder.yudao.module.pss.service.countplan;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCancelReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskPageReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.CountPlanUpdateReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsScaleVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountScaleBO;
import cn.iocoder.yudao.module.pss.dal.dataobject.countplan.CountPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordMapper;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventory.InventoryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycount.InventoryCountDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycountdetails.InventoryCountDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.countplan.CountPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventory.InventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorycount.InventoryCountMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorycountdetails.InventoryCountDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import cn.iocoder.yudao.module.pss.enums.PssBizTypeEnum;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.inventory.InventoryService;
import cn.iocoder.yudao.module.pss.service.inventorycountdetails.InventoryCountDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 盘点计划 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class CountPlanServiceImpl implements CountPlanService {

    @Resource
    private CountPlanMapper countPlanMapper;

    @Resource
    private InventoryCountMapper inventoryCountMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private InventoryCountDetailsService inventoryCountDetailsService;

    @Resource
    private InventoryCountDetailsMapper inventoryCountDetailsMapper;

    @Resource
    private InventoryService inventoryService;

    @Resource
    private InventoryMapper inventoryMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private InboundOutboundRecordMapper inboundOutboundRecordMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCountPlan(CountPlanSaveReqVO saveReqVO) {
        // 新建盘点计划校验
        validateCreateCountPlan(saveReqVO);

        CountPlanDO countPlan = BeanUtils.toBean(saveReqVO, CountPlanDO.class);
        String planNo = pssNoRedisDao.generate(PssNoRedisDao.COUNT_PLAN_NO_PREFIX, "");
        if (StringUtils.isEmpty(planNo)) {
            throw exception(GENERATE_PLAN_NO_FAILED);
        }

        countPlan.setPlanNo(planNo);
        countPlan.setState(PssStateEnum.TO_BE_START.getState());
        countPlan.setAuditStatus(BpmTaskStatusEnum.UNABLE_APPROVE.getStatus());

        try {
            // 保存盘点计划
            countPlanMapper.insert(countPlan);

            List<String> warehouseNoList = saveReqVO.getWarehouseNoList();
            // 保存盘点任务和明细
            saveInventoryCountList(warehouseNoList, planNo);
            saveInventoryCountDetailList(warehouseNoList, planNo);
        } catch (Exception e) {
            log.error("创建盘点计划失败，planNo: {}", planNo, e);
            throw exception(COUNT_PLAN_CREATE_FAILED);
        }

        return countPlan.getId();
    }

    private void validateCreateCountPlan(CountPlanSaveReqVO saveReqVO) {
        int count = inventoryCountMapper.validateCreateCountPlan(saveReqVO.getWarehouseNoList());
        if (count > 0){
            throw exception(COUNT_PLAN_HAS_UNFINISHED_TASK);
        }
    }

    private void saveInventoryCountList(List<String> warehouseNoList, String planNo) {
        if (CollUtil.isEmpty(warehouseNoList)){
            return;
        }

        List<InventoryCountDO> taskList = new ArrayList<>();
        for (String warehouseNo : warehouseNoList) {
            InventoryCountDO task = new InventoryCountDO();
            task.setTaskNo(generateTaskNo(planNo, warehouseNo));
            task.setPlanNo(planNo);
            task.setWarehouseNo(warehouseNo);
            task.setState(PssStateEnum.WAIT_INVENTORY_CHECK.getState());
            taskList.add(task);
        }

        inventoryCountMapper.insertBatch(taskList);
    }

    private void saveInventoryCountDetailList(List<String> warehouseNoList, String planNo) {
        if (CollUtil.isEmpty(warehouseNoList)){
            return;
        }

        InventoryReqVO reqVO = new InventoryReqVO();
        reqVO.setWarehouseNoList(warehouseNoList);
        List<InventoryRespVO> respVOList = inventoryService.getInventoryList(reqVO);

        if (CollUtil.isEmpty(respVOList)){
            return;
        }

        ArrayList<InventoryCountDetailsDO> detailsDOList = new ArrayList<>();
        for (InventoryRespVO inventoryRespVO : respVOList) {
            InventoryCountDetailsDO detailsDO = BeanUtils.toBean(inventoryRespVO, InventoryCountDetailsDO.class);
            detailsDO.setTaskNo(generateTaskNo(planNo, inventoryRespVO.getWarehouseNo()));
            detailsDO.setId(null);
            detailsDOList.add(detailsDO);
        }

        inventoryCountDetailsMapper.insertBatch(detailsDOList);
    }

    // 提取 taskNo 拼接逻辑，便于统一修改
    private String generateTaskNo(String planNo, String warehouseNo) {
        return planNo + warehouseNo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCountPlan(CountPlanSaveReqVO updateReqVO) {
        CountPlanDO countPlanDO = validateCountPlanExists(updateReqVO.getId());
        String planNo = countPlanDO.getPlanNo();

        // 更新盘点计划
        CountPlanDO updateObj = BeanUtils.toBean(updateReqVO, CountPlanDO.class);
        countPlanMapper.updateById(updateObj);

        // 删除旧数据
        deleteInventoryCountDetailList(planNo);
        deleteInventoryCountList(planNo);

        // 插入新数据
        List<String> warehouseNoList = updateReqVO.getWarehouseNoList();
        saveInventoryCountList(warehouseNoList, planNo);
        saveInventoryCountDetailList(warehouseNoList, planNo);
    }

    private void deleteInventoryCountList(String planNo) {
        inventoryCountMapper.delete(InventoryCountDO::getPlanNo, planNo);
    }

    private void deleteInventoryCountDetailList(String planNo) {
        List<InventoryCountDO> taskList = inventoryCountMapper.selectList(InventoryCountDO::getPlanNo, planNo);
        if (CollUtil.isNotEmpty(taskList)) {
            List<String> taskNos = taskList.stream()
                    .map(InventoryCountDO::getTaskNo)
                    .toList();

            LambdaUpdateWrapper<InventoryCountDetailsDO> detailWrapper = new LambdaUpdateWrapper<>();
            detailWrapper.in(InventoryCountDetailsDO::getTaskNo, taskNos);
            inventoryCountDetailsMapper.delete(detailWrapper);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCountPlan(Long id) {
        CountPlanDO countPlanDO = validateCountPlanExists(id);
        String planNo = countPlanDO.getPlanNo();

        // 删除仓库盘点明细和盘点任务
        deleteInventoryCountDetailList(planNo);
        deleteInventoryCountList(planNo);

        // 删除盘点计划
        countPlanMapper.deleteById(id);
    }

    private CountPlanDO validateCountPlanExists(Long id) {
        CountPlanDO countPlanDO = countPlanMapper.selectById(id);
        if (countPlanDO == null) {
            throw exception(COUNT_PLAN_NOT_EXISTS);
        }
        return countPlanDO;
    }

    @Override
    public CountPlanRespVO getCountPlan(Long id) {
        List<CountPlanRespVO> result = this.getCountPlanWithoutPage(new CountPlanPageReqVO().setId(id));
        if (CollUtil.isEmpty(result)) {
            return null;
        }
        CountPlanRespVO countPlanRespVO = result.get(0);
        List<InventoryCountDO> inventoryCountDOList = inventoryCountMapper.selectList(InventoryCountDO::getPlanNo, countPlanRespVO.getPlanNo());
        List<String> taskNoList = inventoryCountDOList.stream().map(InventoryCountDO::getTaskNo).toList();
        List<InventoryCountDetailsRespVO> detailsRespVOList = inventoryCountDetailsService.getInventoryCountDetailsList(new InventoryCountDetailsReqVO().setTaskNoList(taskNoList));
        countPlanRespVO.setDetailsRespVOList(detailsRespVOList);
        return countPlanRespVO;
    }

    @Override
    public PageResult<CountPlanRespVO> getCountPlanPage(CountPlanPageReqVO pageReqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<CountPlanRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        // 执行分页查询
        IPage<CountPlanRespVO> result = countPlanMapper.selectPage(page, pageReqVO);
        if (CollUtil.isNotEmpty(result.getRecords())){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getRecords(), CountPlanRespVO::getCreator, CountPlanRespVO::getUpdater, adminUserApi);
            // 获取待办任务
            List<String> processInstanceIdList = new ArrayList<>();
            BpmTaskPageReqDTO pageReqDTO = new BpmTaskPageReqDTO();
            pageReqDTO.setProcessDefinitionKey(PssBizTypeEnum.COUNT_PLAN_CHECK.getType());
            CommonResult<List<String>> taskTodoPage = processInstanceApi.getTaskTodoPage(getLoginUserId(), pageReqDTO);
            if (taskTodoPage.isSuccess()) {
                processInstanceIdList = taskTodoPage.getCheckedData();
            }
            for (CountPlanRespVO record : result.getRecords()) {
                record.setStateName(PssStateEnum.getByState(record.getState()));
                record.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(record.getAuditStatus()).getName());
                record.setAuditButtonFlag(processInstanceIdList.contains(record.getProcessInstanceId()));
                record.setCreator(userInfoMap.get(Long.valueOf(record.getCreator())));
                record.setUpdater(userInfoMap.get(Long.valueOf(record.getUpdater())));
            }
        }
        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<CountPlanRespVO> getCountPlanWithoutPage(CountPlanPageReqVO pageReqVO) {
        List<CountPlanRespVO> result = countPlanMapper.selectWithoutPage(pageReqVO);
        if (CollUtil.isNotEmpty(result)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, CountPlanRespVO::getCreator, CountPlanRespVO::getUpdater, adminUserApi);
            for (CountPlanRespVO record : result) {
                record.setStateName(PssStateEnum.getByState(record.getState()));
                record.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(record.getAuditStatus()).getName());
                record.setCreator(userInfoMap.get(Long.valueOf(record.getCreator())));
                record.setUpdater(userInfoMap.get(Long.valueOf(record.getUpdater())));
            }
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void startCountPlan(Long id) {
        CountPlanDO countPlanDO = validateCountPlanExists(id);
        String planNo = countPlanDO.getPlanNo();

        //更新盘点计划
        LambdaUpdateWrapper<CountPlanDO> planWrapper = new LambdaUpdateWrapper<CountPlanDO>()
                .set(CountPlanDO::getCountStartTime, LocalDateTime.now())
                .set(CountPlanDO::getState, PssStateEnum.INVENTORY_CHECK.getState())
                .set(CountPlanDO::getAuditStatus, BpmTaskStatusEnum.UNABLE_APPROVE.getStatus())
                .eq(CountPlanDO::getId, id);
        countPlanMapper.update(null, planWrapper);

        // 更新盘点任务
        LambdaUpdateWrapper<InventoryCountDO> taskWrapper = new LambdaUpdateWrapper<InventoryCountDO>()
                .set(InventoryCountDO::getState, PssStateEnum.INVENTORY_CHECK.getState())
                .eq(InventoryCountDO::getPlanNo, planNo);
        inventoryCountMapper.update(null, taskWrapper);

        // 删除旧的盘点明细
        deleteInventoryCountDetailList(planNo);

        // 插入新的盘点明细
        List<InventoryCountDO> inventoryCountDOList = inventoryCountMapper.selectList(InventoryCountDO::getPlanNo, planNo);
        List<String> warehouseNoList = inventoryCountDOList.stream().map(InventoryCountDO::getWarehouseNo).toList();
        saveInventoryCountDetailList(warehouseNoList, planNo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelCountPlan(Long id) {
        CountPlanDO countPlanDO = validateCountPlanExists(id);
        String planNo = countPlanDO.getPlanNo();
        String processInstanceId = countPlanDO.getProcessInstanceId();
        Integer auditStatus = countPlanDO.getAuditStatus();

        // 如果盘点计划已发起工作流，取消工作流
        if (StringUtils.isNotEmpty(processInstanceId) && BpmTaskStatusEnum.RUNNING.getStatus().equals(auditStatus)){
            BpmProcessInstanceCancelReqDTO reqDTO = new BpmProcessInstanceCancelReqDTO();
            reqDTO.setId(processInstanceId);
            reqDTO.setReason("取消盘点");
            processInstanceApi.cancelProcessInstanceByStartUser(Long.valueOf(countPlanDO.getCreator()), reqDTO);
        }

        // 更新盘点计划
        LambdaUpdateWrapper<CountPlanDO> planWrapper = new LambdaUpdateWrapper<CountPlanDO>()
                .set(CountPlanDO::getCountStartTime, null)
                .set(CountPlanDO::getState, PssStateEnum.CANCELED.getState())
                .set(CountPlanDO::getAuditStatus, BpmTaskStatusEnum.UNABLE_APPROVE.getStatus())
                .eq(CountPlanDO::getId, id);
        countPlanMapper.update(null, planWrapper);

        // 更新盘点任务状态
        LambdaUpdateWrapper<InventoryCountDO> taskWrapper = new LambdaUpdateWrapper<InventoryCountDO>()
                .set(InventoryCountDO::getState, PssStateEnum.WAIT_INVENTORY_CHECK.getState())
                .eq(InventoryCountDO::getPlanNo, planNo);
        inventoryCountMapper.update(null, taskWrapper);
    }

    @Override
    public Map<String, Object> queryCountingTask(String warehouseNo) {
        Map<String, Object> result = new HashMap<>(8);
        result.put("warehouseNo", warehouseNo);
        List<InventoryCountDetailsScaleVO> scaleVOList = inventoryCountMapper.queryCountingTask(warehouseNo);
        if (CollUtil.isNotEmpty(scaleVOList)){
            result.put("taskNo", scaleVOList.get(0).getTaskNo());
            result.put("dataList", scaleVOList);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void commitCounting(InventoryCountScaleBO data) {
        InventoryCountDO inventoryCountDO = inventoryCountMapper.selectFirstOne(
                InventoryCountDO::getTaskNo, data.getTaskNo(),
                InventoryCountDO::getWarehouseNo, data.getWarehouseNo()
        );

        if (inventoryCountDO == null) {
            throw exception(COUNT_PLAN_NOT_EXISTS);
        }

        // 更新盘点任务状态
        LambdaUpdateWrapper<InventoryCountDO> taskWrapper = new LambdaUpdateWrapper<InventoryCountDO>();
        taskWrapper.set(InventoryCountDO::getState, data.getCompleted()
                        ? PssStateEnum.INVENTORY_CHECKED.getState()
                        : PssStateEnum.INVENTORY_CHECK.getState())
                .eq(InventoryCountDO::getId, inventoryCountDO.getId());
        inventoryCountMapper.update(taskWrapper);

        List<InventoryCountDetailsDO> detailsList = inventoryCountDetailsMapper.selectList(
                InventoryCountDetailsDO::getTaskNo, data.getTaskNo()
        );

        // 更新盘点明细
        List<InventoryCountDetailsDO> updatedList = new ArrayList<>();
        for (InventoryCountDetailsScaleVO vo : data.getMaterialList()) {
            for (InventoryCountDetailsDO detail : detailsList) {
                if (detail.getMaterialCode().equals(vo.getMaterialCode()) && detail.getBatchNum().equals(vo.getBatchNum())) {
                    detail.setCountQty(vo.getCountQty());
                    detail.setCountPiecesQty(vo.getCountPiecesQty());
                    detail.setCountTime(vo.getCountTime());
                    detail.setScaleCode(vo.getScaleCode());
                    detail.setOperatorId(vo.getOperatorId());
                    detail.setIsCount(true);
                    updatedList.add(detail);
                    break;
                }
            }
        }

        if (!updatedList.isEmpty()) {
            inventoryCountDetailsMapper.updateBatch(updatedList);
        }

        String planNo = inventoryCountDO.getPlanNo();
        List<InventoryCountDO> taskList = inventoryCountMapper.selectList(InventoryCountDO::getPlanNo, planNo);

        boolean allChecked = taskList.stream()
                .allMatch(task -> task.getState().equals(PssStateEnum.INVENTORY_CHECKED.getState()));

        if (allChecked) {
            CountPlanDO planDO = countPlanMapper.selectFirstOne(CountPlanDO::getPlanNo, planNo);
            // 自动发起盘点管理审核工作流
            String processInstanceId = processInstanceApi.createProcessInstance(Long.valueOf(planDO.getCreator()),
                    new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PssBizTypeEnum.COUNT_PLAN_CHECK.getType())
                            .setBusinessKey(String.valueOf(planDO.getId()))).getCheckedData();

            // 如果所有任务都已盘点完成，更新盘点计划状态
            LambdaUpdateWrapper<CountPlanDO> planWrapper = new LambdaUpdateWrapper<>();
            String instanceId = planDO.getProcessInstanceId();
            String originInstanceId = planDO.getOriginProcessInstanceId();
            if (StringUtils.isEmpty(originInstanceId)) {
                planWrapper.set(CountPlanDO::getOriginProcessInstanceId, instanceId);
            } else {
                planWrapper.set(CountPlanDO::getOriginProcessInstanceId, originInstanceId + "," + instanceId);
            }
            planWrapper.set(CountPlanDO::getState, PssStateEnum.INVENTORY_CHECKED.getState())
                       .set(CountPlanDO::getProcessInstanceId, processInstanceId)
                       .set(CountPlanDO::getAuditStatus, BpmTaskStatusEnum.RUNNING.getStatus())
                       .eq(CountPlanDO::getId, planDO.getId());
            countPlanMapper.update(planWrapper);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCountPlanStatus(Long id, Integer status) {
        CountPlanDO countPlanDO = validateCountPlanExists(id);
        LambdaUpdateWrapper<CountPlanDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(CountPlanDO::getAuditStatus, status);

        if (BpmTaskStatusEnum.REJECT.getStatus().equals(status)) {
            handleRejectedStatus(updateWrapper);
        } else if (BpmTaskStatusEnum.CANCEL.getStatus().equals(status)) {
            handleCancelStatus(updateWrapper);
        } else {
            handleApprovedStatus(countPlanDO);
        }

        // 执行最终更新
        updateWrapper.eq(CountPlanDO::getId, id);
        countPlanMapper.update(null, updateWrapper);
    }

    private void handleCancelStatus(LambdaUpdateWrapper<CountPlanDO> updateWrapper) {
        updateWrapper.set(CountPlanDO::getState, PssStateEnum.CANCELED.getState());
        updateWrapper.set(CountPlanDO::getAuditStatus, BpmTaskStatusEnum.UNABLE_APPROVE.getStatus());
    }

    @Override
    public void updateCountingTask(CountPlanUpdateReqVO updateReqVO) {
        LambdaQueryWrapperX<CountPlanDO> queryWrapper = new LambdaQueryWrapperX<>();
        queryWrapper.eq(CountPlanDO::getProcessInstanceId, updateReqVO.getProcessInstanceId())
                .or()
                .like(CountPlanDO::getOriginProcessInstanceId, updateReqVO.getProcessInstanceId());
        CountPlanDO countPlanDO = countPlanMapper.selectOne(queryWrapper);
        List<InventoryCountDO> inventoryCountDOList = inventoryCountMapper.selectList(InventoryCountDO::getPlanNo, countPlanDO.getPlanNo());
        List<String> warehouseNoList = updateReqVO.getWarehouseNoList();
        if (CollUtil.isNotEmpty(warehouseNoList)){
            for (InventoryCountDO inventoryCountDO : inventoryCountDOList) {
                if (warehouseNoList.contains(inventoryCountDO.getWarehouseNo())){
                    inventoryCountDO.setState(PssStateEnum.INVENTORY_CHECK.getState());
                }else {
                    inventoryCountDO.setState(PssStateEnum.INVENTORY_CHECKED.getState());
                }
            }
            inventoryCountMapper.updateBatch(inventoryCountDOList);
        }
    }

    // 处理状态为 REJECT 的情况
    private void handleRejectedStatus(LambdaUpdateWrapper<CountPlanDO> updateWrapper) {
        updateWrapper.set(CountPlanDO::getState, PssStateEnum.INVENTORY_CHECK.getState());
    }

    // 处理状态为 APPROVED 的情况
    private void handleApprovedStatus(CountPlanDO countPlanDO) {
        String planNo = countPlanDO.getPlanNo();
        String description = countPlanDO.getDescription();

        List<InventoryCountDO> countDOList = inventoryCountMapper.selectList(InventoryCountDO::getPlanNo, planNo);
        List<String> taskNoList = countDOList.stream().map(InventoryCountDO::getTaskNo).toList();
        List<String> warehouseNoList = countDOList.stream().map(InventoryCountDO::getWarehouseNo).toList();

        List<InventoryCountDetailsRespVO> detailsList = inventoryCountDetailsMapper.getInventoryCountDetailsList(
                new InventoryCountDetailsReqVO().setTaskNoList(taskNoList).setIsCount(true));
        List<InventoryRespVO> inventoryList = inventoryService.getInventoryList(new InventoryReqVO().setWarehouseNoList(warehouseNoList));

        List<InventoryDO> updatedInventoryList = new ArrayList<>();
        List<InboundOutboundRecordDO> recordList = new ArrayList<>();

        for (InventoryCountDetailsRespVO detail : detailsList) {
            for (InventoryRespVO respVO : inventoryList) {
                if (matchesInventory(detail, respVO)) {
                    InventoryDO inventoryDO = BeanUtils.toBean(respVO, InventoryDO.class);
                    inventoryDO.setQuantity(detail.getCountQty());
                    inventoryDO.setPiecesQty(detail.getCountPiecesQty());
                    updatedInventoryList.add(inventoryDO);

                    BigDecimal qtyDiff = detail.getCountQty().subtract(respVO.getQuantity());
                    BigDecimal piecesQtyDiff = detail.getCountPiecesQty().subtract(respVO.getPiecesQty());

                    if (qtyDiff.compareTo(BigDecimal.ZERO) != 0 || piecesQtyDiff.compareTo(BigDecimal.ZERO) != 0) {
                        InboundOutboundRecordDO recordDO = BeanUtils.toBean(detail, InboundOutboundRecordDO.class);
                        recordDO.setQuantity(qtyDiff);
                        recordDO.setPiecesQty(piecesQtyDiff);
                        recordDO.setBusinessType(InboundBusinessTypeEnum.INVENTORY_COUNT.getState());
                        recordDO.setSourceNo(planNo);
                        recordDO.setDescription(description);
                        recordDO.setUserNo(detail.getOperatorId());
                        recordDO.setOperationTime(DateUtil.toLocalDateTime(detail.getCountTime()));
                        recordDO.setId(null);
                        recordList.add(recordDO);
                    }
                    break;
                }
            }
        }

        if (!updatedInventoryList.isEmpty()) {
            inventoryMapper.updateBatch(updatedInventoryList);
        }

        if (!recordList.isEmpty()) {
            inboundOutboundRecordMapper.insertBatch(recordList);
        }
    }

    // 提取匹配条件判断，增强可读性
    private boolean matchesInventory(InventoryCountDetailsRespVO detail, InventoryRespVO respVO) {
        return detail.getWarehouseNo().equals(respVO.getWarehouseNo())
                && detail.getMaterialCode().equals(respVO.getMaterialCode())
                && detail.getBatchNum().equals(respVO.getBatchNum());
    }

}