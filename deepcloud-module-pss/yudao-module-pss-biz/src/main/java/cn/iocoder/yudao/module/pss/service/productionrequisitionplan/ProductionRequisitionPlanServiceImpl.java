package cn.iocoder.yudao.module.pss.service.productionrequisitionplan;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionrequisitionplan.ProductionRequisitionPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionrequisitionplandetails.ProductionRequisitionPlanDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productionrequisitionplan.ProductionRequisitionPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productionrequisitionplandetails.ProductionRequisitionPlanDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.productionrequisitionplandetails.ProductionRequisitionPlanDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCTION_REQUISITION_PLAN_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;


/**
 * 原材料领用计划 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductionRequisitionPlanServiceImpl implements ProductionRequisitionPlanService {

    @Resource
    private ProductionRequisitionPlanMapper productionRequisitionPlanMapper;

    @Resource
    private ProductionRequisitionPlanDetailsService productionRequisitionPlanDetailsService;

    @Resource
    private ProductionRequisitionPlanDetailsMapper productionRequisitionPlanDetailsMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createProductionRequisitionPlan(ProductionRequisitionPlanSaveReqVO createReqVO) {
        // 插入原材料领用计划主表
        ProductionRequisitionPlanDO productionRequisitionPlan = BeanUtils.toBean(createReqVO, ProductionRequisitionPlanDO.class);
        String requisitionNo = pssNoRedisDao.generate(PssNoRedisDao.REQUISITION_NO_PREFIX, "");
        productionRequisitionPlan.setRequisitionNo(requisitionNo);
        productionRequisitionPlan.setState(PssStateEnum.UNSUBMITTED.getState());
        productionRequisitionPlanMapper.insert(productionRequisitionPlan);

        // 插入原材料领用计划明细
        saveProductionRequisitionPlanDetails(createReqVO, requisitionNo);

        // 返回
        return productionRequisitionPlan.getId();
    }

    private void saveProductionRequisitionPlanDetails(ProductionRequisitionPlanSaveReqVO createReqVO, String requisitionNo) {
        List<ProductionRequisitionPlanDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        if (CollUtil.isNotEmpty(detailsList)){
            List<ProductionRequisitionPlanDetailsDO> detailsDOList = BeanUtils.toBean(detailsList, ProductionRequisitionPlanDetailsDO.class, item -> {
                item.setRequisitionNo(requisitionNo);
                item.setId(null);
            });
            productionRequisitionPlanDetailsMapper.insertBatch(detailsDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductionRequisitionPlan(ProductionRequisitionPlanSaveReqVO updateReqVO) {
        // 校验存在
        ProductionRequisitionPlanDO productionRequisitionPlanDO = validateProductionRequisitionPlanExists(updateReqVO.getId());
        // 更新
        ProductionRequisitionPlanDO updateObj = BeanUtils.toBean(updateReqVO, ProductionRequisitionPlanDO.class);
        productionRequisitionPlanMapper.updateById(updateObj);

        // 删除旧数据
        productionRequisitionPlanDetailsMapper.delete(ProductionRequisitionPlanDetailsDO::getRequisitionNo, productionRequisitionPlanDO.getRequisitionNo());

        // 插入新数据
        saveProductionRequisitionPlanDetails(updateReqVO, productionRequisitionPlanDO.getRequisitionNo());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProductionRequisitionPlan(Integer id) {
        // 校验存在
        ProductionRequisitionPlanDO productionRequisitionPlanDO = validateProductionRequisitionPlanExists(id);
        // 删除
        productionRequisitionPlanMapper.deleteById(id);
        // 删除原材料领用计划明细
        productionRequisitionPlanDetailsMapper.delete(ProductionRequisitionPlanDetailsDO::getRequisitionNo, productionRequisitionPlanDO.getRequisitionNo());
    }

    private ProductionRequisitionPlanDO validateProductionRequisitionPlanExists(Integer id) {
        ProductionRequisitionPlanDO productionRequisitionPlanDO = productionRequisitionPlanMapper.selectById(id);
        if (productionRequisitionPlanDO == null) {
            throw exception(PRODUCTION_REQUISITION_PLAN_NOT_EXISTS);
        }
        return productionRequisitionPlanDO;
    }

    @Override
    public ProductionRequisitionPlanRespVO getProductionRequisitionPlan(Integer id) {
        PageResult<ProductionRequisitionPlanRespVO> result = this.getProductionRequisitionPlanPage(new ProductionRequisitionPlanPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        ProductionRequisitionPlanRespVO respVo = result.getList().get(0);
        List<ProductionRequisitionPlanDetailsRespVO> detailsRespVOList = productionRequisitionPlanDetailsService.getProductionRequisitionPlanDetailsList(new ProductionRequisitionPlanDetailsReqVO().setRequisitionNo(respVo.getRequisitionNo()));
        respVo.setDetailsRespVOList(detailsRespVOList);
        return respVo;
    }

    @Override
    public PageResult<ProductionRequisitionPlanRespVO> getProductionRequisitionPlanPage(ProductionRequisitionPlanPageReqVO pageReqVO) {
        PageResult<ProductionRequisitionPlanDO> pageResult = productionRequisitionPlanMapper.selectPage(pageReqVO);
        List<ProductionRequisitionPlanRespVO> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(pageResult.getList())){
            result = BeanUtils.toBean(pageResult.getList(), ProductionRequisitionPlanRespVO.class);
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, ProductionRequisitionPlanRespVO::getCreator, ProductionRequisitionPlanRespVO::getUpdater, adminUserApi);
            for (ProductionRequisitionPlanRespVO respVO : result) {
                respVO.setStateName(PssStateEnum.getByState(respVO.getState()));
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return new PageResult<>(result, pageResult.getTotal());
    }

    @Override
    public void submitProductionRequisitionPlan(Integer id) {
        LambdaUpdateWrapper<ProductionRequisitionPlanDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductionRequisitionPlanDO::getState, PssStateEnum.SUBMITTED.getState())
                .eq(ProductionRequisitionPlanDO::getId, id);
        productionRequisitionPlanMapper.update(updateWrapper);
    }

    @Override
    public void recallProductionRequisitionPlan(Integer id) {
        LambdaUpdateWrapper<ProductionRequisitionPlanDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductionRequisitionPlanDO::getState, PssStateEnum.UNSUBMITTED.getState())
                .eq(ProductionRequisitionPlanDO::getId, id);
        productionRequisitionPlanMapper.update(updateWrapper);
    }

}