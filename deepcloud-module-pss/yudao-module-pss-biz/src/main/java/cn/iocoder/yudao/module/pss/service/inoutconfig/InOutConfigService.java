package cn.iocoder.yudao.module.pss.service.inoutconfig;

import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inoutconfig.InOutConfigDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 入库即出库设置 Service 接口
 *
 * @author 超级管理员
 */
public interface InOutConfigService {

    /**
     * 创建入库即出库设置
     *
     * @param createReqVO 创建信息
     */
    void createInOutConfig(@Valid InOutConfigSaveReqVO createReqVO);

    /**
     * 更新入库即出库设置
     *
     * @param updateReqVO 更新信息
     */
    void updateInOutConfig(@Valid InOutConfigSaveReqVO updateReqVO);

    /**
     * 删除入库即出库设置
     *
     * @param id 编号
     */
    void deleteInOutConfig(Integer id);

    /**
     * 获得入库即出库设置
     *
     * @param id 编号
     * @return 入库即出库设置
     */
    InOutConfigDO getInOutConfig(Integer id);

    /**
     * 获得入库即出库设置列表
     *
     * @param reqVO 查询
     * @return 入库即出库设置列表
     */
    List<InOutConfigRespVO> getInOutConfigList(InOutConfigReqVO reqVO);

}