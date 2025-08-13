package cn.iocoder.yudao.module.pss.dal.mysql.materialbatchinfo;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo.MaterialBatchInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 物料批次记录 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MaterialBatchInfoMapper extends BaseMapperX<MaterialBatchInfoDO> {

    List<Integer> getBatchIndexList(String materialCode);
}