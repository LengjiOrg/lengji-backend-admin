package cn.iocoder.yudao.module.pss.service.purchasereturn;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.PurchaseOrderDetailsVO;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.*;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchasereturn.PurchaseReturnDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.purchasereturn.PurchaseReturnMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.weightdetails.WeightDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.inboundoutboundrecord.InboundOutboundRecordService;
import cn.iocoder.yudao.module.pss.service.weightdetails.WeightDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserNickname;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PURCHASE_RETURN_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.LogRecordConstants.*;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.PURCHASE_FRESH_TYPE;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.PURCHASE_ORIGIN_TYPE;
import static cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao.PURCHASE_RETURN_NO_PREFIX;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 采购退货单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class PurchaseReturnServiceImpl implements PurchaseReturnService {

    @Resource
    private PurchaseReturnMapper purchaseReturnMapper;

    @Resource
    private WeightDetailsMapper weightDetailsMapper;

    @Resource
    private InboundOutboundRecordService inboundOutboundRecordService;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private WeightDetailsService weightDetailsService;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createPurchaseReturn(PurchaseReturnSaveReqVO createReqVO) {
        // 插入采购退货单
        PurchaseReturnDO purchaseReturn = BeanUtils.toBean(createReqVO, PurchaseReturnDO.class);
        String returnNo = pssNoRedisDao.generate(PURCHASE_RETURN_NO_PREFIX, createReqVO.getMaterialCode());
        purchaseReturn.setReturnNo(returnNo);
        purchaseReturn.setState(PssStateEnum.UNCLOSED.getState());
        purchaseReturnMapper.insert(purchaseReturn);
        return purchaseReturn.getId();
    }

    @Override
    public void updatePurchaseReturn(PurchaseReturnSaveReqVO updateReqVO) {
        // 校验存在
        validatePurchaseReturnExists(updateReqVO.getId());
        // 更新
        PurchaseReturnDO updateObj = BeanUtils.toBean(updateReqVO, PurchaseReturnDO.class);
        purchaseReturnMapper.updateById(updateObj);
    }

    @Override
    public void deletePurchaseReturn(Integer id) {
        // 校验存在
        validatePurchaseReturnExists(id);
        // 删除
        purchaseReturnMapper.deleteById(id);
    }

    private void validatePurchaseReturnExists(Integer id) {
        if (purchaseReturnMapper.selectById(id) == null) {
            throw exception(PURCHASE_RETURN_NOT_EXISTS);
        }
    }

    @Override
    public PageResult<PurchaseReturnRespVO> getPurchaseReturnPage(PurchaseReturnPageReqVO query) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<PurchaseOrderDetailsVO> page = new Page<>(query.getPageNo(), query.getPageSize());

        // 执行分页查询
        IPage<PurchaseReturnRespVO> result = purchaseReturnMapper.selectPage(page, query);
        if (CollUtil.isNotEmpty(result.getRecords())) {
            List<PurchaseReturnRespVO> list = result.getRecords();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, PurchaseReturnRespVO::getCreator, PurchaseReturnRespVO::getUpdater, adminUserApi);
            list.forEach(item -> {
                item.setStateName(PssStateEnum.getByState(item.getState()));
                item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
                item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
                item.setStoreStatusName(PssStateEnum.getByState(item.getStoreStatus()));
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<PurchaseReturnRespVO> getPurchaseReturnWithoutPage(PurchaseReturnPageReqVO query) {
        List<PurchaseReturnRespVO> returnRespVOList = purchaseReturnMapper.selectWithoutPage(query);
        if (CollUtil.isEmpty(returnRespVOList)) {
            return new ArrayList<>();
        }
        // 获取用户信息
        Map<Long, String> userInfoMap = fetchUserInfoMap(returnRespVOList, PurchaseReturnRespVO::getCreator, PurchaseReturnRespVO::getUpdater, adminUserApi);
        returnRespVOList.forEach(item -> {
            item.setStateName(PssStateEnum.getByState(item.getState()));
            item.setFreshTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE, item.getFreshType()));
            item.setOriginTypeName(DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE, item.getOriginType()));
            item.setStoreStatusName(PssStateEnum.getByState(item.getStoreStatus()));
            item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
            item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
        });
        return returnRespVOList;
    }

    @Override
    public List<PurchaseReturnScaleVO> queryByWarehouse(String warehouseNo) {
        List<PurchaseReturnScaleVO> rows = purchaseReturnMapper.queryByWarehouse(warehouseNo);

        rows.forEach(row -> {
            LambdaQueryWrapperX<WeightDetailsDO> wrapperX = new LambdaQueryWrapperX<>();
            wrapperX.eq(WeightDetailsDO::getSourceNo, row.getReturnNo());
            List<WeightDetailsDO> weightDetails = weightDetailsMapper.selectList(wrapperX);
            row.setWeightList(BeanUtils.toBean(weightDetails, WeightDetailsScaleVO.class));
        });

        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void commitReturnWeight(ReturnScaleBO data) {
        BigDecimal quantity = data.totalWeight();
        BigDecimal piecesQty = data.totalPieces();

        //更新退货单
        PurchaseReturnDO purchaseReturnDO = purchaseReturnMapper.selectFirstOne(PurchaseReturnDO::getReturnNo,
                data.getReturnNo());
        if (purchaseReturnDO.getActualQty() != null){
            purchaseReturnDO.setActualQty(purchaseReturnDO.getActualQty().add(quantity));
        }else {
            purchaseReturnDO.setActualQty(quantity);
        }
        if (purchaseReturnDO.getActualPiecesQty() != null){
            purchaseReturnDO.setActualPiecesQty(purchaseReturnDO.getActualPiecesQty().add(piecesQty));
        }else {
            purchaseReturnDO.setActualPiecesQty(piecesQty);
        }
        purchaseReturnDO.setState(data.getCompleted() ? PssStateEnum.CLOSED.getState() :
                PssStateEnum.UNCLOSED.getState());
        purchaseReturnMapper.updateById(purchaseReturnDO);

        //入库
        InboundOutboundRecordDO inboundOutboundRecordDO = new InboundOutboundRecordDO(0L, data.getMaterialCode(),
                purchaseReturnDO.getBatchNum(), purchaseReturnDO.getWarehouseNo(), quantity.negate(),
                piecesQty.negate(), InboundBusinessTypeEnum.PURCHASE_RETURN.getState(),
                purchaseReturnDO.getReturnNo(), "采购退货出库", LocalDateTime.now(), 0,
                data.getOperatorIds(),
                data.getScaleCodes()
        );
        inboundOutboundRecordService.doInboundOutbound(inboundOutboundRecordDO);

        //增加称重明细记录
        data.getCurrentWeightList().forEach(weightDetails -> {
            WeightDetailsDO weightDetailsDO =
                    BeanUtils.toBean(weightDetails, WeightDetailsDO.class).setSourceNo(data.getReturnNo());
            weightDetailsMapper.insert(weightDetailsDO);
        });
    }

    @Override
    public List<PurchaseReturnBatchInfoVO> getReturnBatchInfo(Long id) {
        List<PurchaseReturnBatchInfoVO> returnBatchInfo = purchaseReturnMapper.getReturnBatchInfo(id);
        for (PurchaseReturnBatchInfoVO purchaseReturnBatchInfoVO : returnBatchInfo) {
            purchaseReturnBatchInfoVO.setFreshTypeName(
                    DictFrameworkUtils.parseDictDataLabel(PURCHASE_FRESH_TYPE,
                            purchaseReturnBatchInfoVO.getFreshType()));
            purchaseReturnBatchInfoVO.setOriginTypeName(
                    DictFrameworkUtils.parseDictDataLabel(PURCHASE_ORIGIN_TYPE,
                            purchaseReturnBatchInfoVO.getOriginType()));
            purchaseReturnBatchInfoVO.setStoreStatusName(PssStateEnum.getByState(purchaseReturnBatchInfoVO.getStoreStatus()));
        }
        return returnBatchInfo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PSS_DELIVERY_TYPE, subType = PSS_DELIVERY_RETURN_SUB_TYPE, bizNo = "{{#purchaseReturnDO.id}}",
            success = PSS_DELIVERY_RETURN_SUCCESS)
    public void returnGoods(PurchaseReturnSaveReqVO reqVO) {
        if (CollUtil.isNotEmpty(reqVO.getBatchInfoVOList())) {
            List<PurchaseReturnDO> returnDOList = new ArrayList<>();
            for (PurchaseReturnBatchInfoVO purchaseReturnBatchInfoVO : reqVO.getBatchInfoVOList()) {
                PurchaseReturnDO purchaseReturnDO = new PurchaseReturnDO();
                BeanUtils.copyProperties(purchaseReturnBatchInfoVO, purchaseReturnDO);
                String returnNo = pssNoRedisDao.generate(PssNoRedisDao.PURCHASE_RETURN_NO_PREFIX,
                        purchaseReturnBatchInfoVO.getMaterialCode());
                purchaseReturnDO.setReturnNo(returnNo);
                purchaseReturnDO.setState(PssStateEnum.UNCLOSED.getState());
                returnDOList.add(purchaseReturnDO);
            }
            purchaseReturnMapper.insertBatch(returnDOList);
            // 记录操作日志上下文
            LogRecordContext.putVariable("purchaseReturnDO", returnDOList.get(0));
        }
    }

    @Override
    public PurchaseReturnRespVO getReturnDetails(Long id) {
        List<PurchaseReturnRespVO> result = this.getPurchaseReturnWithoutPage(new PurchaseReturnPageReqVO().setId(id));
        if (CollUtil.isEmpty(result)) {
            return null;
        }
        PurchaseReturnRespVO returnRespVO = result.get(0);
        List<WeightDetailsDO> list = weightDetailsService.getWeightDetailsPage(new WeightDetailsPageReqVO().setSourceNo(returnRespVO.getReturnNo())).getList();
        returnRespVO.setWeightDetailsDOList(list);
        returnRespVO.setPrinter(getLoginUserNickname());
        return returnRespVO;
    }

}