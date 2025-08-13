package cn.iocoder.yudao.module.pss.service.inoutconfig;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inoutconfig.InOutConfigDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inoutconfig.InOutConfigMapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.IN_OUT_CONFIG_NOT_EXISTS;

/**
 * 入库即出库设置 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InOutConfigServiceImpl implements InOutConfigService {

    @Resource
    private InOutConfigMapper inOutConfigMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createInOutConfig(InOutConfigSaveReqVO createReqVO) {
        // 插入
        List<String> materialCodeList = createReqVO.getMaterialCodeList();
        List<InOutConfigDO> inOutConfigDOList = new ArrayList<>(materialCodeList.size());
        if (CollUtil.isNotEmpty(materialCodeList)){
            for (String materialCode : materialCodeList) {
                InOutConfigDO inOutConfigDO = InOutConfigDO.builder()
                        .materialCode(materialCode)
                        .build();
                inOutConfigDOList.add(inOutConfigDO);
            }
            inOutConfigMapper.insertBatch(inOutConfigDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInOutConfig(InOutConfigSaveReqVO updateReqVO) {
        inOutConfigMapper.delete(InOutConfigDO::getVersion, 0);
        createInOutConfig(updateReqVO);
    }

    @Override
    public void deleteInOutConfig(Integer id) {
        // 校验存在
        validateInOutConfigExists(id);
        // 删除
        inOutConfigMapper.deleteById(id);
    }

    private void validateInOutConfigExists(Integer id) {
        if (inOutConfigMapper.selectById(id) == null) {
            throw exception(IN_OUT_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public InOutConfigDO getInOutConfig(Integer id) {
        return inOutConfigMapper.selectById(id);
    }

    @Override
    public List<InOutConfigRespVO> getInOutConfigList(InOutConfigReqVO reqVO) {
        MPJLambdaWrapper<InOutConfigDO> queryWrapper = new MPJLambdaWrapperX<InOutConfigDO>()
                .leftJoin(MaterialDO.class, MaterialDO::getCode, InOutConfigDO::getMaterialCode)
                .eqIfPresent(InOutConfigDO::getMaterialCode, reqVO.getMaterialCode())
                .selectAs(InOutConfigDO::getMaterialCode, InOutConfigRespVO::getMaterialCode)
                .selectAs(MaterialDO::getName, InOutConfigRespVO::getMaterialName)
                .orderByAsc(InOutConfigDO::getId);
        return inOutConfigMapper.selectJoinList(InOutConfigRespVO.class, queryWrapper);
    }

}