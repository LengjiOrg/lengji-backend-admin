package cn.iocoder.yudao.module.pss.service.storeinfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.StoreInfoGetRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.StoreInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.StoreInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.StoreInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 门店信息 Service 接口
 *
 * @author 超级管理员
 */
public interface StoreInfoService {

    /**
     * 创建门店信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStoreInfo(@Valid StoreInfoSaveReqVO createReqVO);

    /**
     * 更新门店信息
     *
     * @param updateReqVO 更新信息
     */
    void updateStoreInfo(@Valid StoreInfoSaveReqVO updateReqVO);

    /**
     * 删除门店信息
     *
     * @param id 编号
     */
    void deleteStoreInfo(Long id);

    /**
     * 获得门店信息
     *
     * @param id 编号
     * @return 门店信息
     */
    StoreInfoGetRespVO getStoreInfo(Long id);

    /**
     * 获得门店信息分页
     *
     * @param pageReqVO 分页查询
     * @return 门店信息分页
     */
    PageResult<StoreInfoRespVO> getStoreInfoPage(StoreInfoPageReqVO pageReqVO);
    /**
     * 获取门店信息泪飙
     */
    List<StoreInfoDO> getStoreInfoList();

}