package cn.iocoder.yudao.module.pss.service.supplier;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierAddBO;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierUpdateBO;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierQuery;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierDetailsVO;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.SupplierVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Administrator
 * @date 2025/5/19 11:12
 */
@Service
public interface SupplierService {

    Long create(SupplierAddBO supplierAddBO);

    void update(SupplierUpdateBO supplierUpdateBO);

    void delete(Long id);

    SupplierVO getDetails(Long id);

    PageResult<SupplierDetailsVO> selectPage(SupplierQuery supplierQuery);

    List<SupplierDetailsVO> selectWithoutPage(SupplierQuery supplierQuery);

    List<SupplierVO> selectList(SupplierAddBO reqBo);
}
