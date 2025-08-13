package cn.iocoder.yudao.module.pss.dal.mysql.materialdayend;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend.MaterialDayEndDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仓库日盘点记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface MaterialDayEndMapper extends BaseMapperX<MaterialDayEndDO> {

    /**
     * 已分组+仓库维度进行分页查询
     *
     * @param page
     * @param pageReqVO
     * @return
     */
    IPage<MaterialDayEndRespVO> selectByPageInfo(IPage<?> page, @Param("query") MaterialDayEndPageReqVO pageReqVO);

    /**
     * 根据endDateList 和 wareHouseCodeList 查询所有日盘点
     *
     * @param endDateList
     * @param wareHouseCodeList
     * @return
     */
    List<MaterialDayEndRespVO> selectListByInfo(@Param("endDateList") List<String> endDateList, @Param("wareHouseCodeList") List<String> wareHouseCodeList);
}