package cn.iocoder.yudao.module.pss.service.materialdayend;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.dayendmaterialgroup.DayEndMaterialGroupDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage.GroupManageDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount.InventoryDayCountDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaysnapshot.InventoryDaySnapshotDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend.MaterialDayEndDO;
import cn.iocoder.yudao.module.pss.dal.mysql.dayendmaterialgroup.DayEndMaterialGroupMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.groupmanage.GroupManageMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventory.InventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaycount.InventoryDayCountMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaysnapshot.InventoryDaySnapshotMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialdayend.MaterialDayEndMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.alibaba.excel.util.DateUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_DAY_END_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 仓库日盘点记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class MaterialDayEndServiceImpl implements MaterialDayEndService {

    @Resource
    private MaterialDayEndMapper materialDayEndMapper;
    @Resource
    private DayEndMaterialGroupMapper dayEndMaterialGroupMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private InventoryMapper inventoryMapper;
    @Resource
    private MaterialDayEndManager materialDayEndManager;
    @Resource
    private GroupManageMapper groupManageMapper;
    @Resource
    private InventoryDayCountMapper inventoryDayCountMapper;
    @Resource
    private InventoryDaySnapshotMapper inventoryDaySnapshotMapper;
    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Override
    public Integer createMaterialDayEnd(MaterialDayEndSaveReqVO createReqVO) {
        // 插入
        MaterialDayEndDO materialDayEnd = BeanUtils.toBean(createReqVO, MaterialDayEndDO.class);
        materialDayEndMapper.insert(materialDayEnd);
        // 返回
        return materialDayEnd.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createMaterialDayEndByGroupName(MaterialDayEndReqVO materialDayEndReqVO) {
        log.info("用户开始盘点入参[{}]", JSONUtil.toJsonStr(materialDayEndReqVO));
        // 查询当前分组下所有需要盘点的仓库以及物料
        GroupManageDO groupManageDO = groupManageMapper.selectOne(GroupManageDO::getGroupName, materialDayEndReqVO.getGroupName());
        if (groupManageDO == null){
            return true;
        }
        materialDayEndReqVO.setGroupId(groupManageDO.getId());
        List<DayEndMaterialGroupDO> dayEndMaterialGroupAllList = dayEndMaterialGroupMapper.selectList(new LambdaQueryWrapper<>(DayEndMaterialGroupDO.class)
                .eq(DayEndMaterialGroupDO::getGroupId, groupManageDO.getId()));
        if (CollectionUtil.isEmpty(dayEndMaterialGroupAllList)) {
            log.info("当前[{}]分组下暂无仓库和物料", materialDayEndReqVO.getGroupName());
            return true;
        }
        List<MaterialDayEndDO> insertMaterialDayEndList = new ArrayList<>();
        List<InventoryDaySnapshotDO> insertInventoryDaySnapshotList = new ArrayList<>();
        // 当前分组下所有的库存No
        List<String> wareHouseNoList = dayEndMaterialGroupAllList.stream().map(DayEndMaterialGroupDO::getWarehouseNo).distinct().toList();

        log.info("当前[{}]分组下,共配置了有[{}]仓库,共[{}]个物料", materialDayEndReqVO.getGroupName(), wareHouseNoList.size(), dayEndMaterialGroupAllList.size());

        // key 仓库code value 对应DOList
        Map<String, List<DayEndMaterialGroupDO>> dayEndMaterialGroupMap = dayEndMaterialGroupAllList.stream().collect(Collectors.groupingBy(DayEndMaterialGroupDO::getWarehouseNo));
        // 初始化-当前业务日期  默认当前时间
        LocalDate businessDate = LocalDate.now();
        // 初始化-日盘截止日期 默认为当前时间-1
        LocalDate endDate = businessDate.plusDays(-1);

        // 从仓库维度开始进行日盘  可以减少查询库存查询的次数
        for (String wareHouseNo : wareHouseNoList) {
            // 获取当前仓库下实时库存
            Map<String, List<InventoryRespVO>> inventoryRespMap = getInventoryRespMap(wareHouseNo);
            // 获取仓库下要盘点的物料
            List<DayEndMaterialGroupDO> dayEndMaterialGroupList = dayEndMaterialGroupMap.get(wareHouseNo);

            for (DayEndMaterialGroupDO dayEndMaterialGroupDO : dayEndMaterialGroupList) {
                // 取上一次（按照截止时间来）本仓库下某物料盘点数据
                MaterialDayEndDO beforeMaterialDayEnd = materialDayEndMapper.selectOne(new LambdaQueryWrapper<MaterialDayEndDO>()
                        .eq(MaterialDayEndDO::getMaterialCode, dayEndMaterialGroupDO.getMaterialCode())
                        .eq(MaterialDayEndDO::getWarehouseNo, dayEndMaterialGroupDO.getWarehouseNo())
                        .orderByDesc(MaterialDayEndDO::getEndDate)
                        .last("limit 1")
                );

                if (beforeMaterialDayEnd != null && beforeMaterialDayEnd.getEndDate() != null) {
                    // 新的数据 截止时间是之前截止时间+1  业务时间是截止时间+1
                    endDate = beforeMaterialDayEnd.getEndDate().plusDays(1);
                    businessDate = endDate.plusDays(1);
                }

                // 创建仓库日盘点记录
                insertMaterialDayEndList.add(getMaterialDayEndInfo(materialDayEndReqVO, dayEndMaterialGroupDO, businessDate, endDate));

                if (CollectionUtil.isNotEmpty(inventoryRespMap)) {
                    // 获取当前仓库库存数据
                    List<InventoryRespVO> inventoryList = inventoryRespMap.get(getInventoryRespMapKey(wareHouseNo, dayEndMaterialGroupDO.getMaterialCode()));
                    if (CollectionUtil.isNotEmpty(inventoryList)) {
                        for (InventoryRespVO inventoryRespVO : inventoryList) {
                            // 创建日盘点物料库存快照（物料批次维度）
                            insertInventoryDaySnapshotList.add(fillInventoryDaySnapshotInfo(inventoryRespVO, endDate, materialDayEndReqVO));
                        }
                    }
                }
            }
        }
        // 批量插入
        materialDayEndManager.insertMaterialDayEndAndSnapshot(insertMaterialDayEndList, insertInventoryDaySnapshotList);
        // 根据日盘点截止时间查询分组记录，如果所有分组均已开启日盘点，则生成节点库存盘点明细
        List<MaterialDayEndDO> materialDayEndDOList = materialDayEndMapper.selectList(MaterialDayEndDO::getEndDate, endDate);
        List<GroupManageDO> groupManageDOList = groupManageMapper.selectList();
        long count = materialDayEndDOList.stream().map(MaterialDayEndDO::getGroupId).distinct().count();
        if (count == groupManageDOList.size()) {
            // 插入节点库存盘点明细
            InventoryDayCountDO inventoryDayCountDO = new InventoryDayCountDO();
            inventoryDayCountDO.setEndDate(DateUtils.format(endDate, "yyyy-MM-dd"));
            inventoryDayCountDO.setPlanNo(pssNoRedisDao.generate(PssNoRedisDao.DAY_COUNT_NO_PREFIX, ""));
            inventoryDayCountMapper.insert(inventoryDayCountDO);
        }
        return true;
    }


    private Map<String, List<InventoryRespVO>> getInventoryRespMap(String warehouseNo) {
        InventoryReqVO inventoryReqVO = new InventoryReqVO();
        inventoryReqVO.setWarehouseNo(warehouseNo);
        // 查询实时库存
        List<InventoryRespVO> inventoryList = inventoryMapper.getInventoryList(inventoryReqVO);
        if (CollectionUtil.isNotEmpty(inventoryList)) {
            return inventoryList.stream().collect(Collectors.groupingBy(item -> getInventoryRespMapKey(item.getWarehouseNo(), item.getMaterialCode())));
        }
        return null;
    }

    private String getInventoryRespMapKey(String warehouseNo, String materialCode) {
        return warehouseNo + "_" + materialCode;
    }

    @NotNull
    private MaterialDayEndDO getMaterialDayEndInfo(MaterialDayEndReqVO materialDayEndReqVO, DayEndMaterialGroupDO dayEndMaterialGroupDO, LocalDate businessDate, LocalDate endDate) {
        MaterialDayEndDO materialDayEnd = new MaterialDayEndDO();
        materialDayEnd.setMaterialCode(dayEndMaterialGroupDO.getMaterialCode());
        materialDayEnd.setWarehouseNo(dayEndMaterialGroupDO.getWarehouseNo());
        materialDayEnd.setOperationTime(LocalDateTime.now());
        materialDayEnd.setCreator(materialDayEndReqVO.getCreator());
        materialDayEnd.setUpdater(materialDayEndReqVO.getCreator());
        materialDayEnd.setScaleCode(materialDayEndReqVO.getScaleCode());
        materialDayEnd.setEndDate(endDate);
        materialDayEnd.setBusinessDate(businessDate);
        materialDayEnd.setGroupId(materialDayEndReqVO.getGroupId());
        return materialDayEnd;
    }

    @NotNull
    private InventoryDaySnapshotDO fillInventoryDaySnapshotInfo(InventoryRespVO inventoryRespVO, LocalDate endDate, MaterialDayEndReqVO materialDayEndReqVO) {
        InventoryDaySnapshotDO inventoryDaySnapshot = new InventoryDaySnapshotDO();
        inventoryDaySnapshot.setMaterialCode(inventoryRespVO.getMaterialCode());
        inventoryDaySnapshot.setWarehouseNo(inventoryRespVO.getWarehouseNo());
        inventoryDaySnapshot.setBatchNum(inventoryRespVO.getBatchNum());
        inventoryDaySnapshot.setPiecesQty(inventoryRespVO.getPiecesQty());
        inventoryDaySnapshot.setQuantity(inventoryRespVO.getQuantity());
        inventoryDaySnapshot.setOperationTime(LocalDateTime.now());
        inventoryDaySnapshot.setEndDate(endDate);
        inventoryDaySnapshot.setCreator(materialDayEndReqVO.getCreator());
        inventoryDaySnapshot.setUpdater(materialDayEndReqVO.getCreator());
        return inventoryDaySnapshot;
    }


    @Override
    public void updateMaterialDayEnd(MaterialDayEndSaveReqVO updateReqVO) {
        // 校验存在
        validateMaterialDayEndExists(updateReqVO.getId());
        // 更新
        MaterialDayEndDO updateObj = BeanUtils.toBean(updateReqVO, MaterialDayEndDO.class);
        materialDayEndMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialDayEnd(Integer id) {
        // 校验存在
        validateMaterialDayEndExists(id);
        // 删除
        materialDayEndMapper.deleteById(id);
    }

    private void validateMaterialDayEndExists(Integer id) {
        if (materialDayEndMapper.selectById(id) == null) {
            throw exception(MATERIAL_DAY_END_NOT_EXISTS);
        }
    }

    @Override
    public MaterialDayEndDO getMaterialDayEnd(Integer id) {
        return materialDayEndMapper.selectById(id);
    }

    @Override
    public PageResult<MaterialDayEndRespVO> getMaterialDayEndPage(MaterialDayEndPageReqVO pageReqVO) {
        IPage<MaterialDayEndRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        // 按照搜索条件对日盘进行分页-获取当前页面分组-仓库-物料
        IPage<MaterialDayEndRespVO> tempResultList = materialDayEndMapper.selectByPageInfo(page, pageReqVO);
        if (CollectionUtils.isEmpty(tempResultList.getRecords())) {
            log.info("无法获取到出入库记录");
            return new PageResult<>();
        }
        List<MaterialDayEndRespVO> records = tempResultList.getRecords();
        // 当前页面时间list
        List<String> endDateList = records.stream().map(MaterialDayEndRespVO::getEndDate).distinct().toList();
        // 当前页面仓库list
        List<String> wareHouseCodeList = records.stream().map(MaterialDayEndRespVO::getWarehouseNo).distinct().toList();
        // 通过时间和仓库查询当前页面所有信息
        List<MaterialDayEndRespVO> materialDayEndResps = materialDayEndMapper.selectListByInfo(endDateList, wareHouseCodeList);
        // 分组
        Map<String, List<MaterialDayEndRespVO>> materialMap = materialDayEndResps
                .stream().collect(Collectors.groupingBy(item -> getMaterialDayEndKey(item.getGroupName(), item.getWarehouseNo(), item.getEndDate())));
        // 获取用户信息
        Map<Long, String> userInfoMap = fetchUserInfoMap(materialDayEndResps, MaterialDayEndRespVO::getCreator, MaterialDayEndRespVO::getUpdater, adminUserApi);
        records.forEach(item -> {
            List<MaterialDayEndRespVO> materialDayEndRespList = materialMap.get(getMaterialDayEndKey(item.getGroupName(), item.getWarehouseNo(), item.getEndDate()));
            if (CollUtil.isNotEmpty(materialDayEndRespList)) {
                BeanUtil.copyProperties(materialDayEndRespList.get(0), item);
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            }
        });
        return new PageResult<>(records, tempResultList.getTotal());
    }

    private String getMaterialDayEndKey(String groupName, String warehouseNo, String endDate) {
        return groupName + "_" + warehouseNo + "_" + endDate;
    }


}