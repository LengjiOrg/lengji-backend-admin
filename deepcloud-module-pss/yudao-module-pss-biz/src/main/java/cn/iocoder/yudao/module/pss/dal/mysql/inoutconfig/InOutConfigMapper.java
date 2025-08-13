package cn.iocoder.yudao.module.pss.dal.mysql.inoutconfig;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.inoutconfig.InOutConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 入库即出库设置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InOutConfigMapper extends BaseMapperX<InOutConfigDO> {

}