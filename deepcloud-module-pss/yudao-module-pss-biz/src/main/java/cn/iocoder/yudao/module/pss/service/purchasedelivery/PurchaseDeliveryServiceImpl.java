package cn.iocoder.yudao.module.pss.service.purchasedelivery;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCancelReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskApproveReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskPageReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.*;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.PurchaseOrderDetailsVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryproofdocument.DeliveryProofDocumentDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordMapper;
import cn.iocoder.yudao.module.pss.dal.dataobject.inoutconfig.InOutConfigDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo.MaterialBatchInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchasedelivery.PurchaseDeliveryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorder.PurchaseOrderDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.supplier.SupplierDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryproofdocument.DeliveryProofDocumentMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inoutconfig.InOutConfigMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialbatchinfo.MaterialBatchInfoMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.purchasedelivery.PurchaseDeliveryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.weightdetails.WeightDetailsMapper;
import cn.iocoder.yudao.module.pss.dto.PurchaseDeliveryUpdateDTO;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import cn.iocoder.yudao.module.pss.enums.InboundConfigEnum;
import cn.iocoder.yudao.module.pss.enums.PssBizTypeEnum;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.inboundoutboundrecord.InboundOutboundRecordService;
import cn.iocoder.yudao.module.pss.utils.BigDecimalUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
public class PurchaseDeliveryServiceImpl implements PurchaseDeliveryService {

    @Resource
    private PurchaseDeliveryMapper purchaseDeliveryMapper;

    @Resource
    private WeightDetailsMapper weightDetailsMapper;

    @Resource
    private InboundOutboundRecordService inboundOutboundRecordService;

    @Resource
    private InboundOutboundRecordMapper inboundOutboundRecordMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private MaterialBatchInfoMapper materialBatchInfoMapper;

    @Resource
    private DeliveryProofDocumentMapper deliveryProofDocumentMapper;

    @Resource
    private InOutConfigMapper inOutConfigMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_DELIVERY_TYPE, subType = PSS_DELIVERY_DEAL_SUB_TYPE, bizNo = "{{#deliveryDO.id}}",
            success = PSS_DELIVERY_DEAL_SUCCESS)
    public void deal(PurchaseDeliveryUpdateDTO purchaseDeliveryUpdateDTO) {
        PurchaseDeliveryDO deliveryDO = validateExistsByProcessInstanceId(purchaseDeliveryUpdateDTO.getProcessInstanceId());
        if (purchaseDeliveryUpdateDTO.getDeliveryDate() != null) {
            deliveryDO.setDeliveryDate(purchaseDeliveryUpdateDTO.getDeliveryDate());
        }
        if (purchaseDeliveryUpdateDTO.getBrand() != null) {
            deliveryDO.setBrand(purchaseDeliveryUpdateDTO.getBrand());
        }
        if (purchaseDeliveryUpdateDTO.getModel() != null) {
            deliveryDO.setModel(purchaseDeliveryUpdateDTO.getModel());
        }
        if (purchaseDeliveryUpdateDTO.getSpec() != null) {
            deliveryDO.setSpec(purchaseDeliveryUpdateDTO.getSpec());
        }
        if (purchaseDeliveryUpdateDTO.getOrigin() != null) {
            deliveryDO.setOrigin(purchaseDeliveryUpdateDTO.getOrigin());
        }
        if (purchaseDeliveryUpdateDTO.getPlannedQty() != null) {
            deliveryDO.setPlannedQty(purchaseDeliveryUpdateDTO.getPlannedQty());
        }
        if (purchaseDeliveryUpdateDTO.getPlannedPiecesQty() != null) {
            deliveryDO.setPlannedPiecesQty(purchaseDeliveryUpdateDTO.getPlannedPiecesQty());
        }
        if (purchaseDeliveryUpdateDTO.getWarehouseNo() != null) {
            deliveryDO.setWarehouseNo(purchaseDeliveryUpdateDTO.getWarehouseNo());
        }
        if (purchaseDeliveryUpdateDTO.getMemo() != null) {
            deliveryDO.setMemo(purchaseDeliveryUpdateDTO.getMemo());
        }
        deliveryDO.setState(PssStateEnum.READY_STORE.getState());
        purchaseDeliveryMapper.updateById(deliveryDO);
        // 记录操作日志上下文
        LogRecordContext.putVariable("deliveryDO", deliveryDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_DELIVERY_TYPE, subType = PSS_DELIVERY_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = PSS_DELIVERY_DELETE_SUCCESS)
    public void delete(Long id) {
        PurchaseDeliveryDO purchaseDeliveryDO = validatePurchaseDeliveryExists(id);
        PurchaseDeliveryVO deliveryDetails = this.getDeliveryDetails(id);
        if (!deliveryDetails.getDeleteButtonFlag()){
            throw exception(PURCHASE_DELIVERY_DELETE_DISABLED);
        }
        purchaseDeliveryMapper.deleteById(id);
        if (StringUtils.isNotEmpty(purchaseDeliveryDO.getProcessInstanceId())) {
            // 取消工作流
            processInstanceApi.cancelProcessInstanceByStartUser(getLoginUserId(), new BpmProcessInstanceCancelReqDTO()
                    .setId(purchaseDeliveryDO.getProcessInstanceId())
                    .setReason(DELIVERY_DELETE));
        }

        if (StringUtils.isNotEmpty(purchaseDeliveryDO.getBatchNum())) {
            // 删除物料批次记录
            materialBatchInfoMapper.delete(MaterialBatchInfoDO::getBatchNum, purchaseDeliveryDO.getBatchNum());

            // 删除采购入库原材料证件信息录入流程
            deliveryProofDocumentMapper.delete(DeliveryProofDocumentDO::getDeliveryNo, purchaseDeliveryDO.getDeliveryNo());
        }
        // 记录操作日志上下文
        LogRecordContext.putVariable("deliveryNo", purchaseDeliveryDO.getDeliveryNo());
    }

    @Override
    public PurchaseDeliveryVO getDeliveryDetails(Long id) {
        List<PurchaseDeliveryVO> result = this.selectWithoutPage(new PurchaseDeliveryQuery().setId(id));
        if (CollUtil.isEmpty(result)) {
            return null;
        }
        return result.get(0);
    }

    @Override
    public PageResult<PurchaseDeliveryVO> selectPage(PurchaseDeliveryQuery query) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<PurchaseOrderDetailsVO> page = new Page<>(query.getPageNo(), query.getPageSize());

        // 执行分页查询
        IPage<PurchaseDeliveryVO> result = purchaseDeliveryMapper.selectPage(page, query);

        // 获取待办任务
        List<String> processInstanceIdList = new ArrayList<>();
        BpmTaskPageReqDTO pageReqDTO = new BpmTaskPageReqDTO();
        pageReqDTO.setProcessDefinitionKey(PssBizTypeEnum.DELIVERY_ADD.getType());
        pageReqDTO.setName(DELIVERY_DEAL);
        CommonResult<List<String>> taskTodoPage = processInstanceApi.getTaskTodoPage(getLoginUserId(), pageReqDTO);
        if (taskTodoPage.isSuccess()) {
            processInstanceIdList = taskTodoPage.getCheckedData();
        }
        List<String> finalProcessInstanceIdList = processInstanceIdList;
        List<PurchaseDeliveryVO> list = result.getRecords();
        list.forEach(item -> {
            item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
            item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
            item.setStateName(PssStateEnum.getByState(item.getState()));
            item.setStoreStatusName(PssStateEnum.getByState(item.getStoreStatus()));
            if (item.getAuditStatus() != null){
                item.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(item.getAuditStatus()).getName());
            }
            item.setDealButtonFlag(finalProcessInstanceIdList.contains(item.getProcessInstanceId()));
            if (!BpmTaskStatusEnum.RUNNING.getStatus().equals(item.getAuditStatus()) ||
                    BigDecimalUtils.isMoreThanZero(item.getActualQty()) ||
                    BigDecimalUtils.isMoreThanZero(item.getActualPiecesQty())) {
                item.setRecallButtonFlag(Boolean.FALSE);
            } else {
                item.setRecallButtonFlag(Boolean.TRUE);
            }
            // 启用批次管理，待确认状态可删
            // 未启用批次管理，可入库，未完结，无称重数据可删
            if ((item.getBatchEnable() && PssStateEnum.CONFIRM.getState().equals(item.getState()))
                    || (!item.getBatchEnable() && PssStateEnum.READY_STORE.getState().equals(item.getState())
                    && PssStateEnum.UNCLOSED.getState().equals(item.getStoreStatus()) && !BigDecimalUtils.isMoreThanZero(item.getActualQty()))){
                item.setDeleteButtonFlag(Boolean.TRUE);
            }else {
                item.setDeleteButtonFlag(Boolean.FALSE);
            }
        });

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<PurchaseDeliveryVO> selectWithoutPage(PurchaseDeliveryQuery query) {
        List<PurchaseDeliveryVO> list = purchaseDeliveryMapper.selectWithoutPage(query);
        list.forEach(item -> {
            item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
            item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
            item.setStateName(PssStateEnum.getByState(item.getState()));
            item.setStoreStatusName(PssStateEnum.getByState(item.getStoreStatus()));
            if (item.getAuditStatus() != null){
                item.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(item.getAuditStatus()).getName());
            }
            // 启用批次管理，待确认状态可删
            // 未启用批次管理，可入库，未完结，无称重数据可删
            if ((item.getBatchEnable() && PssStateEnum.CONFIRM.getState().equals(item.getState()))
                   || (!item.getBatchEnable() && PssStateEnum.READY_STORE.getState().equals(item.getState())
                    && PssStateEnum.UNCLOSED.getState().equals(item.getStoreStatus()) && !BigDecimalUtils.isMoreThanZero(item.getActualQty()))){
                item.setDeleteButtonFlag(Boolean.TRUE);
            }else {
                item.setDeleteButtonFlag(Boolean.FALSE);
            }
        });
        return list;
    }

    @Override
    public List<PurchaseDeliveryScaleVO> queryByWarehouse(String warehouseNo) {
        MPJLambdaWrapperX<PurchaseDeliveryDO> wrapper = new MPJLambdaWrapperX<>();
        wrapper.leftJoin(MaterialDO.class, MaterialDO::getCode, PurchaseDeliveryDO::getMaterialCode)
                .leftJoin(DeliveryProofDocumentDO.class, DeliveryProofDocumentDO::getDeliveryNo, PurchaseDeliveryDO::getDeliveryNo)
                .leftJoin(PurchaseOrderDO.class, PurchaseOrderDO::getOrderNo, PurchaseDeliveryDO::getPurchaseOrderNo)
                .leftJoin(SupplierDO.class, SupplierDO::getCode, PurchaseOrderDO::getSupplierCode)
                .eq(PurchaseDeliveryDO::getWarehouseNo, warehouseNo)
                .eq(PurchaseDeliveryDO::getState, PssStateEnum.READY_STORE.getState())
                .eq(PurchaseDeliveryDO::getStoreStatus, PssStateEnum.UNCLOSED.getState())
                .orderByAsc(PurchaseDeliveryDO::getCreateTime)
                .selectAll(PurchaseDeliveryDO.class)
                .selectAs(MaterialDO::getAlias, PurchaseDeliveryScaleRespVO::getMaterialName)
                .selectAs(MaterialDO::getUnitName, PurchaseDeliveryScaleRespVO::getUnitName)
                .selectAs(MaterialDO::getPiecesUnitName, PurchaseDeliveryScaleRespVO::getPiecesUnitName)
                .selectAs(MaterialDO::getBatchEnable, PurchaseDeliveryScaleRespVO::getBatchEnable)
                .selectAs(SupplierDO::getCode, PurchaseDeliveryScaleRespVO::getSupplierCode)
                .selectAs(SupplierDO::getName, PurchaseDeliveryScaleRespVO::getSupplierName)
                .selectAs(SupplierDO::getInboundConfig, PurchaseDeliveryScaleRespVO::getInboundConfig)
                .selectAs(DeliveryProofDocumentDO::getAuditStatus, PurchaseDeliveryScaleRespVO::getAuditStatus)
                .selectAs(PurchaseDeliveryDO::getDeliveryNo, PurchaseDeliveryScaleRespVO::getDeliveryNo);

        // 执行查询获取所有基础数据
        List<PurchaseDeliveryScaleRespVO> result = purchaseDeliveryMapper.selectJoinList(PurchaseDeliveryScaleRespVO.class, wrapper);

        // 使用 stream 流进行业务逻辑过滤
        List<PurchaseDeliveryScaleVO> rows = result.stream()
                .filter(item -> {
                    if (Boolean.FALSE.equals(item.getBatchEnable())) {
                        return true;
                    } else {
                        String inboundConfig = item.getInboundConfig();
                        Integer auditStatus = item.getAuditStatus();

                        if (StringUtils.isEmpty(inboundConfig)){
                            return false;
                        }
                        if (InboundConfigEnum.INBOUND_BEFORE_APPROVE.getState().equals(inboundConfig)){
                            return true;
                        }
                        return InboundConfigEnum.INBOUND_AFTER_APPROVE.getState().equals(inboundConfig)
                                && BpmTaskStatusEnum.APPROVE.getStatus().equals(auditStatus);

                    }
                })
                .map(vo -> BeanUtils.toBean(vo, PurchaseDeliveryScaleVO.class))
                .toList();

        // 设置 weightList（保持不变）
        rows.forEach(row -> {
            LambdaQueryWrapperX<WeightDetailsDO> wrapperX = new LambdaQueryWrapperX<>();
            wrapperX.eq(WeightDetailsDO::getSourceNo, row.getDeliveryNo());
            List<WeightDetailsDO> weightDetails = weightDetailsMapper.selectList(wrapperX);
            row.setWeightList(BeanUtils.toBean(weightDetails, WeightDetailsScaleVO.class));
        });

        return rows;
    }

    private PurchaseDeliveryDO validatePurchaseDeliveryExists(Long id) {
        PurchaseDeliveryDO purchaseDeliveryDO = purchaseDeliveryMapper.selectById(id);
        if (purchaseDeliveryDO == null) {
            throw exception(PURCHASE_DELIVERY_NOT_EXISTS);
        }
        return purchaseDeliveryDO;
    }

    private PurchaseDeliveryDO validateExistsByProcessInstanceId(String processInstanceId) {
        Map<String, Object> map = new HashMap<>();
        map.put("process_instance_id", processInstanceId);
        List<PurchaseDeliveryDO> list = purchaseDeliveryMapper.selectByMap(map);
        if (CollUtil.isEmpty(list)) {
            throw exception(PURCHASE_DELIVERY_NOT_EXISTS);
        }
        return list.get(0);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void commitDeliveryWeight(DeliveryScaleBO data) {
        BigDecimal quantity = data.totalWeight();
        BigDecimal piecesQty = data.totalPieces();

        //更新采购到货单
        PurchaseDeliveryDO purchaseDelivery = purchaseDeliveryMapper.selectFirstOne(PurchaseDeliveryDO::getDeliveryNo
                , data.getDeliveryNo());
        BigDecimal actualQty = purchaseDelivery.getActualQty();
        purchaseDelivery.setActualQty(purchaseDelivery.getActualQty().add(quantity));
        purchaseDelivery.setActualPiecesQty(purchaseDelivery.getActualPiecesQty().add(piecesQty));
        purchaseDelivery.setStoreStatus(data.getCompleted() ? PssStateEnum.CLOSED.getState() :
                PssStateEnum.UNCLOSED.getState());

        //入库
        InboundOutboundRecordDO inboundOutboundRecordDO = new InboundOutboundRecordDO(0L, data.getMaterialCode(),
                purchaseDelivery.getBatchNum(), purchaseDelivery.getWarehouseNo(), quantity, piecesQty,
                InboundBusinessTypeEnum.PURCHASE_DELIVERY.getState(), purchaseDelivery.getDeliveryNo(), "采购到货入库",
                LocalDateTime.now(), 0,
                data.getOperatorIds(),
                data.getScaleCodes()
        );

        //查询入库即出库设置
        InOutConfigDO inOutConfigDO = inOutConfigMapper.selectOne(InOutConfigDO::getMaterialCode, data.getMaterialCode());
        if (inOutConfigDO != null){
            //出库
            InboundOutboundRecordDO outboundRecordDO = new InboundOutboundRecordDO(0L, data.getMaterialCode(),
                    purchaseDelivery.getBatchNum(), purchaseDelivery.getWarehouseNo(), quantity.negate(), piecesQty.negate(),
                    InboundBusinessTypeEnum.PRODUCTION_REQUISITION.getState(), purchaseDelivery.getDeliveryNo(), "生产领料出库",
                    LocalDateTime.now(), 0,
                    data.getOperatorIds(),
                    data.getScaleCodes()
            );
            inboundOutboundRecordMapper.insertBatch(List.of(inboundOutboundRecordDO, outboundRecordDO));
        }else {
            inboundOutboundRecordService.doInboundOutbound(inboundOutboundRecordDO);
        }

        //增加称重明细记录
        data.getCurrentWeightList().forEach(weightDetails -> {
            WeightDetailsDO weightDetailsDO =
                    BeanUtils.toBean(weightDetails, WeightDetailsDO.class).setSourceNo(data.getDeliveryNo());
            weightDetailsMapper.insert(weightDetailsDO);
        });

        if (StringUtils.isNotEmpty(purchaseDelivery.getProcessInstanceId()) && BigDecimal.ZERO.compareTo(actualQty) == 0) {
            // 自动通过秤入库的任务
            CommonResult<Boolean> result = processInstanceApi.approveTask(getLoginUserId(), new BpmTaskApproveReqDTO().setId(purchaseDelivery.getProcessInstanceId()).setName(DELIVERY_IN_WAREHOUSE));
            if (!result.isSuccess()) {
                throw exception(PURCHASE_APPROVE_TASK_FAILED);
            }
            purchaseDelivery.setAuditStatus(BpmTaskStatusEnum.APPROVE.getStatus());
        }
        purchaseDeliveryMapper.updateById(purchaseDelivery);
    }

    @Override
    public Map<String, Long> getStoreStatusStatistics() {
        List<PurchaseDeliveryDO> list = purchaseDeliveryMapper.selectList();
        long unclosed = list.stream().filter(item -> item.getStoreStatus().equals(PssStateEnum.UNCLOSED.getState())).count();
        long closed = list.stream().filter(item -> item.getStoreStatus().equals(PssStateEnum.CLOSED.getState())).count();
        Map<String, Long> map = new HashMap<>(3);
        map.put("unclosed", unclosed);
        map.put("closed", closed);
        map.put("total", (long) list.size());
        return map;
    }
}
