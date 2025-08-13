package cn.iocoder.yudao.module.pss.service.supplier;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.infra.api.file.FileApi;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.supplier.SupplierDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.supplierattachment.SupplierAttachmentDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.suppliercontact.SupplierContactDO;
import cn.iocoder.yudao.module.pss.dal.mysql.supplier.SupplierMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.supplierattachment.SupplierAttachmentMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.suppliercontact.SupplierContactMapper;
import cn.iocoder.yudao.module.pss.enums.*;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.SUPPLIER_CODE_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.SUPPLIER_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * @author Administrator
 * @date 2025/5/19 11:19
 */
@Service
public class SupplierServiceImpl implements SupplierService {

    @Resource
    private SupplierMapper supplierMapper;

    @Resource
    private FileApi fileApi;

    @Resource
    private SupplierContactMapper supplierContactMapper;

    @Resource
    private SupplierAttachmentMapper supplierAttachmentMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(SupplierAddBO supplierAddBO) {
        SupplierDO supplier = supplierMapper.selectOne(SupplierDO::getCode, supplierAddBO.getCode());
        if (supplier != null){
            throw exception(SUPPLIER_CODE_EXISTS);
        }
        SupplierDO supplierDO = BeanUtils.toBean(supplierAddBO, SupplierDO.class);
        supplierMapper.insert(supplierDO);
        if (CollUtil.isNotEmpty(supplierAddBO.getSupplierContactBOList())){
            List<SupplierContactDO> supplierContactDOList = BeanUtils.toBean(supplierAddBO.getSupplierContactBOList(), SupplierContactDO.class);
            supplierContactDOList.forEach(item -> {
                item.setSupplierCode(supplierDO.getCode());
            });
            supplierContactMapper.insertBatch(supplierContactDOList);
        }
        List<SupplierAttachmentBO> attachmentBOList = supplierAddBO.getSupplierAttachmentBOList();
        if (CollUtil.isNotEmpty(attachmentBOList)){
            List<SupplierAttachmentDO> supplierAttachmentDOList = new ArrayList<>();
            for (SupplierAttachmentBO supplierAttachmentBO : attachmentBOList) {
                List<SupplierAttachmentInfoBO> attachmentInfoBOList = supplierAttachmentBO.getAttachmentInfoBOList();
                if (CollUtil.isNotEmpty(attachmentInfoBOList)){
                    for (SupplierAttachmentInfoBO supplierAttachmentInfoBO : attachmentInfoBOList) {
                        SupplierAttachmentDO supplierAttachmentDO = new SupplierAttachmentDO();
                        BeanUtils.copyProperties(supplierAttachmentInfoBO, supplierAttachmentDO);
                        supplierAttachmentDO.setSupplierCode(supplierDO.getCode());
                        supplierAttachmentDO.setQualificationName(supplierAttachmentBO.getQualificationName());
                        if (supplierAttachmentInfoBO.getAttachment() != null){
                            supplierAttachmentDO.setAttachment(Arrays.toString(supplierAttachmentInfoBO.getAttachment()));
                        }
                        supplierAttachmentDOList.add(supplierAttachmentDO);
                    }
                }
            }
            supplierAttachmentMapper.insertBatch(supplierAttachmentDOList);
        }
        return supplierDO.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(SupplierUpdateBO supplierUpdateBO) {
        SupplierDO supplierDO = validateSupplierExists(supplierUpdateBO.getId());
        supplierContactMapper.delete(SupplierContactDO::getSupplierCode, supplierDO.getCode());
        supplierAttachmentMapper.delete(SupplierAttachmentDO::getSupplierCode, supplierDO.getCode());
        if (CollUtil.isNotEmpty(supplierUpdateBO.getSupplierContactBOList())){
            List<SupplierContactDO> supplierContactDOList = BeanUtils.toBean(supplierUpdateBO.getSupplierContactBOList(), SupplierContactDO.class);
            supplierContactDOList.forEach(item -> {
                item.setSupplierCode(supplierDO.getCode());
            });
            supplierContactMapper.insertBatch(supplierContactDOList);
        }
        List<SupplierAttachmentBO> attachmentBOList = supplierUpdateBO.getSupplierAttachmentBOList();
        if (CollUtil.isNotEmpty(attachmentBOList)){
            List<SupplierAttachmentDO> supplierAttachmentDOList = new ArrayList<>();
            for (SupplierAttachmentBO supplierAttachmentBO : attachmentBOList) {
                List<SupplierAttachmentInfoBO> attachmentInfoBOList = supplierAttachmentBO.getAttachmentInfoBOList();
                if (CollUtil.isNotEmpty(attachmentInfoBOList)){
                    for (SupplierAttachmentInfoBO supplierAttachmentInfoBO : attachmentInfoBOList) {
                        SupplierAttachmentDO supplierAttachmentDO = new SupplierAttachmentDO();
                        BeanUtils.copyProperties(supplierAttachmentInfoBO, supplierAttachmentDO);
                        supplierAttachmentDO.setSupplierCode(supplierDO.getCode());
                        supplierAttachmentDO.setQualificationName(supplierAttachmentBO.getQualificationName());
                        if (supplierAttachmentInfoBO.getAttachment() != null){
                            supplierAttachmentDO.setAttachment(Arrays.toString(supplierAttachmentInfoBO.getAttachment()));
                        }
                        supplierAttachmentDOList.add(supplierAttachmentDO);
                    }
                }
            }
            supplierAttachmentMapper.insertBatch(supplierAttachmentDOList);
        }
        BeanUtils.copyProperties(supplierUpdateBO, supplierDO);
        supplierMapper.updateById(supplierDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        SupplierDO supplierDO = validateSupplierExists(id);
        supplierMapper.deleteById(id);
        supplierContactMapper.delete(SupplierContactDO::getSupplierCode, supplierDO.getCode());
    }

    @Override
    public SupplierVO getDetails(Long id) {
        SupplierDO supplierDO = validateSupplierExists(id);
        SupplierVO supplierVO = BeanUtils.toBean(supplierDO, SupplierVO.class);
        List<SupplierContactDO> supplierContactDOList = supplierContactMapper.selectList(SupplierContactDO::getSupplierCode, supplierDO.getCode());
        List<SupplierAttachmentDO> supplierAttachmentDOList = supplierAttachmentMapper.selectList(SupplierAttachmentDO::getSupplierCode, supplierDO.getCode());
        List<SupplierAttachmentVO> supplierAttachmentVOList = new ArrayList<>();
        if (CollUtil.isNotEmpty(supplierAttachmentDOList)){
            Map<String, List<SupplierAttachmentDO>> attachmentMap = supplierAttachmentDOList.stream().collect(Collectors.groupingBy(SupplierAttachmentDO::getQualificationName));
            for (Map.Entry<String, List<SupplierAttachmentDO>> entry : attachmentMap.entrySet()) {
                SupplierAttachmentVO supplierAttachmentVO = new SupplierAttachmentVO();
                supplierAttachmentVO.setQualificationName(entry.getKey());
                List<SupplierAttachmentInfoBO> infoBOList = new ArrayList<>();
                for (SupplierAttachmentDO supplierAttachmentDO : entry.getValue()) {
                    SupplierAttachmentInfoBO supplierAttachmentInfoBO = BeanUtils.toBean(supplierAttachmentDO, SupplierAttachmentInfoBO.class);
                    supplierAttachmentInfoBO.setAttachment(new String[0]);
                    String attachment = supplierAttachmentDO.getAttachment().substring(1, supplierAttachmentDO.getAttachment().length() - 1);
                    if (StringUtils.isNotEmpty(attachment)){
                        supplierAttachmentInfoBO.setAttachment(attachment.split(","));
                    }
                    infoBOList.add(supplierAttachmentInfoBO);
                }
                supplierAttachmentVO.setAttachmentInfoBOList(infoBOList);
                supplierAttachmentVOList.add(supplierAttachmentVO);
            }
        }
        supplierVO.setSupplierAttachmentVOList(supplierAttachmentVOList);
        supplierVO.setSupplierContactVOList(BeanUtils.toBean(supplierContactDOList, SupplierContactVO.class));
        return supplierVO;
    }

    @Override
    public PageResult<SupplierDetailsVO> selectPage(SupplierQuery supplierQuery) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<SupplierDetailsVO> page = new Page<>(supplierQuery.getPageNo(), supplierQuery.getPageSize());

        // 执行分页查询
        IPage<SupplierDetailsVO> result = supplierContactMapper.selectPage(page, supplierQuery);

        List<SupplierDetailsVO> records = result.getRecords();
        if (CollUtil.isNotEmpty(records)){
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(records, SupplierDetailsVO::getCreator, SupplierDetailsVO::getUpdater, adminUserApi);
            records.forEach(item -> {
                item.setTypeName(SupplierTypeEnum.getByState(item.getType()));
                item.setCategoryName(SupplierCategoryEnum.getDescriptions(item.getCategory()));
                item.setIsActiveName(SupplierActiveEnum.getByState(item.getIsActive()));
                item.setPropertyName(SupplierPropertyEnum.getDescriptions(item.getProperty()));
                item.setInboundConfigName(InboundConfigEnum.getByState(item.getInboundConfig()));
                item.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
                item.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
            });
        }

        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<SupplierDetailsVO> selectWithoutPage(SupplierQuery supplierQuery) {
        List<SupplierDetailsVO> supplierDetailsVOList = supplierContactMapper.selectWithoutPage(supplierQuery);
        if (CollUtil.isEmpty(supplierDetailsVOList)){
            return new ArrayList<>();
        }
        supplierDetailsVOList.forEach(item -> {
            item.setTypeName(SupplierTypeEnum.getByState(item.getType()));
            item.setCategoryName(SupplierCategoryEnum.getDescriptions(item.getCategory()));
            item.setIsActiveName(SupplierActiveEnum.getByState(item.getIsActive()));
            item.setPropertyName(SupplierPropertyEnum.getDescriptions(item.getProperty()));
            item.setInboundConfigName(InboundConfigEnum.getByState(item.getInboundConfig()));
        });
        return supplierDetailsVOList;
    }

    @Override
    public List<SupplierVO> selectList(SupplierAddBO reqBo) {
        return supplierMapper.selectList(new LambdaQueryWrapperX<SupplierDO>()
                .likeIfPresent(SupplierDO::getCode, reqBo.getCode())
                .likeIfPresent(SupplierDO::getName, reqBo.getName())
                .eqIfPresent(SupplierDO::getCategory, reqBo.getCategory())
                .eqIfPresent(SupplierDO::getType, reqBo.getType())
                .eqIfPresent(SupplierDO::getIsActive, reqBo.getIsActive())
                .eqIfPresent(SupplierDO::getProperty, reqBo.getProperty())
                .eqIfPresent(SupplierDO::getInboundConfig, reqBo.getInboundConfig()))
                .stream()
                .map(supplier -> BeanUtils.toBean(supplier, SupplierVO.class))
                .collect(Collectors.toList());
    }

    private SupplierDO validateSupplierExists(Long id) {
        SupplierDO supplierDO = supplierMapper.selectById(id);
        if (supplierDO == null) {
            throw exception(SUPPLIER_NOT_EXISTS);
        }
        return supplierDO;
    }
}
