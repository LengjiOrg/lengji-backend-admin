package cn.iocoder.yudao.module.pss.service.distributeafternoonresult;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresult.DistributeAfternoonResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresultdetails.DistributeAfternoonResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresult.DistributeAfternoonResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresultdetails.DistributeAfternoonResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.service.distributeafternoonresultdetails.DistributeAfternoonResultDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_AFTERNOON_RESULT_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 午配结果 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeAfternoonResultServiceImpl implements DistributeAfternoonResultService {

    @Resource
    private DistributeAfternoonResultMapper distributeAfternoonResultMapper;

    @Resource
    private DistributeAfternoonResultDetailsService distributeAfternoonResultDetailsService;

    @Resource
    private DistributeAfternoonResultDetailsMapper distributeAfternoonResultDetailsMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createDistributeAfternoonResult(DistributeAfternoonResultSaveReqVO createReqVO) {
        // 插入午配结果主表
        DistributeAfternoonResultDO distributeAfternoonResult = BeanUtils.toBean(createReqVO, DistributeAfternoonResultDO.class);
        String afternoonResultNo = pssNoRedisDao.generate(PssNoRedisDao.AFTERNOON_RESULT_NO_PREFIX, "");
        distributeAfternoonResult.setResultNo(afternoonResultNo);

        List<DistributeAfternoonResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        BigDecimal afternoonPlanTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getAfternoonPlan())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal planModifyTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getPlanModify())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal afternoonOrderTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getAfternoonOrder())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal afternoonPlanIncludeOrderTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getAfternoonPlanIncludeOrder())).reduce(BigDecimal.ZERO, BigDecimal::add);

        distributeAfternoonResult.setAfternoonPlanTotalAmount(afternoonPlanTotalAmount);
        distributeAfternoonResult.setPlanModifyTotalAmount(planModifyTotalAmount);
        distributeAfternoonResult.setAfternoonOrderTotalAmount(afternoonOrderTotalAmount);
        distributeAfternoonResult.setAfternoonPlanIncludeOrderTotalAmount(afternoonPlanIncludeOrderTotalAmount);
        distributeAfternoonResultMapper.insert(distributeAfternoonResult);

        // 插入午配结果明细表
        saveDistributeAfternoonResultDetails(createReqVO, afternoonResultNo);

        // 返回
        return distributeAfternoonResult.getId();
    }

    private void saveDistributeAfternoonResultDetails(DistributeAfternoonResultSaveReqVO createReqVO, String afternoonResultNo) {
        List<DistributeAfternoonResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        if (CollUtil.isNotEmpty(detailsList)){
            List<DistributeAfternoonResultDetailsDO> detailsDOList = BeanUtils.toBean(detailsList, DistributeAfternoonResultDetailsDO.class, item -> {
                item.setResultNo(afternoonResultNo);
                item.setId(null);
            });
            distributeAfternoonResultDetailsMapper.insertBatch(detailsDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDistributeAfternoonResult(DistributeAfternoonResultSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeAfternoonResultExists(updateReqVO.getId());
        // 更新早配结果主表
        List<DistributeAfternoonResultDetailsSaveReqVO> detailsList = updateReqVO.getDetailsList();
        LambdaUpdateWrapper<DistributeAfternoonResultDO> updateWrapper = new LambdaUpdateWrapper<DistributeAfternoonResultDO>()
                .eq(DistributeAfternoonResultDO::getId, updateReqVO.getId())
                .set(DistributeAfternoonResultDO::getAfternoonPlanTotalAmount, updateReqVO.getAfternoonPlanTotalAmount())
                .set(DistributeAfternoonResultDO::getPlanModifyTotalAmount, updateReqVO.getPlanModifyTotalAmount())
                .set(DistributeAfternoonResultDO::getAfternoonOrderTotalAmount, updateReqVO.getAfternoonOrderTotalAmount())
                .set(DistributeAfternoonResultDO::getAfternoonPlanIncludeOrderTotalAmount, updateReqVO.getAfternoonPlanIncludeOrderTotalAmount());
        distributeAfternoonResultMapper.update(null, updateWrapper);

        // 更新早配结果明细表
        List<DistributeAfternoonResultDetailsDO> bean = BeanUtils.toBean(detailsList, DistributeAfternoonResultDetailsDO.class);
        distributeAfternoonResultDetailsMapper.updateBatch(bean);
    }

    @Override
    public void deleteDistributeAfternoonResult(Integer id) {
        // 校验存在
        validateDistributeAfternoonResultExists(id);
        // 删除
        distributeAfternoonResultMapper.deleteById(id);
    }

    private void validateDistributeAfternoonResultExists(Integer id) {
        if (distributeAfternoonResultMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_AFTERNOON_RESULT_NOT_EXISTS);
        }
    }

    @Override
    public DistributeAfternoonResultRespVO getDistributeAfternoonResult(Integer id) {
        PageResult<DistributeAfternoonResultRespVO> result = this.getDistributeAfternoonResultPage(new DistributeAfternoonResultPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())) {
            return null;
        }
        DistributeAfternoonResultRespVO respVO = result.getList().get(0);
        List<DistributeAfternoonResultDetailsRespVO> detailsRespVOList = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetailsList(new DistributeAfternoonResultDetailsReqVO().setResultNo(respVO.getResultNo()));
        respVO.setDetailsRespVOList(detailsRespVOList);
        return respVO;
    }

    @Override
    public PageResult<DistributeAfternoonResultRespVO> getDistributeAfternoonResultPage(DistributeAfternoonResultPageReqVO pageReqVO) {
        PageResult<DistributeAfternoonResultDO> pageResult = distributeAfternoonResultMapper.selectPage(pageReqVO);
        List<DistributeAfternoonResultRespVO> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(pageResult.getList())){
            result = BeanUtils.toBean(pageResult.getList(), DistributeAfternoonResultRespVO.class);
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, DistributeAfternoonResultRespVO::getCreator, DistributeAfternoonResultRespVO::getUpdater, adminUserApi);
            for (DistributeAfternoonResultRespVO distributeAfternoonResultRespVO : result) {
                distributeAfternoonResultRespVO.setCreator(userInfoMap.get(Long.valueOf(distributeAfternoonResultRespVO.getCreator())));
                distributeAfternoonResultRespVO.setUpdater(userInfoMap.get(Long.valueOf(distributeAfternoonResultRespVO.getUpdater())));
            }
        }
        return new PageResult<>(result, pageResult.getTotal());
    }

}