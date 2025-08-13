package cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordRespVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 出入库明细记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InboundOutboundRecordMapper extends BaseMapperX<InboundOutboundRecordDO> {

    IPage<InboundOutboundRecordRespVO> selectPage(IPage<?> page, @Param("query") InboundOutboundRecordPageReqVO pageReqVO);


}