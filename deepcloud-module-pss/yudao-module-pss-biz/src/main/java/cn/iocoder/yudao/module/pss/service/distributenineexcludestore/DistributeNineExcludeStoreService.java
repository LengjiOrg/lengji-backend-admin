package cn.iocoder.yudao.module.pss.service.distributenineexcludestore;

import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 九点配排除门店 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeNineExcludeStoreService {

    /**
     * 创建九点配排除门店
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDistributeNineExcludeStore(@Valid DistributeNineExcludeStoreSaveReqVO createReqVO);

    /**
     * 更新九点配排除门店
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeNineExcludeStore(@Valid DistributeNineExcludeStoreSaveReqVO updateReqVO);

    /**
     * 删除九点配排除门店
     *
     * @param id 编号
     */
    void deleteDistributeNineExcludeStore(Integer id);

    /**
     * 获得九点配排除门店
     *
     * @param id 编号
     * @return 九点配排除门店
     */
    DistributeNineExcludeStoreRespVO getDistributeNineExcludeStore(Integer id);

    /**
     * 获得九点配排除门店列表
     *
     * @param reqVO 查询
     * @return 九点配排除门店列表
     */
    List<DistributeNineExcludeStoreRespVO> getDistributeNineExcludeStoreList(DistributeNineExcludeStoreReqVO reqVO);

}