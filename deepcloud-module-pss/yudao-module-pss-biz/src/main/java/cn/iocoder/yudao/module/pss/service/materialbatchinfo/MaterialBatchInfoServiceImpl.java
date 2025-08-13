package cn.iocoder.yudao.module.pss.service.materialbatchinfo;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo.MaterialBatchInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialbatchinfo.MaterialBatchInfoMapper;
import cn.iocoder.yudao.module.pss.enums.BatchEnableEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_BATCH_INFO_NOT_EXISTS;


/**
 * 物料批次记录 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class MaterialBatchInfoServiceImpl implements MaterialBatchInfoService {

    @Resource
    private MaterialBatchInfoMapper materialBatchInfoMapper;

    @Override
    public Long createMaterialBatchInfo(MaterialBatchInfoSaveReqVO createReqVO) {
        // 插入
        MaterialBatchInfoDO materialBatchInfo = BeanUtils.toBean(createReqVO, MaterialBatchInfoDO.class);
        materialBatchInfoMapper.insert(materialBatchInfo);
        // 返回
        return materialBatchInfo.getId();
    }

    @Override
    public void updateMaterialBatchInfo(MaterialBatchInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateMaterialBatchInfoExists(updateReqVO.getId());
        // 更新
        MaterialBatchInfoDO updateObj = BeanUtils.toBean(updateReqVO, MaterialBatchInfoDO.class);
        materialBatchInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialBatchInfo(Long id) {
        // 校验存在
        validateMaterialBatchInfoExists(id);
        // 删除
        materialBatchInfoMapper.deleteById(id);
    }

    private void validateMaterialBatchInfoExists(Long id) {
        if (materialBatchInfoMapper.selectById(id) == null) {
            throw exception(MATERIAL_BATCH_INFO_NOT_EXISTS);
        }
    }

    @Override
    public MaterialBatchInfoDO getMaterialBatchInfo(Long id) {
        return materialBatchInfoMapper.selectById(id);
    }

    @Override
    public PageResult<MaterialBatchInfoRespVO> getMaterialBatchInfoPage(MaterialBatchInfoPageReqVO pageReqVO) {
        MPJLambdaWrapperX<MaterialBatchInfoDO> wrapper = new MPJLambdaWrapperX<>();
        wrapper.leftJoin(MaterialDO.class, MaterialDO::getCode, MaterialBatchInfoDO::getMaterialCode)
                .likeIfPresent(MaterialBatchInfoDO::getMaterialCode, pageReqVO.getMaterialCode())
                .likeIfPresent(MaterialDO::getName, pageReqVO.getMaterialName())
                .likeIfPresent(MaterialBatchInfoDO::getBatchNum, pageReqVO.getBatchNum())
                .eqIfPresent(MaterialBatchInfoDO::getBatchIndex, pageReqVO.getBatchIndex())
                .eqIfPresent(MaterialBatchInfoDO::getIsActive, pageReqVO.getIsActive())
                .selectAll(MaterialBatchInfoDO.class)
                .selectAs(MaterialDO::getName, MaterialBatchInfoRespVO::getMaterialName);
        PageResult<MaterialBatchInfoRespVO> result = materialBatchInfoMapper.selectJoinPage(pageReqVO, MaterialBatchInfoRespVO.class, wrapper);
        if (CollUtil.isNotEmpty(result.getList())){
            for (MaterialBatchInfoRespVO respVO : result.getList()) {
                respVO.setIsActiveName(BatchEnableEnum.getByState(respVO.getIsActive()));
            }
        }
        return result;
    }

}