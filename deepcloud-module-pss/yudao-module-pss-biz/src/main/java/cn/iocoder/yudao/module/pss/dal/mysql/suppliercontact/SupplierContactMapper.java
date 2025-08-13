package cn.iocoder.yudao.module.pss.dal.mysql.suppliercontact;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.suppliercontact.SupplierContactDO;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierQuery;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierDetailsVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * SupplierContactMapper
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Mapper
public interface SupplierContactMapper extends BaseMapperX<SupplierContactDO> {

    IPage<SupplierDetailsVO> selectPage(IPage<SupplierDetailsVO> page, @Param("query") SupplierQuery supplierQuery);

    List<SupplierDetailsVO> selectWithoutPage(@Param("query") SupplierQuery supplierQuery);
}
