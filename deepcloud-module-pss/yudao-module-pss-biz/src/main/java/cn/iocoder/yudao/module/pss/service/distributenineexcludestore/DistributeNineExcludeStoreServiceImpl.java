package cn.iocoder.yudao.module.pss.service.distributenineexcludestore;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineexcludestore.DistributeNineExcludeStoreDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineexcludestore.DistributeNineExcludeStoreMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_NINE_EXCLUDE_STORE_NOT_EXISTS;

/**
 * 九点配排除门店 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeNineExcludeStoreServiceImpl implements DistributeNineExcludeStoreService {

    @Resource
    private DistributeNineExcludeStoreMapper distributeNineExcludeStoreMapper;

    @Override
    public Integer createDistributeNineExcludeStore(DistributeNineExcludeStoreSaveReqVO createReqVO) {
        // 插入
        DistributeNineExcludeStoreDO distributeNineExcludeStoreCode = BeanUtils.toBean(createReqVO, DistributeNineExcludeStoreDO.class);
        distributeNineExcludeStoreMapper.insert(distributeNineExcludeStoreCode);
        // 返回
        return distributeNineExcludeStoreCode.getId();
    }

    @Override
    public void updateDistributeNineExcludeStore(DistributeNineExcludeStoreSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeNineExcludeStoreExists(updateReqVO.getId());
        // 更新
        DistributeNineExcludeStoreDO updateObj = BeanUtils.toBean(updateReqVO, DistributeNineExcludeStoreDO.class);
        distributeNineExcludeStoreMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributeNineExcludeStore(Integer id) {
        // 校验存在
        validateDistributeNineExcludeStoreExists(id);
        // 删除
        distributeNineExcludeStoreMapper.deleteById(id);
    }

    private void validateDistributeNineExcludeStoreExists(Integer id) {
        if (distributeNineExcludeStoreMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_NINE_EXCLUDE_STORE_NOT_EXISTS);
        }
    }

    @Override
    public DistributeNineExcludeStoreRespVO getDistributeNineExcludeStore(Integer id) {
        List<DistributeNineExcludeStoreRespVO> result = this.getDistributeNineExcludeStoreList(new DistributeNineExcludeStoreReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<DistributeNineExcludeStoreRespVO> getDistributeNineExcludeStoreList(DistributeNineExcludeStoreReqVO reqVO) {
        MPJLambdaWrapperX<DistributeNineExcludeStoreDO> wrapper = new MPJLambdaWrapperX<DistributeNineExcludeStoreDO>()
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeNineExcludeStoreDO::getStoreCode)
                .eqIfPresent(DistributeNineExcludeStoreDO::getId, reqVO.getId())
                .eqIfPresent(DistributeNineExcludeStoreDO::getResultNo, reqVO.getResultNo())
                .likeIfPresent(DistributeNineExcludeStoreDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                .selectAll(DistributeNineExcludeStoreDO.class)
                .selectAs(StoreInfoDO::getStoreName, DistributeNineExcludeStoreRespVO::getStoreName);
        return distributeNineExcludeStoreMapper.selectJoinList(DistributeNineExcludeStoreRespVO.class, wrapper);
    }

}