package cn.iocoder.yudao.module.pss.service.productionpot;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionpot.ProductionPotDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionpotdetails.ProductionPotDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productionpot.ProductionPotMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productionpotdetails.ProductionPotDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.productionpotdetails.ProductionPotDetailsService;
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
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCTION_POT_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 生产计划凑锅 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductionPotServiceImpl implements ProductionPotService {

    @Resource
    private ProductionPotMapper productionPotMapper;

    @Resource
    private ProductionPotDetailsService productionPotDetailsService;

    @Resource
    private ProductionPotDetailsMapper productionPotDetailsMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createProductionPot(ProductionPotSaveReqVO createReqVO) {
        // 插入生产计划凑锅主表
        ProductionPotDO productionPot = BeanUtils.toBean(createReqVO, ProductionPotDO.class);
        String productionNo = pssNoRedisDao.generate(PssNoRedisDao.PRODUCTION_POT_NO_PREFIX, "");
        productionPot.setProductionNo(productionNo);
        productionPot.setState(PssStateEnum.UNSUBMITTED.getState());
        productionPotMapper.insert(productionPot);

        // 插入生产计划凑锅明细
        saveProductionPotDetails(createReqVO, productionNo);

        // 返回
        return productionPot.getId();
    }

    private void saveProductionPotDetails(ProductionPotSaveReqVO createReqVO, String productionNo) {
        List<ProductionPotDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        if (CollUtil.isNotEmpty(detailsList)){
            List<ProductionPotDetailsDO> detailsDOList = BeanUtils.toBean(detailsList, ProductionPotDetailsDO.class, item -> {
                item.setProductionNo(productionNo);
                item.setId(null);
            });
            productionPotDetailsMapper.insertBatch(detailsDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductionPot(ProductionPotSaveReqVO updateReqVO) {
        // 校验存在
        ProductionPotDO productionPotDO = validateProductionPotExists(updateReqVO.getId());
        // 更新
        ProductionPotDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPotDO.class);
        productionPotMapper.updateById(updateObj);

        // 删除旧数据
        productionPotDetailsMapper.delete(ProductionPotDetailsDO::getProductionNo, productionPotDO.getProductionNo());

        // 插入新数据
        saveProductionPotDetails(updateReqVO, productionPotDO.getProductionNo());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProductionPot(Integer id) {
        // 校验存在
        ProductionPotDO productionPotDO = validateProductionPotExists(id);
        // 删除
        productionPotMapper.deleteById(id);
        // 删除生产计划凑锅明细
        productionPotDetailsMapper.delete(ProductionPotDetailsDO::getProductionNo, productionPotDO.getProductionNo());
    }

    private ProductionPotDO validateProductionPotExists(Integer id) {
        ProductionPotDO productionPotDO = productionPotMapper.selectById(id);
        if (productionPotDO == null) {
            throw exception(PRODUCTION_POT_NOT_EXISTS);
        }
        return productionPotDO;
    }

    @Override
    public ProductionPotRespVO getProductionPot(Integer id) {
        PageResult<ProductionPotRespVO> result = this.getProductionPotPage(new ProductionPotPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        ProductionPotRespVO respVo = result.getList().get(0);
        List<ProductionPotDetailsRespVO> detailsRespVOList = productionPotDetailsService.getProductionPotDetailsList(new ProductionPotDetailsReqVO().setProductionNo(respVo.getProductionNo()));
        respVo.setDetailsRespVOList(detailsRespVOList);
        return respVo;
    }

    @Override
    public PageResult<ProductionPotRespVO> getProductionPotPage(ProductionPotPageReqVO pageReqVO) {
        PageResult<ProductionPotDO> pageResult = productionPotMapper.selectPage(pageReqVO);
        List<ProductionPotRespVO> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(pageResult.getList())){
            result = BeanUtils.toBean(pageResult.getList(), ProductionPotRespVO.class);
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, ProductionPotRespVO::getCreator, ProductionPotRespVO::getUpdater, adminUserApi);
            for (ProductionPotRespVO respVO : result) {
                respVO.setStateName(PssStateEnum.getByState(respVO.getState()));
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return new PageResult<>(result, pageResult.getTotal());
    }

    @Override
    public void submitProductionPot(Integer id) {
        LambdaUpdateWrapper<ProductionPotDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductionPotDO::getState, PssStateEnum.SUBMITTED.getState())
                .eq(ProductionPotDO::getId, id);
        productionPotMapper.update(updateWrapper);
    }

    @Override
    public void recallProductionPot(Integer id) {
        LambdaUpdateWrapper<ProductionPotDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductionPotDO::getState, PssStateEnum.UNSUBMITTED.getState())
                .eq(ProductionPotDO::getId, id);
        productionPotMapper.update(updateWrapper);
    }

}