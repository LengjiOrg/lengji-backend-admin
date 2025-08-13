package cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributeninemodifyproduct.DistributeNineModifyProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 九点配调整商品编码")
@RestController
@RequestMapping("/pss/distribute-nine-modify-product")
@Validated
public class DistributeNineModifyProductController {

    @Resource
    private DistributeNineModifyProductService distributeNineModifyProductService;

    @PostMapping("/create")
    @Operation(summary = "创建九点配调整商品编码")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-modify-product:create')")
    public CommonResult<Integer> createDistributeNineModifyProduct(@Valid @RequestBody DistributeNineModifyProductSaveReqVO createReqVO) {
        return success(distributeNineModifyProductService.createDistributeNineModifyProduct(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新九点配调整商品编码")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-modify-product:update')")
    public CommonResult<Boolean> updateDistributeNineModifyProduct(@Valid @RequestBody DistributeNineModifyProductSaveReqVO updateReqVO) {
        distributeNineModifyProductService.updateDistributeNineModifyProduct(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除九点配调整商品编码")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-modify-product:delete')")
    public CommonResult<Boolean> deleteDistributeNineModifyProduct(@RequestParam("id") Integer id) {
        distributeNineModifyProductService.deleteDistributeNineModifyProduct(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得九点配调整商品编码")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-modify-product:query')")
    public CommonResult<DistributeNineModifyProductRespVO> getDistributeNineModifyProduct(@RequestParam("id") Integer id) {
        DistributeNineModifyProductRespVO result = distributeNineModifyProductService.getDistributeNineModifyProduct(id);
        return success(result);
    }

    @GetMapping("/list")
    @Operation(summary = "获得九点配调整商品编码列表")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-modify-product:query')")
    public CommonResult<List<DistributeNineModifyProductRespVO>> getDistributeNineModifyProductList(@Valid DistributeNineModifyProductReqVO reqVO) {
        List<DistributeNineModifyProductRespVO> result = distributeNineModifyProductService.getDistributeNineModifyProductList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出九点配调整商品编码 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-modify-product:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeNineModifyProductExcel(@Valid DistributeNineModifyProductReqVO reqVO,
              HttpServletResponse response) throws IOException {
        List<DistributeNineModifyProductRespVO> list = distributeNineModifyProductService.getDistributeNineModifyProductList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "九点配调整商品编码.xls", "数据", DistributeNineModifyProductRespVO.class,
                        BeanUtils.toBean(list, DistributeNineModifyProductRespVO.class));
    }

}