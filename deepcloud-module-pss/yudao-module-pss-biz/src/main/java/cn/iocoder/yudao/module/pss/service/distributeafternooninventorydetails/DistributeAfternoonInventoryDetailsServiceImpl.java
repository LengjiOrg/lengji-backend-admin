package cn.iocoder.yudao.module.pss.service.distributeafternooninventorydetails;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsScaleReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventory.DistributeAfternoonInventoryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventorydetails.DistributeAfternoonInventoryDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternooninventory.DistributeAfternoonInventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternooninventorydetails.DistributeAfternoonInventoryDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productinfo.ProductInfoMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_AFTERNOON_INVENTORY_DETAILS_NOT_EXISTS;

/**
 * 午配库存明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeAfternoonInventoryDetailsServiceImpl implements DistributeAfternoonInventoryDetailsService {

    @Resource
    private DistributeAfternoonInventoryDetailsMapper distributeAfternoonInventoryDetailsMapper;

    @Resource
    private DistributeAfternoonInventoryMapper distributeAfternoonInventoryMapper;

    @Resource
    private ProductInfoMapper productInfoMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Override
    public void updateDistributeAfternoonInventoryDetails(DistributeAfternoonInventoryDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeAfternoonInventoryDetailsExists(updateReqVO.getId());
        // 更新
        DistributeAfternoonInventoryDetailsDO updateObj = BeanUtils.toBean(updateReqVO, DistributeAfternoonInventoryDetailsDO.class);
        distributeAfternoonInventoryDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributeAfternoonInventoryDetails(DistributeAfternoonInventoryDetailsReqVO reqVO) {
        // 校验存在
        DistributeAfternoonInventoryDetailsDO distributeAfternoonInventoryDetailsDO = validateDistributeAfternoonInventoryDetailsExists(reqVO.getId());
        // 删除午配库存明细
        distributeAfternoonInventoryDetailsMapper.deleteById(reqVO.getId());
        // 更新午配库存的午配库存合计金额
        LambdaUpdateWrapper<DistributeAfternoonInventoryDO> updateWrapper = new LambdaUpdateWrapper<DistributeAfternoonInventoryDO>()
                .set(DistributeAfternoonInventoryDO::getAfternoonInventoryTotalAmount, reqVO.getAfternoonInventoryTotalAmount())
                .eq(DistributeAfternoonInventoryDO::getInventoryNo, distributeAfternoonInventoryDetailsDO.getInventoryNo());
        distributeAfternoonInventoryMapper.update(updateWrapper);
    }

    private DistributeAfternoonInventoryDetailsDO validateDistributeAfternoonInventoryDetailsExists(Integer id) {
        DistributeAfternoonInventoryDetailsDO distributeAfternoonInventoryDetailsDO = distributeAfternoonInventoryDetailsMapper.selectById(id);
        if (distributeAfternoonInventoryDetailsDO == null) {
            throw exception(DISTRIBUTE_AFTERNOON_INVENTORY_DETAILS_NOT_EXISTS);
        }
        return distributeAfternoonInventoryDetailsDO;
    }

    @Override
    public List<DistributeAfternoonInventoryDetailsRespVO> getDistributeAfternoonInventoryDetailsList(DistributeAfternoonInventoryDetailsReqVO reqVO) {
        MPJLambdaWrapper<DistributeAfternoonInventoryDetailsDO> queryWrapper = new MPJLambdaWrapperX<DistributeAfternoonInventoryDetailsDO>()
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeAfternoonInventoryDetailsDO::getProductCode)
                .leftJoin(MaterialDO.class, MaterialDO::getCode, DistributeAfternoonInventoryDetailsDO::getProductCode)
                .eqIfPresent(DistributeAfternoonInventoryDetailsDO::getId, reqVO.getId())
                .eqIfPresent(DistributeAfternoonInventoryDetailsDO::getInventoryNo, reqVO.getInventoryNo())
                .likeIfPresent(DistributeAfternoonInventoryDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .selectAll(DistributeAfternoonInventoryDetailsDO.class)
                .selectAs(ProductInfoDO::getProductName, DistributeAfternoonInventoryDetailsRespVO::getProductName)
                .selectAs(MaterialDO::getUnitName, DistributeAfternoonInventoryDetailsRespVO::getUnitName);
        return distributeAfternoonInventoryDetailsMapper.selectJoinList(DistributeAfternoonInventoryDetailsRespVO.class, queryWrapper);
    }

    @Override
    public List<ProductRespVO> getProductList() {
        LambdaQueryWrapper<ProductInfoDO> queryWrapper = new LambdaQueryWrapperX<ProductInfoDO>()
                .eq(ProductInfoDO::getOffShelf, false)
                .orderByAsc(ProductInfoDO::getProductCode);
        return BeanUtils.toBean(productInfoMapper.selectList(queryWrapper), ProductRespVO.class);
    }

    @Override
    public void submitAfternoonInventory(DistributeAfternoonInventoryDetailsScaleReqVO reqVO) {
        String inventoryDate = reqVO.getInventoryDate();
        String productCode = reqVO.getProductCode();
        BigDecimal afternoonInventory = reqVO.getAfternoonInventory();
        List<ProductInfoDO> productInfoDOList = productInfoMapper.selectList();
        Map<String, BigDecimal> productPriceMap = productInfoDOList.stream().collect(Collectors.toMap(ProductInfoDO::getProductCode, ProductInfoDO::getSaleAmount));
        Map<String, BigDecimal> productReservedQuantityMap = productInfoDOList.stream().collect(Collectors.toMap(ProductInfoDO::getProductCode, ProductInfoDO::getReservedQuantity));
        BigDecimal saleAmount = productPriceMap.getOrDefault(productCode, BigDecimal.ZERO);
        BigDecimal reservedQuantity = productReservedQuantityMap.getOrDefault(productCode, BigDecimal.ZERO);
        DistributeAfternoonInventoryDO inventoryDO = distributeAfternoonInventoryMapper.selectOne(DistributeAfternoonInventoryDO::getInventoryDate, inventoryDate);
        if (inventoryDO == null){
            inventoryDO = new DistributeAfternoonInventoryDO();
            String inventoryNo = pssNoRedisDao.generate(PssNoRedisDao.AFTERNOON_INVENTORY_NO_PREFIX, "");
            inventoryDO.setInventoryNo(inventoryNo);
            inventoryDO.setInventoryDate(inventoryDate);
            inventoryDO.setAfternoonInventoryTotalAmount(afternoonInventory.multiply(saleAmount));
            distributeAfternoonInventoryMapper.insert(inventoryDO);
            DistributeAfternoonInventoryDetailsDO detailsDO = new DistributeAfternoonInventoryDetailsDO();
            detailsDO.setInventoryNo(inventoryNo);
            detailsDO.setProductCode(productCode);
            detailsDO.setSaleAmount(saleAmount);
            detailsDO.setAfternoonInventory(afternoonInventory);
            detailsDO.setReservedQuantity(reservedQuantity);
            detailsDO.setActualDistributeInventory(afternoonInventory.subtract(reservedQuantity));
            detailsDO.setAfternoonInventoryAmount(afternoonInventory.multiply(saleAmount));
            distributeAfternoonInventoryDetailsMapper.insert(detailsDO);
        }else {
            // 查询商品午配库存明细
            DistributeAfternoonInventoryDetailsDO detailsDO = distributeAfternoonInventoryDetailsMapper.selectOne(DistributeAfternoonInventoryDetailsDO::getInventoryNo, inventoryDO.getInventoryNo(),
                    DistributeAfternoonInventoryDetailsDO::getProductCode, productCode);
            if (detailsDO == null){
                detailsDO = new DistributeAfternoonInventoryDetailsDO();
                detailsDO.setInventoryNo(inventoryDO.getInventoryNo());
                detailsDO.setProductCode(productCode);
                detailsDO.setSaleAmount(saleAmount);
                detailsDO.setAfternoonInventory(afternoonInventory);
                detailsDO.setReservedQuantity(reservedQuantity);
                detailsDO.setActualDistributeInventory(afternoonInventory.subtract(reservedQuantity));
                detailsDO.setAfternoonInventoryAmount(afternoonInventory.multiply(saleAmount));
                distributeAfternoonInventoryDetailsMapper.insert(detailsDO);
                inventoryDO.setAfternoonInventoryTotalAmount(inventoryDO.getAfternoonInventoryTotalAmount().add(afternoonInventory.multiply(saleAmount)));
            }else {
                LambdaUpdateWrapper<DistributeAfternoonInventoryDetailsDO> updateWrapper = new LambdaUpdateWrapper<DistributeAfternoonInventoryDetailsDO>()
                        .set(DistributeAfternoonInventoryDetailsDO::getSaleAmount, saleAmount)
                        .set(DistributeAfternoonInventoryDetailsDO::getAfternoonInventory, afternoonInventory)
                        .set(DistributeAfternoonInventoryDetailsDO::getActualDistributeInventory, afternoonInventory.subtract(detailsDO.getReservedQuantity()))
                        .set(DistributeAfternoonInventoryDetailsDO::getAfternoonInventoryAmount, afternoonInventory.multiply(saleAmount))
                        .eq(DistributeAfternoonInventoryDetailsDO::getId, detailsDO.getId());
                distributeAfternoonInventoryDetailsMapper.update(null, updateWrapper);
                inventoryDO.setAfternoonInventoryTotalAmount(inventoryDO.getAfternoonInventoryTotalAmount().subtract(detailsDO.getAfternoonInventoryAmount()).add(afternoonInventory.multiply(saleAmount)));
            }
            distributeAfternoonInventoryMapper.updateById(inventoryDO);
        }
    }

}