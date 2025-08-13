package cn.iocoder.yudao.module.pss.service.purchaseorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskPageReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.erp.api.forecastSales.ForecastSalesPlanApi;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastDailyProductSalesDto;
import cn.iocoder.yudao.module.pss.constants.MessageTemplateConstants;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordMapper;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventory.InventoryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorylinesetting.InventoryLineSettingDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo.MaterialBatchInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialrelation.MaterialRelationDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchasedelivery.PurchaseDeliveryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorder.PurchaseOrderDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorderdetails.PurchaseOrderDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.supplier.SupplierDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventory.InventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorylinesetting.InventoryLineSettingMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.material.MaterialMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialbatchinfo.MaterialBatchInfoMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialconvertconfig.MaterialConvertConfigMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialrelation.MaterialRelationMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.purchasedelivery.PurchaseDeliveryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.purchaseorder.PurchaseOrderMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.purchaseorderdetails.PurchaseOrderDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.supplier.SupplierMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.*;
import cn.iocoder.yudao.module.pss.service.deliveryproofdocument.DeliveryProofDocumentService;
import cn.iocoder.yudao.module.pss.service.inventory.InventoryService;
import cn.iocoder.yudao.module.system.api.notify.NotifyMessageSendApi;
import cn.iocoder.yudao.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import cn.iocoder.yudao.module.system.api.permission.RoleApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.constants.LogRecordConstants.*;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.*;

/**
 * @author Administrator
 * @date 2025/5/19 11:19
 */
@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Resource
    private PssNoRedisDao noRedisDAO;

    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private PurchaseOrderDetailsMapper purchaseDetailsMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;

    @Resource
    private PurchaseDeliveryMapper purchaseDeliveryMapper;

    @Resource
    private SupplierMapper supplierMapper;

    @Resource
    private MaterialMapper materialMapper;

    @Resource
    private RoleApi roleApi;

    @Resource
    private DeliveryProofDocumentService deliveryProofDocumentService;

    @Resource
    private MaterialBatchInfoMapper materialBatchInfoMapper;

    @Resource
    private MaterialRelationMapper materialRelationMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private InventoryService inventoryService;

    @Resource
    private InboundOutboundRecordMapper inboundOutboundRecordMapper;

    @Resource
    private ForecastSalesPlanApi forecastSalesPlanApi;

    @Resource
    private MaterialConvertConfigMapper materialConvertConfigMapper;

    @Resource
    private InventoryMapper inventoryMapper;

    @Resource
    private InventoryLineSettingMapper inventoryLineSettingMapper;

    @Value("${material.batchIndex.remainDays:-3}")
    private Integer batchIndexRemainDays;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_CREATE_SUB_TYPE, bizNo = "{{#order.id}}",
            success = PSS_ORDER_CREATE_SUCCESS)
    public Long createOrder(PurchaseOrderAddBO purchaseOrderAddBO) {
        // 生成序号
        String orderNo = noRedisDAO.generate(PssNoRedisDao.PURCHASE_ORDER_NO_PREFIX, purchaseOrderAddBO.getSupplierCode());
        if (purchaseOrderMapper.selectByOrderNo(orderNo) != null) {
            throw exception(PURCHASE_ORDER_NO_EXISTS);
        }
        // 插入采购订单
        PurchaseOrderDO purchaseOrderDO = BeanUtils.toBean(purchaseOrderAddBO, PurchaseOrderDO.class).setOrderNo(orderNo);
        purchaseOrderDO.setState(PssStateEnum.IN_PURCHASE.getState());
        purchaseOrderDO.setAuditStatus(BpmTaskStatusEnum.NOT_START.getStatus());
        purchaseOrderMapper.insert(purchaseOrderDO);

        // 插入订单关联物料
        List<PurchaseOrderDetailsBO> purchaseDetailsBoList = purchaseOrderAddBO.getPurchaseDetailsBoList();
        if (CollUtil.isNotEmpty(purchaseDetailsBoList)) {
            List<PurchaseOrderDetailsDO> purchaseDetailsDoList = BeanUtils.toBean(purchaseDetailsBoList, PurchaseOrderDetailsDO.class);
            purchaseDetailsDoList.forEach(item -> {
                item.setOrderNo(orderNo);
            });
            purchaseDetailsMapper.insertBatch(purchaseDetailsDoList);

            //保存物料属性偏好
            saveMaterialRelation(purchaseDetailsBoList);
        }

        // 记录操作日志上下文
        LogRecordContext.putVariable("order", purchaseOrderDO);

        return purchaseOrderDO.getId();
    }

    @Override
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_CHECK_SUB_TYPE, bizNo = "{{#order.id}}",
            success = PSS_ORDER_CHECK_SUCCESS)
    public void updateOrderStatus(Long id, Integer status) {
        validateOrderExists(id);
        PurchaseOrderDO purchaseOrderDO = new PurchaseOrderDO().setId(id).setAuditStatus(status);
        if (BpmTaskStatusEnum.APPROVE.getStatus().equals(status)) {
            purchaseOrderDO.setState(PssStateEnum.UPON_ARRIVAL.getState());
        } else if (BpmTaskStatusEnum.REJECT.getStatus().equals(status)) {
            purchaseOrderDO.setState(PssStateEnum.REJECT_PURCHASE.getState());
        }
        purchaseOrderMapper.updateById(purchaseOrderDO);
        // 记录操作日志上下文
        LogRecordContext.putVariable("order", purchaseOrderDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_END_SUB_TYPE, bizNo = "{{#idList}}",
            success = PSS_ORDER_END_SUCCESS)
    public void endOrder(List<Long> idList) {
        LambdaUpdateWrapper<PurchaseOrderDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(PurchaseOrderDO::getState, PssStateEnum.CLOSED.getState());
        updateWrapper.eq(PurchaseOrderDO::getAuditStatus, BpmTaskStatusEnum.APPROVE.getStatus());
        updateWrapper.in(PurchaseOrderDO::getId, idList);
        purchaseOrderMapper.update(updateWrapper);
    }

    @Override
    public PageResult<PurchaseOrderDetailsVO> getPurchaseOrderVOPage(PurchaseOrderQuery query) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<PurchaseOrderDetailsVO> page = new Page<>(query.getPageNo(), query.getPageSize());

        // 执行分页查询
        IPage<PurchaseOrderDetailsVO> result = purchaseDetailsMapper.selectPage(page, query);

        List<PurchaseOrderDetailsVO> list = result.getRecords();
        if (CollUtil.isNotEmpty(list)){
            // 获取待办任务
            List<String> processInstanceIdList = new ArrayList<>();
            BpmTaskPageReqDTO pageReqDTO = new BpmTaskPageReqDTO();
            pageReqDTO.setProcessDefinitionKey(PssBizTypeEnum.ORDER_ADD.getType());
            CommonResult<List<String>> taskTodoPage = processInstanceApi.getTaskTodoPage(getLoginUserId(), pageReqDTO);
            if (taskTodoPage.isSuccess()) {
                processInstanceIdList = taskTodoPage.getCheckedData();
            }
            List<String> finalProcessInstanceIdList = processInstanceIdList;

            // 获取工作流发起人
            List<Long> userIdList = new ArrayList<>();
            CommonResult<List<Long>> modelList = processInstanceApi.getModelList(PURCHASE_ORDER);
            if (modelList.isSuccess()) {
                userIdList = modelList.getCheckedData();
            }
            boolean submitFlag = userIdList.contains(getLoginUserId()) || userIdList.isEmpty();
            list.forEach(item -> {
                item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
                item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
                item.setOrderTypeName(PurchaseOrderTypeEnum.getByState(item.getOrderType()));
                item.setSettlementTypeName(PurchaseSettlementTypeEnum.getByState(item.getSettlementType()));
                item.setStateName(PssStateEnum.getByState(item.getState()));
                item.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(item.getAuditStatus()).getName());
                item.setAuditButtonFlag(finalProcessInstanceIdList.contains(item.getProcessInstanceId()));
                item.setSubmitButtonFlag(submitFlag);
            });
        }

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<PurchaseOrderDetailsVO> getPurchaseOrderVOList(PurchaseOrderQuery purchaseOrderQuery) {
        List<PurchaseOrderDetailsVO> list = purchaseDetailsMapper.selectWithoutPage(purchaseOrderQuery);
        list.forEach(item -> {
            item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
            item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
            item.setOrderTypeName(PurchaseOrderTypeEnum.getByState(item.getOrderType()));
            item.setSettlementTypeName(PurchaseSettlementTypeEnum.getByState(item.getSettlementType()));
            item.setStateName(PssStateEnum.getByState(item.getState()));
            item.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(item.getAuditStatus()).getName());
        });
        return list;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_DELETE_SUB_TYPE, bizNo = "{{#order.id}}",
            success = PSS_ORDER_DELETE_SUCCESS)
    public void delete(Long id) {
        // 校验存在
        PurchaseOrderDO purchaseOrderDO = validateOrderExists(id);
        // 删除订单详情
        Map<String, Object> map = new HashMap<>();
        map.put("order_no", purchaseOrderDO.getOrderNo());
        purchaseDetailsMapper.deleteByMap(map);
        // 删除订单
        purchaseOrderMapper.deleteById(id);
        LogRecordContext.putVariable("order", purchaseOrderDO);
    }

    @Override
    public PurchaseOrderVO getOrderDetails(Long id) {
        PurchaseOrderDO purchaseOrderDO = purchaseOrderMapper.selectById(id);
        PurchaseOrderVO purchaseOrderVO = BeanUtils.toBean(purchaseOrderDO, PurchaseOrderVO.class);
        if (purchaseOrderVO != null) {
            purchaseOrderVO.setOrderTypeName(PurchaseOrderTypeEnum.getByState(purchaseOrderDO.getOrderType()));
            purchaseOrderVO.setSettlementTypeName(PurchaseSettlementTypeEnum.getByState(purchaseOrderDO.getSettlementType()));
            purchaseOrderVO.setStateName(PssStateEnum.getByState(purchaseOrderDO.getState()));
            purchaseOrderVO.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(purchaseOrderDO.getAuditStatus()).getName());
            // 获取用户信息
            Map<Long, String> userInfoMap = adminUserApi.getUserList(List.of(Long.valueOf(purchaseOrderVO.getCreator()))).getCheckedData()
                    .stream().collect(Collectors.toMap(AdminUserRespDTO::getId, AdminUserRespDTO::getNickname));
            purchaseOrderVO.setCreator(userInfoMap.get(Long.valueOf(purchaseOrderVO.getCreator())));
            List<PurchaseOrderDetailsDO> purchaseOrderDetailsDOList = purchaseDetailsMapper.selectList(new QueryWrapper<PurchaseOrderDetailsDO>().eq("order_no", purchaseOrderDO.getOrderNo()));
            List<SupplierDO> supplierDOList = supplierMapper.selectList(new QueryWrapper<SupplierDO>().in("code",
                    purchaseOrderDetailsDOList.stream().map(PurchaseOrderDetailsDO::getManufacturerCode).collect(Collectors.toSet())));
            Map<String, String> supplierMap = supplierDOList.stream().collect(
                    Collectors.toMap(SupplierDO::getCode, SupplierDO::getName, (existing, replacement) -> replacement));
            List<MaterialDO> materialDOList =  materialMapper.selectList(new QueryWrapper<MaterialDO>().in("code",
                    purchaseOrderDetailsDOList.stream().map(PurchaseOrderDetailsDO::getMaterialCode).collect(Collectors.toSet())));
            Map<String, String> materialMap = materialDOList.stream().collect(
                    Collectors.toMap(MaterialDO::getCode, MaterialDO::getName, (existing, replacement) -> replacement));
            List<PurchaseOrderDetailsVO> purchaseOrderDetailsVOList = BeanUtils.toBean(purchaseOrderDetailsDOList, PurchaseOrderDetailsVO.class);
            purchaseOrderDetailsVOList.forEach(item -> {
                     item.setManufacturerName(supplierMap.get(item.getManufacturerCode()));
                     item.setMaterialName(materialMap.get(item.getMaterialCode()));
                }
            );
            purchaseOrderVO.setDetailVOList(purchaseOrderDetailsVOList);
        }
        return purchaseOrderVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_UPDATE_SUB_TYPE, bizNo = "{{#order.id}}",
            success = PSS_ORDER_UPDATE_SUCCESS)
    public void updateOrder(PurchaseOrderUpdateBO purchaseOrderUpdateBO) {
        // 校验存在
        PurchaseOrderDO purchaseOrderDO = validateOrderExists(purchaseOrderUpdateBO.getId());
        // 更新订单
        BeanUtils.copyProperties(purchaseOrderUpdateBO, purchaseOrderDO);
        purchaseOrderMapper.updateById(purchaseOrderDO);
        // 更新物料
        purchaseDetailsMapper.delete(new QueryWrapper<PurchaseOrderDetailsDO>().eq("order_no", purchaseOrderDO.getOrderNo()));
        List<PurchaseOrderDetailsBO> purchaseDetailsBoList = purchaseOrderUpdateBO.getPurchaseDetailsBoList();
        if (CollUtil.isNotEmpty(purchaseDetailsBoList)) {
            List<PurchaseOrderDetailsDO> purchaseDetailsDoList = BeanUtils.toBean(purchaseDetailsBoList, PurchaseOrderDetailsDO.class);
            purchaseDetailsDoList.forEach(item -> {
                item.setOrderNo(purchaseOrderDO.getOrderNo());
            });
            purchaseDetailsMapper.insertBatch(purchaseDetailsDoList);

            saveMaterialRelation(purchaseDetailsBoList);
        }
        LogRecordContext.putVariable("order", purchaseOrderDO);
    }

    private void saveMaterialRelation(List<PurchaseOrderDetailsBO> purchaseDetailsBoList) {
        //保存物料属性偏好
        List<MaterialRelationDO> list = materialRelationMapper.selectList();
        // 过滤掉已存在的记录
        List<MaterialRelationDO> filteredList = new ArrayList<>();
        purchaseDetailsBoList.forEach(item -> {
            long count = list.stream().filter(l ->
                    l.getMaterialCode().equals(item.getMaterialCode())
                            && l.getBrand().equals(item.getBrand())
                            && l.getModel().equals(item.getModel())
                            && l.getSpec().equals(item.getSpec())
                            && l.getOrigin().equals(item.getOrigin())).count();
            if (count == 0){
                filteredList.add(BeanUtils.toBean(item, MaterialRelationDO.class));
            }
        });
        materialRelationMapper.insertBatch(filteredList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_ARRIVED_SUB_TYPE, bizNo = "{{#id}}",
            success = PSS_ORDER_ARRIVED_SUCCESS)
    public void arrived(Long id, String warehouseNo) {
        List<PurchaseOrderDetailsVO> purchaseOrderDetailsVOList = purchaseDetailsMapper.selectWithoutPage(new PurchaseOrderQuery().setDetailId(id));
        if (CollUtil.isNotEmpty(purchaseOrderDetailsVOList)) {
            PurchaseOrderDetailsVO purchaseOrderDetailsVO = purchaseOrderDetailsVOList.get(0);

            // 修改订单状态为入库中
            LambdaUpdateWrapper<PurchaseOrderDO> updateWrapper = new LambdaUpdateWrapper<PurchaseOrderDO>()
                    .eq(PurchaseOrderDO::getOrderNo, purchaseOrderDetailsVO.getOrderNo())
                    .set(PurchaseOrderDO::getState, PssStateEnum.IN_WAREHOUSE.getState());
            purchaseOrderMapper.update(updateWrapper);

            PurchaseDeliveryDO purchaseDeliveryDO = new PurchaseDeliveryDO();
            BeanUtils.copyProperties(purchaseOrderDetailsVO, purchaseDeliveryDO);
            String deliveryNo = noRedisDAO.generate(PssNoRedisDao.PURCHASE_DELIVERY_NO_PREFIX, purchaseOrderDetailsVO.getMaterialCode());
            purchaseDeliveryDO.setDeliveryNo(deliveryNo);
            purchaseDeliveryDO.setPurchaseOrderNo(purchaseOrderDetailsVO.getOrderNo());
            purchaseDeliveryDO.setWarehouseNo(warehouseNo);
            purchaseDeliveryDO.setState(PssStateEnum.CONFIRM.getState());
            purchaseDeliveryDO.setStoreStatus(PssStateEnum.UNCLOSED.getState());
            purchaseDeliveryDO.setProcessInstanceId(null);
            purchaseDeliveryDO.setAuditStatus(null);
            purchaseDeliveryDO.setId(null);
            // 插入到货单
            purchaseDeliveryMapper.insert(purchaseDeliveryDO);

            String materialCode = purchaseDeliveryDO.getMaterialCode();
            List<Long> userIdList = roleApi.getUserIdListByRoleName(DELIVERY_IN_WAREHOUSE_ROLE).getCheckedData();
            MaterialDO materialDO = materialMapper.selectFirstOne(MaterialDO::getCode, purchaseDeliveryDO.getMaterialCode());
            // 物料启用批次管理
            if (materialDO.getBatchEnable()){
                // 发起 到货单审批 流程
                String processInstanceId = processInstanceApi.createProcessInstance(getLoginUserId(),
                        new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PssBizTypeEnum.DELIVERY_ADD.getType())
                                .setBusinessKey(String.valueOf(purchaseDeliveryDO.getId()))).getCheckedData();
                purchaseDeliveryDO.setProcessInstanceId(processInstanceId)
                        .setAuditStatus(BpmTaskStatusEnum.RUNNING.getStatus());

                List<Long> data = processInstanceApi.getTaskAssingneeList(processInstanceId, DELIVERY_DEAL).getCheckedData();
                userIdList.addAll(data);

                // 当物料无任何可用库存，且最后一次物料领用超过三天，则释放批次序号
                updateBatchInfo(materialCode);

                // 系统生成物料批次号和批次序号
                String batchNum = noRedisDAO.generateBatchNum(purchaseDeliveryDO.getSupplierCode(), materialCode);
                int batchIndex = getBatchIndex(purchaseDeliveryDO);
                purchaseDeliveryDO.setBatchNum(batchNum).setBatchIndex(batchIndex);

                // 插入批次记录
                MaterialBatchInfoDO batchInfoDO = new MaterialBatchInfoDO()
                        .setMaterialCode(materialCode)
                        .setBatchNum(batchNum)
                        .setBatchIndex(batchIndex)
                        .setIsActive(BatchEnableEnum.NO.getState());
                materialBatchInfoMapper.insert(batchInfoDO);

                // 发起采购入库原材料证件信息录入流程
                PurchaseOrderDO purchaseOrderDO = purchaseOrderMapper.selectByOrderNo(purchaseOrderDetailsVO.getOrderNo());
                DeliveryProofDocumentSaveReqVO reqVO = new DeliveryProofDocumentSaveReqVO();
                reqVO.setDeliveryNo(purchaseDeliveryDO.getDeliveryNo());
                reqVO.setPurchaseOrderNo(purchaseDeliveryDO.getPurchaseOrderNo());
                reqVO.setOrderType(purchaseOrderDO.getOrderType());
                reqVO.setFreshType(purchaseOrderDetailsVO.getFreshType());
                reqVO.setOriginType(purchaseOrderDetailsVO.getOriginType());
                reqVO.setPigProduct(materialDO.getPigProduct());
                deliveryProofDocumentService.createDeliveryProofDocument(reqVO);
            } else {
                purchaseDeliveryDO.setPlannedQty(purchaseOrderDetailsVO.getQuantity());
                purchaseDeliveryDO.setPlannedPiecesQty(purchaseOrderDetailsVO.getPiecesQty());
                purchaseDeliveryDO.setState(PssStateEnum.READY_STORE.getState());
                purchaseDeliveryDO.setBatchNum(materialCode);
                purchaseDeliveryDO.setDeliveryDate(new Date());
            }

            // 更新到货单
            purchaseDeliveryMapper.updateById(purchaseDeliveryDO);

            // 发送站内信
            sendMessage(deliveryNo, purchaseOrderDetailsVO.getMaterialName(), userIdList);

            // 记录操作日志上下文
            LogRecordContext.putVariable("purchaseDeliveryDO", purchaseDeliveryDO);
        }
    }

    private void updateBatchInfo(String materialCode) {
        List<MaterialBatchInfoDO> batchInfoDOList = materialBatchInfoMapper.selectList(
                MaterialBatchInfoDO::getMaterialCode, materialCode,
                MaterialBatchInfoDO::getIsActive, false);

        if (CollUtil.isNotEmpty(batchInfoDOList)){
            // 批量获取所有批次库存信息
            Map<String, List<InventoryRespVO>> inventoryMap = new HashMap<>();
            for (MaterialBatchInfoDO batch : batchInfoDOList) {
                String batchNum = batch.getBatchNum();
                List<InventoryRespVO> inventoryList = inventoryService.getInventoryList(
                        new InventoryReqVO().setMaterialCode(materialCode).setBatchNum(batchNum));
                inventoryMap.put(batchNum, inventoryList);
            }

            // 统一查询出入库记录
            DateTime threeDaysAgo = DateUtil.offsetDay(new Date(), batchIndexRemainDays);
            LambdaQueryWrapperX<InboundOutboundRecordDO> queryWrapper = new LambdaQueryWrapperX<>();
            queryWrapper.eq(InboundOutboundRecordDO::getMaterialCode, materialCode)
                    .between(InboundOutboundRecordDO::getOperationTime, threeDaysAgo, LocalDateTime.now());

            List<InboundOutboundRecordDO> recordList = inboundOutboundRecordMapper.selectList(queryWrapper);

            // 收集需要更新的批次编号
            List<String> batchToUpdate = new ArrayList<>();

            for (MaterialBatchInfoDO batch : batchInfoDOList) {
                String batchNum = batch.getBatchNum();
                List<InventoryRespVO> inventoryList = inventoryMap.getOrDefault(batchNum, Collections.emptyList());
                BigDecimal totalQuantity = inventoryList.stream()
                        .map(InventoryRespVO::getQuantity)
                        .filter(Objects::nonNull)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                boolean hasNoStock = CollUtil.isNotEmpty(inventoryList) && totalQuantity.compareTo(BigDecimal.ZERO) == 0;
                boolean noRecentUsage = recordList.stream()
                        .noneMatch(r -> r.getBatchNum().equals(batchNum));

                if (hasNoStock && noRecentUsage) {
                    batchToUpdate.add(batchNum);
                }
            }

            // 批量更新
            if (!batchToUpdate.isEmpty()) {
                LambdaUpdateWrapper<MaterialBatchInfoDO> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.in(MaterialBatchInfoDO::getBatchNum, batchToUpdate)
                        .set(MaterialBatchInfoDO::getIsActive, true);
                materialBatchInfoMapper.update(updateWrapper);
            }
        }
    }

    private int getBatchIndex(PurchaseDeliveryDO purchaseDeliveryDO) {
        List<Integer> batchIndexList = materialBatchInfoMapper.getBatchIndexList(purchaseDeliveryDO.getMaterialCode());
        int batchIndex = 1;
        // 找到第一个不在列表中的整数
        while (batchIndexList.contains(batchIndex)) {
            batchIndex++;
        }
        return batchIndex;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_ORDER_TYPE, subType = PSS_ORDER_SUBMIT_SUB_TYPE, bizNo = "{{#id}}",
            success = PSS_ORDER_SUBMIT_SUCCESS)
    public void submit(Long id) {
        PurchaseOrderDO purchaseOrderDO = validateOrderExists(id);
        if (!PssStateEnum.IN_PURCHASE.getState().equals(purchaseOrderDO.getState())) {
            throw exception(PURCHASE_ORDER_SUBMIT_FAIL_STATUS_NOT_IN_PURCHASE);
        }
        // 发起 BPM 流程
        String processInstanceId = processInstanceApi.createProcessInstance(getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PssBizTypeEnum.ORDER_ADD.getType())
                        .setBusinessKey(String.valueOf(purchaseOrderDO.getId()))).getCheckedData();

        // 将工作流的编号，更新到采购订单中
        PurchaseOrderDO orderDo = new PurchaseOrderDO()
                .setId(purchaseOrderDO.getId())
                .setAuditStatus(BpmTaskStatusEnum.RUNNING.getStatus())
                .setProcessInstanceId(processInstanceId)
                .setState(PssStateEnum.IN_PURCHASE.getState());
        purchaseOrderMapper.updateById(orderDo);

        // 记录操作日志上下文
        LogRecordContext.putVariable("orderNo", purchaseOrderDO.getOrderNo());
    }

    @Override
    public Map<String, Long> getApproveStatistics() {
        List<PurchaseOrderDO> list = purchaseOrderMapper.selectList();
        long pending = list.stream().filter(item -> item.getAuditStatus().equals(BpmTaskStatusEnum.RUNNING.getStatus())
                || item.getAuditStatus().equals(BpmTaskStatusEnum.NOT_START.getStatus())).count();
        long reviewed = list.stream().filter(item -> item.getAuditStatus().equals(BpmTaskStatusEnum.APPROVE.getStatus())
                || item.getAuditStatus().equals(BpmTaskStatusEnum.REJECT.getStatus())).count();
        Map<String, Long> map = new HashMap<>(3);
        map.put("pending", pending);
        map.put("reviewed", reviewed);
        map.put("total", (long) list.size());
        return map;
    }

    @Override
    public List<PurchasePlanRespVO> getPurchasePlanList(PurchasePlanReqVO reqVO) {
        // 获取每日商品销量数据 (从当前日期到endDate)
        String currentDate = DateUtil.format(DateUtil.date(), DatePattern.NORM_DATE_PATTERN);
        String beginDate = reqVO.getBeginDate();
        String endDate = reqVO.getEndDate();
        List<ForecastDailyProductSalesDto> dailyProductSalesList = forecastSalesPlanApi.getDailyProductSalesList(currentDate, endDate).getCheckedData();
        // 获取商品转换配置
        List<MaterialConvertConfigRespVO> convertConfigRespVOList = materialConvertConfigMapper.selectWithoutPage(new MaterialConvertConfigPageReqVO());
        Map<String, String> finalMaterialMap = convertConfigRespVOList.stream()
                .collect(Collectors.toMap(
                        MaterialConvertConfigRespVO::getFinalMaterialCode,
                        MaterialConvertConfigRespVO::getFinalMaterialName,
                        (existing, replacement) -> existing
                ));
        for (ForecastDailyProductSalesDto forecastDailyProductSalesDto : dailyProductSalesList) {
            // 校验转换参数是否存在
            if (!finalMaterialMap.containsKey(forecastDailyProductSalesDto.getItemCode())){
                throw exception(MATERIAL_CONFIG_NOT_EXISTS, forecastDailyProductSalesDto.getItemName());
            }
        }

        // 按成品编码和原料编码分组，获取转换参数，成品编码和原料编码可一对多，若原料编码相同则取最大转换系数那条
        Map<String, Map<String, BigDecimal>> finalToRawConvertMap = convertConfigRespVOList.stream()
                .collect(Collectors.groupingBy(MaterialConvertConfigRespVO::getFinalMaterialCode,
                        Collectors.toMap(
                                MaterialConvertConfigRespVO::getRawMaterialCode,
                                MaterialConvertConfigRespVO::getRawFinalConvertCoefficient,
                                (existing, replacement) -> existing.compareTo(replacement) >= 0 ? existing : replacement
                        )));

        // 将商品转换为物料，计算采购数量
        // 先将销量数据按商品编码分组并汇总数量 (使用beginDate到endDate范围的数据，通过流过滤获取)
        LocalDate beginLocalDate = LocalDate.parse(beginDate);
        LocalDate endLocalDate = LocalDate.parse(endDate);
        Map<String, BigDecimal> productTotalSales = dailyProductSalesList.stream()
                .filter(sales -> !sales.getForecastDate().isBefore(beginLocalDate) && !sales.getForecastDate().isAfter(endLocalDate))
                .collect(Collectors.groupingBy(
                        ForecastDailyProductSalesDto::getItemCode,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                ForecastDailyProductSalesDto::getForecastDailyItemTotal,
                                BigDecimal::add
                        )
                ));

        // 存储结果
        List<PurchasePlanRespVO> result = new ArrayList<>();

        // 获取物料基础信息
        List<MaterialDO> materialList = materialMapper.selectList();
        Map<String, String> materialMap = materialList.stream().collect(Collectors.toMap(MaterialDO::getCode, MaterialDO::getName));
        Map<String, String> unitMap = materialList.stream().collect(Collectors.toMap(MaterialDO::getCode, MaterialDO::getUnitName));

        // 获取物料库存
        List<InventoryDO> inventoryList = inventoryMapper.selectList();
        Map<String, BigDecimal> inventoryMap = inventoryList.stream()
                .collect(Collectors.groupingBy(InventoryDO::getMaterialCode,
                        Collectors.reducing(BigDecimal.ZERO, InventoryDO::getQuantity, BigDecimal::add)));

        // 获取库存红黄线设置
        List<InventoryLineSettingDO> settingDOList = inventoryLineSettingMapper.selectList();
        Map<String, InventoryLineSettingDO> settingMap = settingDOList.stream()
                .collect(Collectors.toMap(InventoryLineSettingDO::getMaterialCode, s -> s));

        // 按原料编码分组的需求量
        Map<String, BigDecimal> rawMaterialTotalDemandMap = new HashMap<>();

        // 遍历每个商品的总销量，计算对应的原料需求
        for (Map.Entry<String, BigDecimal> entry : productTotalSales.entrySet()) {
            String finalMaterialCode = entry.getKey();
            BigDecimal totalSales = entry.getValue();

            // 获取该成品对应的所有原料及转换系数
            Map<String, BigDecimal> rawMaterialMap = finalToRawConvertMap.get(finalMaterialCode);
            if (rawMaterialMap != null) {
                for (Map.Entry<String, BigDecimal> rawEntry : rawMaterialMap.entrySet()) {
                    String rawMaterialCode = rawEntry.getKey();
                    BigDecimal convertCoefficient = rawEntry.getValue();

                    // 计算原料需求量 = 成品销量 * 转换系数
                    BigDecimal rawMaterialDemand = totalSales.multiply(convertCoefficient);

                    // 累加相同原料的需求量
                    rawMaterialTotalDemandMap.merge(rawMaterialCode, rawMaterialDemand, BigDecimal::add);
                }
            }
        }

        // 构建最终结果
        for (Map.Entry<String, BigDecimal> entry : rawMaterialTotalDemandMap.entrySet()) {
            String rawMaterialCode = entry.getKey();
            BigDecimal totalDemandQuantity = entry.getValue();

            // 获取当前库存数量
            BigDecimal inventoryQuantity = inventoryMap.getOrDefault(rawMaterialCode, BigDecimal.ZERO);

            // 计算计划采购量 = 周期内总需求量 - 当前库存数量
            BigDecimal totalPurchasePlanQuantity = totalDemandQuantity.subtract(inventoryQuantity);
            if (totalPurchasePlanQuantity.compareTo(BigDecimal.ZERO) < 0) {
                totalPurchasePlanQuantity = BigDecimal.ZERO;
            }

            // 获取红黄线设置
            InventoryLineSettingDO setting = settingMap.get(rawMaterialCode);
            Integer yellowLine = setting != null ? setting.getYellowLine() : 0;
            Integer redLine = setting != null ? setting.getRedLine() : 0;

            // 计算库存可用天数 (使用从当前日期开始的销售数据)
            int inventoryAvailableDays = calculateAvailableDays(rawMaterialCode, inventoryQuantity, dailyProductSalesList, finalToRawConvertMap);

            // 构造结果对象
            PurchasePlanRespVO respVO = new PurchasePlanRespVO();
            respVO.setMaterialCode(rawMaterialCode);
            respVO.setMaterialName(materialMap.getOrDefault(rawMaterialCode, rawMaterialCode));
            respVO.setInventoryQuantity(inventoryQuantity);
            respVO.setUnitName(unitMap.getOrDefault(rawMaterialCode, "Kg"));
            respVO.setInventoryAvailableDays(inventoryAvailableDays);
            respVO.setYellowLine(yellowLine);
            respVO.setRedLine(redLine);
            respVO.setTotalDemandQuantity(totalDemandQuantity);
            respVO.setTotalPurchasePlanQuantity(totalPurchasePlanQuantity);
            result.add(respVO);
        }
        if (StringUtils.isNotEmpty(reqVO.getMaterialCode())){
            result = result.stream().filter(respVO -> StringUtils.contains(respVO.getMaterialCode(), reqVO.getMaterialCode()))
                    .sorted(Comparator.comparing(PurchasePlanRespVO::getMaterialCode))
                    .toList();
        }
        if (StringUtils.isNotEmpty(reqVO.getMaterialName())){
            result = result.stream().filter(respVO -> StringUtils.contains(respVO.getMaterialName(), reqVO.getMaterialName()))
                    .sorted(Comparator.comparing(PurchasePlanRespVO::getMaterialCode))
                    .toList();
        }
        return result.stream().sorted(Comparator.comparing(PurchasePlanRespVO::getMaterialCode)).toList();
    }

    /**
     * 计算库存可用天数
     *
     * @param materialCode 物料编码
     * @param currentInventory 当前库存
     * @param dailySalesList 每日销售数据
     * @param convertMap 转换系数映射
     * @return 可用天数
     */
    private int calculateAvailableDays(String materialCode, BigDecimal currentInventory,
                                       List<ForecastDailyProductSalesDto> dailySalesList,
                                       Map<String, Map<String, BigDecimal>> convertMap) {
        if (currentInventory.compareTo(BigDecimal.ZERO) <= 0) {
            return 0;
        }

        // 按日期分组的每日需求 (从当前日期开始计算)
        Map<LocalDate, BigDecimal> dailyDemandMap = new HashMap<>();
        LocalDate currentDate = LocalDate.now();

        // 计算每日原料需求
        for (ForecastDailyProductSalesDto salesDto : dailySalesList) {
            String finalMaterialCode = salesDto.getItemCode();
            Map<String, BigDecimal> rawMaterialMap = convertMap.get(finalMaterialCode);

            if (rawMaterialMap != null && rawMaterialMap.containsKey(materialCode)) {
                BigDecimal convertCoefficient = rawMaterialMap.get(materialCode);
                BigDecimal dailyDemand = salesDto.getForecastDailyItemTotal().multiply(convertCoefficient);

                // 累加到对应日期的需求量
                dailyDemandMap.merge(salesDto.getForecastDate(), dailyDemand, BigDecimal::add);
            }
        }

        BigDecimal remainingInventory = currentInventory;
        int availableDays = 0;

        // 从当前日期开始逐日扣除需求量
        LocalDate date = currentDate;
        while (!date.isAfter(dailySalesList.get(dailySalesList.size() - 1).getForecastDate())) {
            BigDecimal dailyDemand = dailyDemandMap.getOrDefault(date, BigDecimal.ZERO);
            if (remainingInventory.compareTo(dailyDemand) >= 0) {
                remainingInventory = remainingInventory.subtract(dailyDemand);
                availableDays++;
                date = date.plusDays(1);
            } else {
                // 不足一天，舍去
                break;
            }
        }

        return availableDays;
    }

    private void sendMessage(String deliveryNo, String materialName, List<Long> userIdList) {
        // 1、构造消息
        Map<String, Object> msgMap = new HashMap<>(2);
        msgMap.put("deliveryNo", deliveryNo);
        msgMap.put("materialName", materialName);
        // 2、发送站内信
        for (Long userId : userIdList) {
            notifyMessageSendApi.sendSingleMessageToAdmin(
                    new NotifySendSingleToUserReqDTO()
                            .setUserId(userId)
                            .setTemplateCode(MessageTemplateConstants.SMS_PURCHASE_DELIVERY)
                            .setTemplateParams(msgMap)).checkError();
        }
    }

    private PurchaseOrderDO validateOrderExists(Long id) {
        PurchaseOrderDO purchaseOrderDO = purchaseOrderMapper.selectById(id);
        if (purchaseOrderDO == null) {
            throw exception(PURCHASE_ORDER_NOT_EXISTS);
        }
        return purchaseOrderDO;
    }
}
