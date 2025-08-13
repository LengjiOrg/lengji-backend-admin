package cn.iocoder.yudao.module.pss.service.distributenineresult;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineexcludestore.DistributeNineExcludeStoreDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeninemodifyproduct.DistributeNineModifyProductDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresultdetails.DistributeNineResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineexcludestore.DistributeNineExcludeStoreMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeninemodifyproduct.DistributeNineModifyProductMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult.DistributeNineResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresultdetails.DistributeNineResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.service.distributenineexcludestore.DistributeNineExcludeStoreService;
import cn.iocoder.yudao.module.pss.service.distributeninemodifyproduct.DistributeNineModifyProductService;
import cn.iocoder.yudao.module.pss.service.distributenineresultdetails.DistributeNineResultDetailsService;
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
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_NINE_RESULT_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_NINE_RESULT_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 九点配结果 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeNineResultServiceImpl implements DistributeNineResultService {

    @Resource
    private DistributeNineResultMapper distributeNineResultMapper;

    @Resource
    private DistributeNineResultDetailsService distributeNineResultDetailsService;

    @Resource
    private DistributeNineResultDetailsMapper distributeNineResultDetailsMapper;

    @Resource
    private DistributeNineModifyProductService distributeNineModifyProductService;

    @Resource
    private DistributeNineModifyProductMapper distributeNineModifyProductMapper;

    @Resource
    private DistributeNineExcludeStoreService distributeNineExcludeStoreService;

    @Resource
    private DistributeNineExcludeStoreMapper distributeNineExcludeStoreMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createDistributeNineResult(DistributeNineResultSaveReqVO createReqVO) {
        // 校验九点配是否存在
        validateExistsByResultDate(createReqVO.getResultDate());
        // 插入九点配结果主表
        DistributeNineResultDO distributeNineResult = BeanUtils.toBean(createReqVO, DistributeNineResultDO.class);
        String resultNo = pssNoRedisDao.generate(PssNoRedisDao.NINE_RESULT_NO_PREFIX, "");
        distributeNineResult.setResultNo(resultNo);

        List<DistributeNineResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        BigDecimal morningPlanIncludeOrderTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getMorningPlanIncludeOrder())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal ninePlanTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getNinePlan())).reduce(BigDecimal.ZERO, BigDecimal::add);

        distributeNineResult.setMorningPlanIncludeOrderTotalAmount(morningPlanIncludeOrderTotalAmount);
        distributeNineResult.setNinePlanTotalAmount(ninePlanTotalAmount);
        distributeNineResultMapper.insert(distributeNineResult);

        // 插入九点配结果明细表
        saveDistributeNineResultDetails(createReqVO, resultNo);

        // 插入批量调整商品表
        saveDistributeNineModifyProduct(createReqVO, resultNo);

        // 插入排除门店表
        saveDistributeNineExcludeStore(createReqVO, resultNo);

        // 返回
        return distributeNineResult.getId();
    }

    private void validateExistsByResultDate(String resultDate) {
        List<DistributeNineResultDO> list = distributeNineResultMapper.selectList(DistributeNineResultDO::getResultDate, resultDate);
        if (CollUtil.isNotEmpty(list)){
            throw exception(DISTRIBUTE_NINE_RESULT_EXISTS, resultDate);
        }
    }

    private void saveDistributeNineExcludeStore(DistributeNineResultSaveReqVO createReqVO, String resultNo) {
        List<String> storeList = createReqVO.getStoreList();
        if(CollUtil.isNotEmpty(storeList)){
            // 排除门店
            List<DistributeNineExcludeStoreDO> excludeStoreDOList = new ArrayList<>();
            for (String storeCode : storeList) {
                DistributeNineExcludeStoreDO excludeStoreDO = new DistributeNineExcludeStoreDO();
                excludeStoreDO.setStoreCode(storeCode);
                excludeStoreDO.setResultNo(resultNo);
                excludeStoreDOList.add(excludeStoreDO);
            }
            distributeNineExcludeStoreMapper.insertBatch(excludeStoreDOList);
        }
    }

    private void saveDistributeNineModifyProduct(DistributeNineResultSaveReqVO createReqVO, String resultNo) {
        List<String> productList = createReqVO.getProductList();
        if(CollUtil.isNotEmpty(productList)){
            // 批量调整商品
            List<DistributeNineModifyProductDO> modifyProductDOList = new ArrayList<>();
            for (String productCode : productList) {
                DistributeNineModifyProductDO modifyProductDO = new DistributeNineModifyProductDO();
                modifyProductDO.setProductCode(productCode);
                modifyProductDO.setResultNo(resultNo);
                modifyProductDOList.add(modifyProductDO);
            }
            distributeNineModifyProductMapper.insertBatch(modifyProductDOList);
        }
    }

    private void saveDistributeNineResultDetails(DistributeNineResultSaveReqVO createReqVO, String resultNo) {
        List<DistributeNineResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        if (CollUtil.isNotEmpty(detailsList)){
            List<DistributeNineResultDetailsDO> detailsDOList = BeanUtils.toBean(detailsList, DistributeNineResultDetailsDO.class, item -> {
                item.setResultNo(resultNo);
                item.setId(null);
            });
            distributeNineResultDetailsMapper.insertBatch(detailsDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDistributeNineResult(DistributeNineResultSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeNineResultExists(updateReqVO.getId());
        // 更新九点配主表
        List<DistributeNineResultDetailsSaveReqVO> detailsList = updateReqVO.getDetailsList();
        LambdaUpdateWrapper<DistributeNineResultDO> updateWrapper = new LambdaUpdateWrapper<DistributeNineResultDO>()
                .eq(DistributeNineResultDO::getId, updateReqVO.getId())
                .set(DistributeNineResultDO::getBatchModifyRatio, updateReqVO.getBatchModifyRatio())
                .set(DistributeNineResultDO::getMorningPlanIncludeOrderTotalAmount, updateReqVO.getMorningPlanIncludeOrderTotalAmount())
                .set(DistributeNineResultDO::getNinePlanTotalAmount, updateReqVO.getNinePlanTotalAmount());
        distributeNineResultMapper.update(null, updateWrapper);

        // 更新九点配结果明细表
        List<DistributeNineResultDetailsDO> bean = BeanUtils.toBean(detailsList, DistributeNineResultDetailsDO.class);
        distributeNineResultDetailsMapper.updateBatch(bean);

        // 删除批量调整商品表
        distributeNineModifyProductMapper.delete(DistributeNineModifyProductDO::getResultNo, updateReqVO.getResultNo());

        // 删除排除门店表
        distributeNineExcludeStoreMapper.delete(DistributeNineExcludeStoreDO::getResultNo, updateReqVO.getResultNo());

        // 保存批量调整商品
        saveDistributeNineModifyProduct(updateReqVO, updateReqVO.getResultNo());

        // 保存排除门店
        saveDistributeNineExcludeStore(updateReqVO, updateReqVO.getResultNo());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDistributeNineResult(Integer id) {
        // 校验存在
        DistributeNineResultDO resultDO = validateDistributeNineResultExists(id);
        // 删除九点配主表
        distributeNineResultMapper.deleteById(id);
        // 删除九点配结果明细表
        distributeNineResultDetailsMapper.delete(DistributeNineResultDetailsDO::getResultNo, resultDO.getResultNo());
        // 删除批量调整商品表
        distributeNineModifyProductMapper.delete(DistributeNineModifyProductDO::getResultNo, resultDO.getResultNo());
        // 删除排除门店表
        distributeNineExcludeStoreMapper.delete(DistributeNineExcludeStoreDO::getResultNo, resultDO.getResultNo());
    }

    private DistributeNineResultDO validateDistributeNineResultExists(Integer id) {
        DistributeNineResultDO resultDO = distributeNineResultMapper.selectById(id);
        if (resultDO == null) {
            throw exception(DISTRIBUTE_NINE_RESULT_NOT_EXISTS);
        }
        return resultDO;
    }

    @Override
    public DistributeNineResultRespVO getDistributeNineResult(Integer id) {
        PageResult<DistributeNineResultRespVO> result = this.getDistributeNineResultPage(new DistributeNineResultPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())) {
            return null;
        }
        DistributeNineResultRespVO respVO = result.getList().get(0);
        List<DistributeNineResultDetailsRespVO> detailsRespVOList = distributeNineResultDetailsService.getDistributeNineResultDetailsList(
                new DistributeNineResultDetailsReqVO().setResultNo(respVO.getResultNo()));
        List<DistributeNineModifyProductRespVO> productRespVOList = distributeNineModifyProductService.getDistributeNineModifyProductList(
                new DistributeNineModifyProductReqVO().setResultNo(respVO.getResultNo()));
        List<DistributeNineExcludeStoreRespVO> storeRespVOList = distributeNineExcludeStoreService.getDistributeNineExcludeStoreList(
                new DistributeNineExcludeStoreReqVO().setResultNo(respVO.getResultNo()));
        respVO.setDetailsRespVOList(detailsRespVOList);
        respVO.setProductRespVOList(productRespVOList);
        respVO.setStoreRespVOList(storeRespVOList);
        return respVO;
    }

    @Override
    public PageResult<DistributeNineResultRespVO> getDistributeNineResultPage(DistributeNineResultPageReqVO pageReqVO) {
        PageResult<DistributeNineResultDO> pageResult = distributeNineResultMapper.selectPage(pageReqVO);
        List<DistributeNineResultRespVO> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(pageResult.getList())){
            result = BeanUtils.toBean(pageResult.getList(), DistributeNineResultRespVO.class);
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, DistributeNineResultRespVO::getCreator, DistributeNineResultRespVO::getUpdater, adminUserApi);
            for (DistributeNineResultRespVO distributeNineResultRespVO : result) {
                distributeNineResultRespVO.setCreator(userInfoMap.get(Long.valueOf(distributeNineResultRespVO.getCreator())));
                distributeNineResultRespVO.setUpdater(userInfoMap.get(Long.valueOf(distributeNineResultRespVO.getUpdater())));
            }
        }
        return new PageResult<>(result, pageResult.getTotal());
    }

}