package cn.iocoder.yudao.module.pss.service.deliveryplandetail;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DelieryPlanDetailSaveListReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryTempExportRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryPlanDetailInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.DistributeResultDetailsScaleReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.DistributeResultDetailsScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail.DeliveryPlanDetailDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplan.DeliveryPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplandetail.DeliveryPlanDetailMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.storeinfo.StoreInfoMapper;
import cn.iocoder.yudao.module.pss.enums.DeliveryPlanDetailTypeEnum;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import cn.iocoder.yudao.module.pss.service.disributeresult.DistributeResultService;
import com.alibaba.fastjson.JSON;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception0;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;

/**
 * 配送方案详情 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class DeliveryPlanDetailServiceImpl implements DeliveryPlanDetailService {

    @Resource
    private DeliveryPlanDetailMapper deliveryPlanDetailMapper;

    @Resource
    private DeliveryPlanDetailManager deliveryPlanDetailManager;

    @Resource
    private StoreInfoMapper storeInfoMapper;

    @Resource
    private DeliveryPlanMapper deliveryPlanMapper;

    @Resource
    private DistributeResultService distributeResultService;

    @Override
    public Integer createDeliveryPlanDetail(DelieryPlanDetailSaveListReqVO createReqVO) {
        Collection<DeliveryPlanDetailSaveReqVO> lists = CollUtil.union(createReqVO.getEarlySaveList(), createReqVO.getMorningSaveList(), createReqVO.getNoonSaveList(), createReqVO.getNineSaveList());
        if (CollUtil.isNotEmpty(lists)) {
            log.info("配送路线方案保存时，无数据");
            // 判断是否数据是否缺失
            List<DeliveryPlanDetailSaveReqVO> errorSaveList = lists.stream().filter(this::judgeErrorSaveInfo).toList();
            if (CollUtil.isNotEmpty(errorSaveList)) {
                log.error("配送路线方案保存时,存在异常的数据:[{}]", JSONUtil.toJsonStr(errorSaveList));
                throw exception(CHOOSE_DELIVERY_PLAN_DETAIL);
            }
            // 校验数据 重复门店编号
            judgeStoreInfo(createReqVO);
        }
        // 插入数据返回
        return deliveryPlanDetailManager.insertOrUpdateInfo(createReqVO, lists);
    }

    private void judgeStoreInfo(DelieryPlanDetailSaveListReqVO createReqVO) {
        List<StoreInfoDO> storeInfoList = storeInfoMapper.selectList();
        if (CollUtil.isEmpty(storeInfoList)) {
            throw exception(STORE_INFO_NOT_EXISTS);
        }
        Map<String, String> storeInfoMap = storeInfoList.stream().collect(Collectors.toMap(StoreInfoDO::getStoreCode, StoreInfoDO::getStoreName));
        judgeStoreCode(createReqVO.getEarlySaveList(), storeInfoMap);
        judgeStoreCode(createReqVO.getNineSaveList(), storeInfoMap);
        judgeStoreCode(createReqVO.getNoonSaveList(), storeInfoMap);
        judgeStoreCode(createReqVO.getMorningSaveList(), storeInfoMap);
    }

    private void judgeStoreCode(List<DeliveryPlanDetailSaveReqVO> deliveryPlanDetailList, Map<String, String> storeInfoMap) {
        if (CollUtil.isEmpty(deliveryPlanDetailList)) {
            return;
        }
        // 判断是否有重复门店编码
        List<String> storeCodeList = deliveryPlanDetailList.stream().map(DeliveryPlanDetailSaveReqVO::getStoreCode).toList();
        long distCount = storeCodeList.stream().distinct().count();
        if (distCount < storeCodeList.size()) {
            throw exception(DELIVERY_PLAN_STORE_ERROR);
        }
        // 判断当前门店编码是否存在、名称是否一致
        DeliveryPlanDetailSaveReqVO validCode = deliveryPlanDetailList.stream()
                .filter(item -> !storeInfoMap.containsKey(item.getStoreCode())).findFirst().orElse(null);
        if (validCode != null) {
            throw exception(STORE_CODE_NOT_EXISTS, validCode.getStoreCode());
        }
        DeliveryPlanDetailSaveReqVO validName = deliveryPlanDetailList.stream()
                .filter(item -> !storeInfoMap.get(item.getStoreCode()).equals(item.getStoreName())).findFirst().orElse(null);
        if (validName != null) {
            throw exception(STORE_NAME_DIFFERENT, validName.getStoreCode(), validName.getStoreName());
        }
    }

    private boolean judgeErrorSaveInfo(DeliveryPlanDetailSaveReqVO item) {
        return item.getType() == null
                || StringUtils.isBlank(item.getStoreCode())
                || StringUtils.isBlank(item.getStoreName())
                || item.getDepartSort() == null
                || item.getBranchLine() == null
                || item.getDeliveryNo() == null;
    }


    @Override
    public DeliveryPlanDetailRespVO getDeliveryPlanDetailPage(DeliveryPlanDetailPageReqVO pageReqVO) {
        DeliveryPlanDetailRespVO deliveryPlanDetailRespVO = new DeliveryPlanDetailRespVO();
        // 编辑时候回显定制日期
        if (pageReqVO.getDeliveryPlanId() != null) {
            DeliveryPlanDO deliveryPlanDO = deliveryPlanMapper.selectById(pageReqVO.getDeliveryPlanId());
            if (deliveryPlanDO != null) {
                deliveryPlanDetailRespVO.setCustomTime(LocalDateTimeUtil.formatNormal(deliveryPlanDO.getCustomTime()));
                deliveryPlanDetailRespVO.setNotes(deliveryPlanDO.getNotes());
            }
        }
        // 无需分页
        pageReqVO.setPageSize(PAGE_SIZE_NONE);
        MPJLambdaWrapper<DeliveryPlanDetailDO> wrapper = new MPJLambdaWrapperX<DeliveryPlanDetailDO>()
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DeliveryPlanDetailDO::getStoreCode)
                .eqIfPresent(DeliveryPlanDetailDO::getDeliveryPlanId, pageReqVO.getDeliveryPlanId())
                .eqIfPresent(DeliveryPlanDetailDO::getType, pageReqVO.getType())
                .likeIfPresent(DeliveryPlanDetailDO::getStoreCode, pageReqVO.getStoreCode())
                .likeIfPresent(DeliveryPlanDetailDO::getStoreName, pageReqVO.getStoreName())
                .eqIfPresent(DeliveryPlanDetailDO::getDepartSort, pageReqVO.getDepartSort())
                .likeIfPresent(DeliveryPlanDetailDO::getLogisticsVehicleInfo, pageReqVO.getLogisticsVehicleInfo())
                .eqIfPresent(DeliveryPlanDetailDO::getBranchLine, pageReqVO.getBranchLine())
                .eqIfPresent(DeliveryPlanDetailDO::getDeliveryNo, pageReqVO.getDeliveryNo())
                .selectAll(DeliveryPlanDetailDO.class)
                .selectAs(StoreInfoDO::getEarlyLabel, DeliveryPlanDetailInfoRespVO::getEarlyLabel)
                .selectAs(StoreInfoDO::getNoonLabel, DeliveryPlanDetailInfoRespVO::getNoonLabel)
                .orderByAsc(DeliveryPlanDetailDO::getDepartSort, DeliveryPlanDetailDO::getBranchLine, DeliveryPlanDetailDO::getDeliveryNo);
        PageResult<DeliveryPlanDetailInfoRespVO> pageResult = deliveryPlanDetailMapper.selectJoinPage(pageReqVO, DeliveryPlanDetailInfoRespVO.class, wrapper);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return null;
        }
        // 获取当前时间，如果当前时间小于9点，则取当前日期，否则取明天的日期
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime customTime = now.getHour() < 9 ? now : now.plusDays(1);
        String resultDate = DateUtil.format(customTime, "yyyy-MM-dd");

        // 构建基础请求对象
        DistributeResultDetailsScaleReqVO reqVO = new DistributeResultDetailsScaleReqVO()
                .setResultDate(resultDate)
                .setProductCodeList(Arrays.asList("10803000", "10804000", "10802000"));

        // 批量查询不同配送类型的配送结果
        Map<Integer, List<DistributeResultDetailsScaleRespVO>> detailMap = new HashMap<>();
        for (Integer type : Arrays.asList(
                DeliveryTypeEnum.MORNING.getState(),
                DeliveryTypeEnum.AFTERNOON.getState(),
                DeliveryTypeEnum.NINE.getState())) {
            reqVO.setType(type);
            detailMap.put(type, distributeResultService.queryDistributeDetails(reqVO));
        }

        // 按类型填充标签
        for (DeliveryPlanDetailInfoRespVO vo : pageResult.getList()) {
            Integer type = vo.getType();
            List<DistributeResultDetailsScaleRespVO> details = detailMap.getOrDefault(type, Collections.emptyList());
            if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(type) || DeliveryTypeEnum.MORNING.getState().equals(type)) {
                setLabels(vo, details);
            } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(type)) {
                setLabels(vo, details);
            } else if (DeliveryTypeEnum.NINE.getState().equals(type)) {
                setLabels(vo, details);
            }
        }
        groupDeliveryPlanDetailRespVO(pageResult.getList(), deliveryPlanDetailRespVO);
        return deliveryPlanDetailRespVO;
    }

    private void setLabels(DeliveryPlanDetailInfoRespVO vo, List<DistributeResultDetailsScaleRespVO> details) {
        String storeCode = vo.getStoreCode();
        vo.setFangGanLabel(containsProduct(details, storeCode, "10803000"));
        vo.setRadishLabel(containsProduct(details, storeCode, "10804000"));
        vo.setGreenBeansLabel(containsProduct(details, storeCode, "10802000"));
    }

    private boolean containsProduct(List<DistributeResultDetailsScaleRespVO> details, String storeCode, String productCode) {
        return details.stream()
                .anyMatch(item -> item.getStoreCode().equals(storeCode) && item.getProductCode().equals(productCode));
    }

    @Override
    public LinkedHashMap<String, List<DeliveryPlanDetailInfoRespVO>> transDeliveryListToMap(DeliveryPlanDetailRespVO respVO) {
        LinkedHashMap<String, List<DeliveryPlanDetailInfoRespVO>> resultMap = new LinkedHashMap<>();
        resultMap.put(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getDescription(), respVO.getMorningSaveList());
        resultMap.put(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getDescription(), respVO.getEarlySaveList());
        resultMap.put(DeliveryPlanDetailTypeEnum.NOON_MATCH.getDescription(), respVO.getNoonSaveList());
        resultMap.put(DeliveryPlanDetailTypeEnum.NINE_MATCH.getDescription(), respVO.getNineSaveList());
        return resultMap;
    }


    private void groupDeliveryPlanDetailRespVO(List<DeliveryPlanDetailInfoRespVO> list, DeliveryPlanDetailRespVO result) {
        // 按照类型进行分组
        Map<Integer, List<DeliveryPlanDetailInfoRespVO>> map = list.stream().collect(Collectors.groupingBy(DeliveryPlanDetailInfoRespVO::getType));
        // 填充返回值
        result.setEarlySaveList(map.get(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType()));
        result.setMorningSaveList(map.get(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType()));
        result.setNoonSaveList(map.get(DeliveryPlanDetailTypeEnum.NOON_MATCH.getType()));
        result.setNineSaveList(map.get(DeliveryPlanDetailTypeEnum.NINE_MATCH.getType()));
    }

    @Override
    public DeliveryPlanDetailRespVO importDeliveryPlanDetailExcel(MultipartFile file) {
        // 导出 Excel
        List<DeliveryTempExportRespVO> read = null;
        try {
            read = ExcelUtils.read(file, DeliveryTempExportRespVO.class);
        } catch (Exception e) {
            throw exception(DELIVERY_IMPORT_INPUT_ERROR);
        }
        if (CollUtil.isEmpty(read)) {
            throw exception(DELIVERY_IMPORT_TYPE_NOT_INPUT);
        }
        if (read.get(0) == null || StrUtil.isBlank(read.get(0).getType())) {
            throw exception(DELIVERY_IMPORT_INPUT_ERROR);
        }
        List<DeliveryTempExportRespVO> errorList = read.stream().filter(item -> DeliveryPlanDetailTypeEnum.getByDesc(item.getType()) == null).toList();
        if (CollUtil.isNotEmpty(errorList)) {
            throw exception0(DELIVERY_IMPORT_TYPE_INPUT_ERROR.getCode(), JSON.toJSONString(errorList));

        }
        List<StoreInfoDO> storeInfoDOList = storeInfoMapper.selectList();
        Map<String, String> storeMap = storeInfoDOList.stream().collect(Collectors.toMap(StoreInfoDO::getStoreCode, StoreInfoDO::getStoreName));
        // 配送任务类型转换
        read.forEach(item -> {
            item.setType(String.valueOf(DeliveryPlanDetailTypeEnum.getByDesc(item.getType())));
            item.setStoreName(storeMap.get(item.getStoreCode()));
        });
        List<DeliveryPlanDetailInfoRespVO> deliveryPlanDetails = BeanUtil.copyToList(read, DeliveryPlanDetailInfoRespVO.class);

        DeliveryPlanDetailRespVO result = new DeliveryPlanDetailRespVO();
        // 填充返回值
        groupDeliveryPlanDetailRespVO(deliveryPlanDetails, result);
        return result;
    }

}