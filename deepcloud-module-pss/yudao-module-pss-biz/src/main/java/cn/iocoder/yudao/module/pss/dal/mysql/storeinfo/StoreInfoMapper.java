package cn.iocoder.yudao.module.pss.dal.mysql.storeinfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.StoreInfoAllRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.StoreInfoPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 门店信息 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface StoreInfoMapper extends BaseMapperX<StoreInfoDO> {

    default PageResult<StoreInfoDO> selectPage(StoreInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StoreInfoDO>()
                .eqIfPresent(StoreInfoDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                .geIfPresent(StoreInfoDO::getOpenTime, reqVO.getOpenStartTime())
                .leIfPresent(StoreInfoDO::getOpenTime, reqVO.getOpenEndTime())
                .geIfPresent(StoreInfoDO::getBeginTime, reqVO.getBeginStartTime())
                .leIfPresent(StoreInfoDO::getBeginTime, reqVO.getBeginEndTime())
                .eqIfPresent(StoreInfoDO::getCloseStore, reqVO.getCloseStore())
                .eqIfPresent(StoreInfoDO::getCalculateProportion, reqVO.getCalculateProportion())
                .eqIfPresent(StoreInfoDO::getStorePartition, reqVO.getStorePartition())
                .eqIfPresent(StoreInfoDO::getRegionManage, reqVO.getRegionManage())
                .eqIfPresent(StoreInfoDO::getEarlyLabel, reqVO.getEarlyLabel())
                .orderByDesc(StoreInfoDO::getId));
    }

    IPage<StoreInfoAllRespVO> selectInfoPage(IPage<?> page, @Param("query") StoreInfoPageReqVO pageReqVO);


}