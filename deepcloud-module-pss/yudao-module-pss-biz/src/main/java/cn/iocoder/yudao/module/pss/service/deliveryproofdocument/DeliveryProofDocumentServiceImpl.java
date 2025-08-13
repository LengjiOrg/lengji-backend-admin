package cn.iocoder.yudao.module.pss.service.deliveryproofdocument;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskPageReqDTO;
import cn.iocoder.yudao.module.bpm.enums.task.BpmTaskStatusEnum;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierDetailsVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryproofdocument.DeliveryProofDocumentDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryproofdocument.DeliveryProofDocumentMapper;
import cn.iocoder.yudao.module.pss.enums.*;
import cn.iocoder.yudao.module.system.api.dict.DictDataApi;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DELIVERY_PROOF_DOCUMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.*;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 到货单证件信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class DeliveryProofDocumentServiceImpl implements DeliveryProofDocumentService {

    @Resource
    private DeliveryProofDocumentMapper deliveryProofDocumentMapper;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createDeliveryProofDocument(DeliveryProofDocumentSaveReqVO createReqVO) {
        DeliveryProofDocumentDO deliveryProofDocument = BeanUtils.toBean(createReqVO, DeliveryProofDocumentDO.class);
        deliveryProofDocument.setStatus(PssStateEnum.ENTERING.getState());
        deliveryProofDocument.setAuditStatus(BpmTaskStatusEnum.NOT_START.getStatus());

        // 创建的时候 根据订单类型 获取证件类型
        String value = getValue(createReqVO);
        DictFrameworkUtils.clearCache();
        String proofAttachment = DictFrameworkUtils.parseDictDataLabel(DELIVERY_PROOF_DOCUMENT, value);
        if (proofAttachment != null){
            deliveryProofDocument.setProofAttachment(proofAttachment);
        }
        deliveryProofDocumentMapper.insert(deliveryProofDocument);

        return deliveryProofDocument.getId();
    }

    @NotNull
    private static String getValue(DeliveryProofDocumentSaveReqVO createReqVO) {
        String orderType = createReqVO.getOrderType();
        String freshType = createReqVO.getFreshType();
        String originType = createReqVO.getOriginType();
        String pigProduct = createReqVO.getPigProduct() ? "1" : "0";
        String value;
        if (PurchaseOrderTypeEnum.PRIMARY_PURCHASE.getState().equals(orderType)){
            value = orderType + freshType + originType;
            if (FreshTypeEnum.FROZEN.getState().equals(freshType) &&
                    (OriginTypeEnum.DOMESTIC.getState().equals(originType) || OriginTypeEnum.OTHER_FROZEN.getState().equals(originType))) {
                value = orderType + freshType + originType + pigProduct;
            }
        }else {
            value = orderType + originType;
        }
        return value;
    }

    @Override
    public void updateDeliveryProofDocument(DeliveryProofDocumentSaveReqVO updateReqVO) {
        // 校验存在
        validateDeliveryProofDocumentExists(updateReqVO.getId());
        // 更新
        DeliveryProofDocumentDO updateObj = BeanUtils.toBean(updateReqVO, DeliveryProofDocumentDO.class);
        updateObj.setStatus(PssStateEnum.ENTERED.getState());
        deliveryProofDocumentMapper.updateById(updateObj);
    }

    @Override
    public void updateProofDocumentStatus(Integer id, Integer status) {
        validateDeliveryProofDocumentExists(id);
        DeliveryProofDocumentDO deliveryProofDocumentDO = new DeliveryProofDocumentDO().setId(id).setAuditStatus(status);
        if (BpmTaskStatusEnum.REJECT.getStatus().equals(status)){
            deliveryProofDocumentDO.setStatus(PssStateEnum.MODIFY.getState());
        }
        deliveryProofDocumentMapper.updateById(deliveryProofDocumentDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submit(Integer id) {
        DeliveryProofDocumentDO deliveryProofDocumentDO = validateDeliveryProofDocumentExists(id);
        // 发起 BPM 流程
        String processInstanceId = processInstanceApi.createProcessInstance(getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PssBizTypeEnum.DELIVERY_PROOF.getType())
                        .setBusinessKey(String.valueOf(deliveryProofDocumentDO.getId()))).getCheckedData();

        // 将工作流的编号，更新到原材料证件信息中
        String instanceId = deliveryProofDocumentDO.getProcessInstanceId();
        DeliveryProofDocumentDO proofDocumentDO = new DeliveryProofDocumentDO()
                .setId(deliveryProofDocumentDO.getId())
                .setAuditStatus(BpmTaskStatusEnum.RUNNING.getStatus())
                .setProcessInstanceId(processInstanceId)
                .setStatus(PssStateEnum.ENTERED.getState());
        if (BpmTaskStatusEnum.REJECT.getStatus().equals(deliveryProofDocumentDO.getAuditStatus())) {
            // 如果是驳回状态，则需要将工作流编号存入历史编号中
            String originInstanceId = deliveryProofDocumentDO.getOriginProcessInstanceId();
            if (StringUtils.isEmpty(originInstanceId)){
                proofDocumentDO.setOriginProcessInstanceId(instanceId);
            }else {
                proofDocumentDO.setOriginProcessInstanceId(originInstanceId + "," + instanceId);
            }
        }
        deliveryProofDocumentMapper.updateById(proofDocumentDO);
    }

    @Override
    public void deleteDeliveryProofDocument(Integer id) {
        // 校验存在
        validateDeliveryProofDocumentExists(id);
        // 删除
        deliveryProofDocumentMapper.deleteById(id);
    }

    private DeliveryProofDocumentDO validateDeliveryProofDocumentExists(Integer id) {
        DeliveryProofDocumentDO deliveryProofDocumentDO = deliveryProofDocumentMapper.selectById(id);
        if (deliveryProofDocumentDO == null) {
            throw exception(DELIVERY_PROOF_DOCUMENT_NOT_EXISTS);
        }
        return deliveryProofDocumentDO;
    }

    @SneakyThrows
    @Override
    public DeliveryProofDocumentRespVO getDeliveryProofDocument(Integer id) {
        PageResult<DeliveryProofDocumentRespVO> result = this.selectPage(new DeliveryProofDocumentPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        return result.getList().get(0);

    }

    @Override
    public PageResult<DeliveryProofDocumentRespVO> selectPage(DeliveryProofDocumentPageReqVO pageReqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<SupplierDetailsVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());

        // 执行分页查询
        IPage<DeliveryProofDocumentRespVO> result = deliveryProofDocumentMapper.selectPage(page, pageReqVO);
        List<DeliveryProofDocumentRespVO> records = result.getRecords();
        if (CollUtil.isNotEmpty(records)){
            // 获取待办任务
            List<String> processInstanceIdList = new ArrayList<>();
            BpmTaskPageReqDTO pageReqDTO = new BpmTaskPageReqDTO();
            pageReqDTO.setProcessDefinitionKey(PssBizTypeEnum.DELIVERY_PROOF.getType());
            CommonResult<List<String>> taskTodoPage = processInstanceApi.getTaskTodoPage(getLoginUserId(), pageReqDTO);
            if (taskTodoPage.isSuccess()) {
                processInstanceIdList = taskTodoPage.getCheckedData();
            }
            List<String> finalProcessInstanceIdList = processInstanceIdList;

            // 获取工作流发起人
            List<Long> userIdList = new ArrayList<>();
            CommonResult<List<Long>> modelList = processInstanceApi.getModelList(PURCHASE_DELIVERY_PROOF);
            if (modelList.isSuccess()) {
                userIdList = modelList.getCheckedData();
            }
            boolean submitFlag = userIdList.contains(getLoginUserId()) || userIdList.isEmpty();

            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(records, DeliveryProofDocumentRespVO::getCreator, DeliveryProofDocumentRespVO::getUpdater, adminUserApi);

            records.forEach(item -> {
                item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
                item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
                item.setStatusName(PssStateEnum.getByState(item.getStatus()));
                item.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(item.getAuditStatus()).getName());
                item.setAuditButtonFlag(finalProcessInstanceIdList.contains(item.getProcessInstanceId()));
                item.setSubmitButtonFlag(submitFlag);
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }
        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());

    }

    @Override
    public List<DeliveryProofDocumentRespVO> selectWithoutPage(DeliveryProofDocumentPageReqVO pageReqVO) {
        // 对于附件信息,使用逗号进行分割一下
        List<DeliveryProofDocumentRespVO> result = deliveryProofDocumentMapper.selectWithoutPage(pageReqVO);
        if (CollUtil.isEmpty(result)){
            return new ArrayList<>();
        }
        result.forEach(item -> {
            item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
            item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
            item.setStatusName(PssStateEnum.getByState(item.getStatus()));
            item.setAuditStatusName(BpmTaskStatusEnum.getNameByStatus(item.getAuditStatus()).getName());
        });
        return result;

    }

}