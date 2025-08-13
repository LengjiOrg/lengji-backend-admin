package cn.iocoder.yudao.module.pss.dal.mysql.supplierattachment;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.supplierattachment.SupplierAttachmentDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.Map;

/**
 * SupplierAttachmentMapper
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Mapper
public interface SupplierAttachmentMapper extends BaseMapperX<SupplierAttachmentDO> {

    Map<String, Date> getAllExprireDate();
}
