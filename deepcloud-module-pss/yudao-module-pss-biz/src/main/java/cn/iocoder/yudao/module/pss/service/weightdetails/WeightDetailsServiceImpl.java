package cn.iocoder.yudao.module.pss.service.weightdetails;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.weightdetails.WeightDetailsMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.WEIGHT_DETAILS_NOT_EXISTS;

/**
 * 称重明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class WeightDetailsServiceImpl implements WeightDetailsService {

    @Resource
    private WeightDetailsMapper weightDetailsMapper;

    @Override
    public Integer createWeightDetails(WeightDetailsSaveReqVO createReqVO) {
        // 插入
        WeightDetailsDO weightDetails = BeanUtils.toBean(createReqVO, WeightDetailsDO.class);
        weightDetailsMapper.insert(weightDetails);
        // 返回
        return weightDetails.getId();
    }

    @Override
    public void updateWeightDetails(WeightDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateWeightDetailsExists(updateReqVO.getId());
        // 更新
        WeightDetailsDO updateObj = BeanUtils.toBean(updateReqVO, WeightDetailsDO.class);
        weightDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteWeightDetails(Integer id) {
        // 校验存在
        validateWeightDetailsExists(id);
        // 删除
        weightDetailsMapper.deleteById(id);
    }

    private void validateWeightDetailsExists(Integer id) {
        if (weightDetailsMapper.selectById(id) == null) {
            throw exception(WEIGHT_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public WeightDetailsDO getWeightDetails(Integer id) {
        return weightDetailsMapper.selectById(id);
    }

    @Override
    public PageResult<WeightDetailsDO> getWeightDetailsPage(WeightDetailsPageReqVO pageReqVO) {
        if (!pageReqVO.getPageFlag()){
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        }
        return weightDetailsMapper.selectPage(pageReqVO);
    }

}