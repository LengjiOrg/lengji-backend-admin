package cn.iocoder.yudao.module.pss.service.distributeafternooninventory;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventorySaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventory.DistributeAfternoonInventoryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventorydetails.DistributeAfternoonInventoryDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternooninventory.DistributeAfternoonInventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternooninventorydetails.DistributeAfternoonInventoryDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.service.distributeafternooninventorydetails.DistributeAfternoonInventoryDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_AFTERNOON_INVENTORY_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 午配库存 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeAfternoonInventoryServiceImpl implements DistributeAfternoonInventoryService {

    @Resource
    private DistributeAfternoonInventoryMapper distributeAfternoonInventoryMapper;

    @Resource
    private DistributeAfternoonInventoryDetailsService distributeAfternoonInventoryDetailsService;

    @Resource
    private DistributeAfternoonInventoryDetailsMapper distributeAfternoonInventoryDetailsMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createDistributeAfternoonInventory(DistributeAfternoonInventorySaveReqVO createReqVO) {
        String inventoryNo = pssNoRedisDao.generate(PssNoRedisDao.AFTERNOON_INVENTORY_NO_PREFIX, "");
        // 插入午配库存明细
        List<DistributeAfternoonInventoryDetailsSaveReqVO> details = createReqVO.getDetails();
        List<DistributeAfternoonInventoryDetailsDO> detailsDOList = BeanUtils.toBean(details, DistributeAfternoonInventoryDetailsDO.class, item -> item.setInventoryNo(inventoryNo));
        distributeAfternoonInventoryDetailsMapper.insert(detailsDOList);
        // 插入午配库存
        DistributeAfternoonInventoryDO distributeAfternoonInventory = BeanUtils.toBean(createReqVO, DistributeAfternoonInventoryDO.class);
        BigDecimal afternoonInventoryTotalAmount = detailsDOList.stream().map(DistributeAfternoonInventoryDetailsDO::getAfternoonInventoryAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        distributeAfternoonInventory.setInventoryNo(inventoryNo);
        distributeAfternoonInventory.setAfternoonInventoryTotalAmount(afternoonInventoryTotalAmount);
        distributeAfternoonInventoryMapper.insert(distributeAfternoonInventory);
        // 返回
        return distributeAfternoonInventory.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDistributeAfternoonInventory(DistributeAfternoonInventorySaveReqVO updateReqVO) {
        // 校验存在
        DistributeAfternoonInventoryDO distributeAfternoonInventoryDO = validateDistributeAfternoonInventoryExists(updateReqVO.getId());
        // 删除旧的午配库存明细
        distributeAfternoonInventoryDetailsMapper.delete(DistributeAfternoonInventoryDetailsDO::getInventoryNo, distributeAfternoonInventoryDO.getInventoryNo());
        // 保存新的午配库存明细
        List<DistributeAfternoonInventoryDetailsSaveReqVO> details = updateReqVO.getDetails();
        List<DistributeAfternoonInventoryDetailsDO> detailsDOList = BeanUtils.toBean(details, DistributeAfternoonInventoryDetailsDO.class, item -> item.setInventoryNo(distributeAfternoonInventoryDO.getInventoryNo()));
        distributeAfternoonInventoryDetailsMapper.insert(detailsDOList);
        // 更新午配库存
        BigDecimal afternoonInventoryTotalAmount = detailsDOList.stream().map(DistributeAfternoonInventoryDetailsDO::getAfternoonInventoryAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        LambdaUpdateWrapper<DistributeAfternoonInventoryDO> updateWrapper = new LambdaUpdateWrapper<DistributeAfternoonInventoryDO>()
                .set(DistributeAfternoonInventoryDO::getAfternoonInventoryTotalAmount, afternoonInventoryTotalAmount)
                .eq(DistributeAfternoonInventoryDO::getId, updateReqVO.getId());
        distributeAfternoonInventoryMapper.update(updateWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDistributeAfternoonInventory(Integer id) {
        // 校验存在
        DistributeAfternoonInventoryDO distributeAfternoonInventoryDO = validateDistributeAfternoonInventoryExists(id);
        // 删除午配库存明细
        distributeAfternoonInventoryDetailsMapper.delete(DistributeAfternoonInventoryDetailsDO::getInventoryNo, distributeAfternoonInventoryDO.getInventoryNo());
        // 删除午配库存
        distributeAfternoonInventoryMapper.deleteById(id);
    }

    private DistributeAfternoonInventoryDO validateDistributeAfternoonInventoryExists(Integer id) {
        DistributeAfternoonInventoryDO distributeAfternoonInventoryDO = distributeAfternoonInventoryMapper.selectById(id);
        if (distributeAfternoonInventoryDO == null) {
            throw exception(DISTRIBUTE_AFTERNOON_INVENTORY_NOT_EXISTS);
        }
        return distributeAfternoonInventoryDO;
    }

    @Override
    public DistributeAfternoonInventoryRespVO getDistributeAfternoonInventory(DistributeAfternoonInventoryDetailsReqVO reqVO) {
        PageResult<DistributeAfternoonInventoryRespVO> result = this.getDistributeAfternoonInventoryPage(new DistributeAfternoonInventoryPageReqVO().setId(reqVO.getId()));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        DistributeAfternoonInventoryRespVO respVO = result.getList().get(0);
        DistributeAfternoonInventoryDetailsReqVO detailsReqVO = new DistributeAfternoonInventoryDetailsReqVO()
                .setInventoryNo(respVO.getInventoryNo())
                .setProductCode(reqVO.getProductCode())
                .setProductName(reqVO.getProductName());
        respVO.setDetails(distributeAfternoonInventoryDetailsService.getDistributeAfternoonInventoryDetailsList(detailsReqVO));
        return respVO;
    }

    @Override
    public PageResult<DistributeAfternoonInventoryRespVO> getDistributeAfternoonInventoryPage(DistributeAfternoonInventoryPageReqVO pageReqVO) {
        PageResult<DistributeAfternoonInventoryRespVO> result = BeanUtils.toBean(distributeAfternoonInventoryMapper.selectPage(pageReqVO), DistributeAfternoonInventoryRespVO.class);
        if (CollUtil.isNotEmpty(result.getList())){
            List<DistributeAfternoonInventoryRespVO> list = result.getList();
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, DistributeAfternoonInventoryRespVO::getCreator, DistributeAfternoonInventoryRespVO::getUpdater, adminUserApi);
            for (DistributeAfternoonInventoryRespVO respVO : list) {
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return result;
    }

}