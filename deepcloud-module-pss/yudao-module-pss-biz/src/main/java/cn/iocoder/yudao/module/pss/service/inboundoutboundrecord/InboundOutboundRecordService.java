package cn.iocoder.yudao.module.pss.service.inboundoutboundrecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import jakarta.validation.Valid;

/**
 * 出入库明细记录 Service 接口
 *
 * @author 超级管理员
 */
public interface InboundOutboundRecordService {

    /**
     * 创建出入库明细记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInboundOutboundRecord(@Valid InboundOutboundRecordSaveReqVO createReqVO);

    /**
     * 更新出入库明细记录
     *
     * @param updateReqVO 更新信息
     */
    void updateInboundOutboundRecord(@Valid InboundOutboundRecordSaveReqVO updateReqVO);

    /**
     * 删除出入库明细记录
     *
     * @param id 编号
     */
    void deleteInboundOutboundRecord(Long id);

    /**
     * 获得出入库明细记录
     *
     * @param id 编号
     * @return 出入库明细记录
     */
    InboundOutboundRecordDO getInboundOutboundRecord(Long id);

    /**
     * 获得出入库明细记录分页
     *
     * @param pageReqVO 分页查询
     * @return 出入库明细记录分页
     */
    PageResult<InboundOutboundRecordRespVO> getInboundOutboundRecordPage(InboundOutboundRecordPageReqVO pageReqVO);

    /**
     * 执行出入库
     *
     * @param recordDO 出入库记录
     */
    void doInboundOutbound(InboundOutboundRecordDO recordDO);
}