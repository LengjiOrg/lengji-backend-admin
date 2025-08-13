package cn.iocoder.yudao.module.pss.service.otherrequisitionplan;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo.*;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplan.OtherRequisitionPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplandetail.OtherRequisitionPlanDetailDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.otherrequisitionplan.OtherRequisitionPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.otherrequisitionplandetail.OtherRequisitionPlanDetailMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.weightdetails.WeightDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.enums.QueryTypeEnum;
import cn.iocoder.yudao.module.pss.enums.RequisitionTypeEnum;
import cn.iocoder.yudao.module.pss.service.inboundoutboundrecord.InboundOutboundRecordService;
import cn.iocoder.yudao.module.pss.service.otherrequisitionplandetail.OtherRequisitionPlanDetailService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.OTHER_REQUISITION_PLAN_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 其他物料出库计划 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class OtherRequisitionPlanServiceImpl implements OtherRequisitionPlanService {

    @Resource
    private OtherRequisitionPlanMapper otherRequisitionPlanMapper;

    @Resource
    private OtherRequisitionPlanDetailService otherRequisitionPlanDetailService;

    @Resource
    private OtherRequisitionPlanDetailMapper otherRequisitionPlanDetailMapper;

    @Resource
    private InboundOutboundRecordService inboundOutboundRecordService;

    @Resource
    private WeightDetailsMapper weightDetailsMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    @Override
    public Integer createOtherRequisitionPlan(OtherRequisitionPlanSaveReqVO createReqVO) {
        // 插入
        OtherRequisitionPlanDO otherRequisitionPlan = BeanUtils.toBean(createReqVO, OtherRequisitionPlanDO.class);
        String requisitionNo = pssNoRedisDao.generate(PssNoRedisDao.OTHER_REQUISITION_PLAN_NO_PREFIX, "");
        otherRequisitionPlan.setRequisitionNo(requisitionNo);
        otherRequisitionPlan.setState(PssStateEnum.TO_BE_DISTRIBUTE.getState());
        otherRequisitionPlanMapper.insert(otherRequisitionPlan);
        List<OtherRequisitionPlanDetailSaveReqVO> detailsList = createReqVO.getDetailsList();
        List<OtherRequisitionPlanDetailDO> detailsDOList = BeanUtils.toBean(detailsList, OtherRequisitionPlanDetailDO.class);
        for (OtherRequisitionPlanDetailDO detailDO : detailsDOList) {
            detailDO.setRequisitionNo(requisitionNo);
            detailDO.setStoreStatus(PssStateEnum.UNCLOSED.getState());
        }
        otherRequisitionPlanDetailMapper.insertBatch(detailsDOList);
        // 返回
        return otherRequisitionPlan.getId();
    }

    @Override
    public void updateOtherRequisitionPlan(OtherRequisitionPlanSaveReqVO updateReqVO) {
        // 校验存在
        OtherRequisitionPlanDO otherRequisitionPlanDO = validateOtherRequisitionPlanExists(updateReqVO.getId());
        // 更新出库申请
        OtherRequisitionPlanDO updateObj = BeanUtils.toBean(updateReqVO, OtherRequisitionPlanDO.class);
        otherRequisitionPlanMapper.updateById(updateObj);
        // 删除出库申请详情
        otherRequisitionPlanDetailMapper.delete(OtherRequisitionPlanDetailDO::getRequisitionNo, otherRequisitionPlanDO.getRequisitionNo());
        // 插入出库申请详情
        List<OtherRequisitionPlanDetailSaveReqVO> detailsList = updateReqVO.getDetailsList();
        List<OtherRequisitionPlanDetailDO> detailsDOList = BeanUtils.toBean(detailsList, OtherRequisitionPlanDetailDO.class);
        for (OtherRequisitionPlanDetailDO otherRequisitionPlanDetailDO : detailsDOList) {
            otherRequisitionPlanDetailDO.setRequisitionNo(otherRequisitionPlanDO.getRequisitionNo());
            otherRequisitionPlanDetailDO.setStoreStatus(PssStateEnum.UNCLOSED.getState());
        }
        otherRequisitionPlanDetailMapper.insertBatch(detailsDOList);
    }

    @Override
    public void deleteOtherRequisitionPlan(Integer id) {
        // 校验存在
        validateOtherRequisitionPlanExists(id);
        // 删除
        otherRequisitionPlanMapper.deleteById(id);
    }

    private OtherRequisitionPlanDO validateOtherRequisitionPlanExists(Integer id) {
        OtherRequisitionPlanDO otherRequisitionPlanDO = otherRequisitionPlanMapper.selectById(id);
        if (otherRequisitionPlanDO == null) {
            throw exception(OTHER_REQUISITION_PLAN_NOT_EXISTS);
        }
        return otherRequisitionPlanDO;
    }

    @Override
    public OtherRequisitionPlanRespVO getOtherRequisitionPlan(Integer id) {
        PageResult<OtherRequisitionPlanRespVO> result = this.getOtherRequisitionPlanPage(new OtherRequisitionPlanPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        OtherRequisitionPlanRespVO respVo = result.getList().get(0);
        InboundOutboundRecordPageReqVO reqVO = new InboundOutboundRecordPageReqVO();
        reqVO.setSourceNo(respVo.getRequisitionNo());
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        reqVO.setQueryType(QueryTypeEnum.OUT_BOUND.getState());
        PageResult<InboundOutboundRecordRespVO> recordPage = inboundOutboundRecordService.getInboundOutboundRecordPage(reqVO);
        List<InboundOutboundRecordRespVO> recordList = recordPage.getList();
        List<OtherRequisitionPlanDetailRespVO> detailList = otherRequisitionPlanDetailService.getOtherRequisitionPlanDetailList(new OtherRequisitionPlanDetailReqVO().setRequisitionNo(respVo.getRequisitionNo()));
        respVo.setDetailsList(detailList);
        respVo.setRecordsList(recordList);
        return respVo;
    }

    @Override
    public PageResult<OtherRequisitionPlanRespVO> getOtherRequisitionPlanPage(OtherRequisitionPlanPageReqVO pageReqVO) {
        PageResult<OtherRequisitionPlanDO> requisitionPlanDOList = otherRequisitionPlanMapper.selectPage(pageReqVO);
        PageResult<OtherRequisitionPlanRespVO> result = new PageResult<>();
        List<OtherRequisitionPlanDO> list = requisitionPlanDOList.getList();
        if (CollUtil.isNotEmpty(list)){
            List<OtherRequisitionPlanRespVO> respVOList = new ArrayList<>();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, OtherRequisitionPlanDO::getCreator, OtherRequisitionPlanDO::getUpdater, adminUserApi);
            // 获取部门信息
            Set<Long> deptIdSet = list.stream()
                    .map(item -> Long.valueOf(item.getApplicantDepartment()))
                    .collect(Collectors.toSet());
            Map<Long, String> deptInfoMap = deptApi.getDeptList(new ArrayList<>(deptIdSet)).getCheckedData().stream().collect(Collectors.toMap(DeptRespDTO::getId, DeptRespDTO::getName));
            for (OtherRequisitionPlanDO otherRequisitionPlanDO : list) {
                OtherRequisitionPlanRespVO respVO = BeanUtils.toBean(otherRequisitionPlanDO, OtherRequisitionPlanRespVO.class);
                respVO.setRequisitionTypeName(RequisitionTypeEnum.getByState(otherRequisitionPlanDO.getRequisitionType()));
                respVO.setApplicantDepartmentName(deptInfoMap.get(Long.valueOf(otherRequisitionPlanDO.getApplicantDepartment())));
                respVO.setStateName(PssStateEnum.getByState(otherRequisitionPlanDO.getState()));
                respVO.setCreator(userInfoMap.get(Long.valueOf(otherRequisitionPlanDO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(otherRequisitionPlanDO.getUpdater())));

                respVOList.add(respVO);
            }
            result.setList(respVOList);
            result.setTotal(requisitionPlanDOList.getTotal());
        }
        return result;
    }

    @Override
    public List<OtherRequisitionScaleVO> getRecentOtherRequisitionPlans() {
        List<OtherRequisitionScaleVO> rows = otherRequisitionPlanDetailMapper.getRecentOtherRequisitionPlans();
        Set<Long> deptIdSet = rows.stream()
                .map(item -> Long.valueOf(item.getApplicantDepartment()))
                .collect(Collectors.toSet());
        Map<Long, String> deptInfoMap = deptApi.getDeptList(new ArrayList<>(deptIdSet)).getCheckedData().stream().collect(Collectors.toMap(DeptRespDTO::getId, DeptRespDTO::getName));
        rows.forEach(row -> {
            row.setRequisitionType(RequisitionTypeEnum.getByState(row.getRequisitionType()));
            row.setApplicantDepartment(deptInfoMap.get(Long.valueOf(row.getApplicantDepartment())));
            LambdaQueryWrapperX<WeightDetailsDO> wrapperX = new LambdaQueryWrapperX<>();
            wrapperX.eq(WeightDetailsDO::getSourceNo, row.getRequisitionNo() + row.getMaterialCode());
            List<WeightDetailsDO> weightDetails = weightDetailsMapper.selectList(wrapperX);
            row.setWeightList(BeanUtils.toBean(weightDetails, WeightDetailsScaleVO.class));
        });

        return rows;
    }

    @Override
    public void commitRequisitionWeight(OtherRequisitionScaleBO data) {
        BigDecimal quantity = data.totalWeight();
        BigDecimal piecesQty = data.totalPieces();

        // 1. 更新当前出库申请详情
        OtherRequisitionPlanDetailDO otherRequisitionPlanDetailDO = otherRequisitionPlanDetailMapper.selectOne(
                OtherRequisitionPlanDetailDO::getRequisitionNo, data.getRequisitionNo(),
                OtherRequisitionPlanDetailDO::getMaterialCode, data.getMaterialCode());

        if (otherRequisitionPlanDetailDO.getActualQty() == null){
            otherRequisitionPlanDetailDO.setActualQty(quantity);
        }else {
            otherRequisitionPlanDetailDO.setActualQty(otherRequisitionPlanDetailDO.getActualQty().add(quantity));
        }
        if (otherRequisitionPlanDetailDO.getActualPiecesQty() == null){
            otherRequisitionPlanDetailDO.setActualPiecesQty(piecesQty);
        }else {
            otherRequisitionPlanDetailDO.setActualPiecesQty(otherRequisitionPlanDetailDO.getActualPiecesQty().add(piecesQty));
        }
        otherRequisitionPlanDetailDO.setStoreStatus(data.getCompleted() ?
                PssStateEnum.CLOSED.getState() :
                PssStateEnum.UNCLOSED.getState());

        otherRequisitionPlanDetailMapper.updateById(otherRequisitionPlanDetailDO);

        // 2. 查询该 requisitionNo 下的所有 detail 状态
        List<OtherRequisitionPlanDetailDO> allDetails = otherRequisitionPlanDetailMapper.selectList(
                OtherRequisitionPlanDetailDO::getRequisitionNo, data.getRequisitionNo());

        boolean allClosed = allDetails.stream()
                .allMatch(d -> PssStateEnum.CLOSED.getState().equals(d.getStoreStatus()));

        // 3. 如果全部完成，则更新主表状态为 CLOSED
        OtherRequisitionPlanDO requisitionPlan = otherRequisitionPlanMapper
                .selectFirstOne(OtherRequisitionPlanDO::getRequisitionNo, data.getRequisitionNo());
        if (allClosed) {
            requisitionPlan.setState(PssStateEnum.CLOSED.getState());
        }else {
            requisitionPlan.setState(PssStateEnum.OUT_WAREHOUSE.getState());
        }
        otherRequisitionPlanMapper.updateById(requisitionPlan);

        // 4. 出库记录
        InboundOutboundRecordDO inboundOutboundRecordDO = new InboundOutboundRecordDO(
                0L,
                data.getMaterialCode(),
                data.getBatchNum(),
                data.getWarehouseNo(),
                quantity.negate(),
                piecesQty.negate(),
                InboundBusinessTypeEnum.REQUISITION.getState(),
                data.getRequisitionNo(),
                "出库申请",
                LocalDateTime.now(),
                0,
                data.getOperatorIds(),
                data.getScaleCodes()
        );
        inboundOutboundRecordService.doInboundOutbound(inboundOutboundRecordDO);

        // 5. 插入称重明细
        data.getCurrentWeightList().forEach(weightDetails -> {
            WeightDetailsDO weightDetailsDO =
                    BeanUtils.toBean(weightDetails, WeightDetailsDO.class).setSourceNo(data.getRequisitionNo() + data.getMaterialCode());
            weightDetailsMapper.insert(weightDetailsDO);
        });
    }

    @Override
    public void recallOtherRequisitionPlan(Integer id) {
        LambdaUpdateWrapper<OtherRequisitionPlanDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(OtherRequisitionPlanDO::getState, PssStateEnum.TO_BE_DISTRIBUTE.getState())
                    .eq(OtherRequisitionPlanDO::getId, id);
        otherRequisitionPlanMapper.update(updateWrapper);
    }

    @Override
    public void distributeOtherRequisitionPlan(Integer id) {
        LambdaUpdateWrapper<OtherRequisitionPlanDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(OtherRequisitionPlanDO::getState, PssStateEnum.TO_BE_OUT_WAREHOUSE.getState())
                .eq(OtherRequisitionPlanDO::getId, id);
        otherRequisitionPlanMapper.update(updateWrapper);
    }
}