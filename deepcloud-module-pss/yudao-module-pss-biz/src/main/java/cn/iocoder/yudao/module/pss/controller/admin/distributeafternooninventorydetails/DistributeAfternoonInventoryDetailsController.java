package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsScaleReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventory.DistributeAfternoonInventoryDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternooninventory.DistributeAfternoonInventoryMapper;
import cn.iocoder.yudao.module.pss.service.distributeafternooninventorydetails.DistributeAfternoonInventoryDetailsService;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.GET;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 午配库存明细")
@RestController
@RequestMapping("/pss/distribute-afternoon-inventory-details")
@Validated
@Slf4j
public class DistributeAfternoonInventoryDetailsController {

    @Resource
    private DistributeAfternoonInventoryDetailsService distributeAfternoonInventoryDetailsService;

    @Resource
    private DistributeAfternoonInventoryMapper distributeAfternoonInventoryMapper;

    @PostMapping("/update")
    @Operation(summary = "更新午配库存明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory-details:update')")
    public CommonResult<Boolean> updateDistributeAfternoonInventoryDetails(@RequestBody DistributeAfternoonInventoryDetailsSaveReqVO updateReqVO) {
        distributeAfternoonInventoryDetailsService.updateDistributeAfternoonInventoryDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除午配库存明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory-details:delete')")
    public CommonResult<Boolean> deleteDistributeAfternoonInventoryDetails(DistributeAfternoonInventoryDetailsReqVO reqVO) {
        distributeAfternoonInventoryDetailsService.deleteDistributeAfternoonInventoryDetails(reqVO);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得午配库存明细列表")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory-details:query')")
    public CommonResult<List<DistributeAfternoonInventoryDetailsRespVO>> getDistributeAfternoonInventoryDetailsList(DistributeAfternoonInventoryDetailsReqVO pageReqVO) {
        List<DistributeAfternoonInventoryDetailsRespVO> result = distributeAfternoonInventoryDetailsService.getDistributeAfternoonInventoryDetailsList(pageReqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出午配库存明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeAfternoonInventoryDetailsExcel(@Valid DistributeAfternoonInventoryDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出午配库存明细 Excel，请求参数：{}", reqVO);
            DistributeAfternoonInventoryDO result = distributeAfternoonInventoryMapper.selectOne(DistributeAfternoonInventoryDO::getInventoryNo, reqVO.getInventoryNo());
            if (Objects.isNull(result)) {
                return;
            }
            List<DistributeAfternoonInventoryDetailsRespVO> list = distributeAfternoonInventoryDetailsService.getDistributeAfternoonInventoryDetailsList(reqVO);
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("inventoryDate", result.getInventoryDate());
            dataMap.put("afternoonInventoryTotalAmount", result.getAfternoonInventoryTotalAmount());
            dataMap.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            ExcelExporter.exportExcel(
                    "/templates/午配库存明细.xlsx",
                    "午配库存明细",
                    dataMap,
                    4,
                    1,
                    5,
                    1,
                    "午配库存明细.xlsx",
                    response
            );
            log.info("导出午配库存明细 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出导出午配库存明细 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @GetMapping("/getProductList")
    @Operation(summary = "查询午配库存商品列表")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<ProductRespVO>> getProductList() {
        List<ProductRespVO> result = distributeAfternoonInventoryDetailsService.getProductList();
        return success(result);
    }

    @PostMapping("/submitAfternoonInventory")
    @Operation(summary = "提交午配库存明细")
    @PreAuthorize("@ss.hasRole('scale')")
    public CommonResult<Boolean> submitAfternoonInventory(@RequestBody DistributeAfternoonInventoryDetailsScaleReqVO reqVO) {
        distributeAfternoonInventoryDetailsService.submitAfternoonInventory(reqVO);
        return success(true);
    }

}