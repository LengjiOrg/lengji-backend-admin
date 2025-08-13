package cn.iocoder.yudao.module.pss.service.warehousetransfer;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.PurchaseOrderDetailsVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.*;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehousetransfer.WarehouseTransferDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.warehousetransfer.WarehouseTransferMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.weightdetails.WeightDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.inboundoutboundrecord.InboundOutboundRecordService;
import cn.iocoder.yudao.module.pss.service.weightdetails.WeightDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.WAREHOUSE_TRANSFER_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 调拨计划单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class WarehouseTransferServiceImpl implements WarehouseTransferService {

    @Resource
    private WarehouseTransferMapper warehouseTransferMapper;

    @Resource
    private WeightDetailsMapper weightDetailsMapper;

    @Resource
    private InboundOutboundRecordService inboundOutboundRecordService;

    @Resource
    private PssNoRedisDao noRedisDAO;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private WeightDetailsService weightDetailsService;

    @Override
    public Integer createWarehouseTransfer(WarehouseTransferSaveReqVO createReqVO) {
        // 插入
        WarehouseTransferDO warehouseTransfer = BeanUtils.toBean(createReqVO, WarehouseTransferDO.class);
        // 生成调拨单号
        String transferNo = noRedisDAO.generate(PssNoRedisDao.PURCHASE_TRANSFER_NO_PREFIX, createReqVO.getMaterialCode());
        warehouseTransfer.setTransferNo(transferNo);
        warehouseTransfer.setState(PssStateEnum.TO_BE_TRANSFER.getState());
        warehouseTransfer.setId(null);
        warehouseTransferMapper.insert(warehouseTransfer);
        // 返回
        return warehouseTransfer.getId();
    }

    @Override
    public void updateWarehouseTransfer(WarehouseTransferSaveReqVO updateReqVO) {
        // 校验存在
        validateWarehouseTransferExists(updateReqVO.getId());
        // 更新
        WarehouseTransferDO updateObj = BeanUtils.toBean(updateReqVO, WarehouseTransferDO.class);
        warehouseTransferMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarehouseTransfer(Integer id) {
        // 校验存在
        validateWarehouseTransferExists(id);
        // 删除
        warehouseTransferMapper.deleteById(id);
    }

    private void validateWarehouseTransferExists(Integer id) {
        if (warehouseTransferMapper.selectById(id) == null) {
            throw exception(WAREHOUSE_TRANSFER_NOT_EXISTS);
        }
    }

    @Override
    public WarehouseTransferRespVO getWarehouseTransfer(Integer id) {
        List<WarehouseTransferRespVO> result = this.getWarehouseTransferWithoutPage(new WarehouseTransferPageReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        WarehouseTransferRespVO respVO = result.get(0);
        List<WeightDetailsDO> list = weightDetailsService.getWeightDetailsPage(new WeightDetailsPageReqVO().setSourceNo(respVO.getTransferNo()).setPageFlag(false)).getList();
        respVO.setWeightDetails(BeanUtils.toBean(list, WeightDetailsRespVO.class));
        return respVO;
    }

    @Override
    public PageResult<WarehouseTransferRespVO> getWarehouseTransferPage(WarehouseTransferPageReqVO pageReqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<PurchaseOrderDetailsVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());

        // 执行分页查询
        IPage<WarehouseTransferRespVO> result = warehouseTransferMapper.selectPage(page, pageReqVO);
        if (CollUtil.isNotEmpty(result.getRecords())){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getRecords(), WarehouseTransferRespVO::getCreator, WarehouseTransferRespVO::getUpdater, adminUserApi);
            result.getRecords().forEach(item -> {
                item.setStateName(PssStateEnum.getByState(item.getState()));
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<WarehouseTransferRespVO> getWarehouseTransferWithoutPage(WarehouseTransferPageReqVO pageReqVO) {
        List<WarehouseTransferRespVO> result = warehouseTransferMapper.selectWithoutPage(pageReqVO);
        if (CollUtil.isNotEmpty(result)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, WarehouseTransferRespVO::getCreator, WarehouseTransferRespVO::getUpdater, adminUserApi);
            result.forEach(item -> {
                item.setStateName(PssStateEnum.getByState(item.getState()));
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }
        return result;
    }

    @Override
    public List<WarehouseTransferScaleVO> queryByWarehouse(String warehouseNo) {
        List<WarehouseTransferScaleVO> warehouseTransferScales = warehouseTransferMapper.queryByWarehouse(warehouseNo);

        warehouseTransferScales.forEach(row -> {
            LambdaQueryWrapperX<WeightDetailsDO> wrapperX = new LambdaQueryWrapperX<>();
            wrapperX.eq(WeightDetailsDO::getSourceNo, row.getTransferNo());
            List<WeightDetailsDO> weightDetails = weightDetailsMapper.selectList(wrapperX);
            row.setWeightList(BeanUtils.toBean(weightDetails, WeightDetailsScaleVO.class));
        });

        return warehouseTransferScales;

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void commitTransferWeight(TransferScaleBO data) {
        BigDecimal quantity = data.totalWeight();
        BigDecimal piecesQty = data.totalPieces();

        //调拨计划单更新
        WarehouseTransferDO transferDO = warehouseTransferMapper.selectFirstOne(WarehouseTransferDO::getTransferNo,
                data.getTransferNo());
        transferDO.setActualQty(transferDO.getActualQty().add(quantity));
        transferDO.setActualPiecesQty(transferDO.getActualPiecesQty().add(piecesQty));
        transferDO.setState(data.getCompleted() ? PssStateEnum.CLOSED.getState() :
                PssStateEnum.IN_TRANSFER.getState());
        warehouseTransferMapper.updateById(transferDO);

        //入库
        InboundOutboundRecordDO inboundRecordDO = new InboundOutboundRecordDO(0L, data.getMaterialCode(),
                transferDO.getBatchNum(), transferDO.getWarehouseTo(), quantity, piecesQty,
                InboundBusinessTypeEnum.TRANSFER.getState(), transferDO.getTransferNo(), "调拨入库", LocalDateTime.now(),
                0,
                data.getOperatorIds(),
                data.getScaleCodes()
        );
        inboundOutboundRecordService.doInboundOutbound(inboundRecordDO);
        //出库
        InboundOutboundRecordDO outboundRecordDO = new InboundOutboundRecordDO(0L, data.getMaterialCode(),
                transferDO.getBatchNum(), transferDO.getWarehouseFrom(), quantity.negate(), piecesQty.negate(),
                InboundBusinessTypeEnum.TRANSFER.getState(), transferDO.getTransferNo(), "调拨出库", LocalDateTime.now(),
                0,
                data.getOperatorIds(),
                data.getScaleCodes()
        );
        inboundOutboundRecordService.doInboundOutbound(outboundRecordDO);

        //增加称重明细记录
        data.getCurrentWeightList().forEach(weightDetails -> {
            WeightDetailsDO weightDetailsDO =
                    BeanUtils.toBean(weightDetails, WeightDetailsDO.class).setSourceNo(data.getTransferNo());
            weightDetailsMapper.insert(weightDetailsDO);
        });
    }

}