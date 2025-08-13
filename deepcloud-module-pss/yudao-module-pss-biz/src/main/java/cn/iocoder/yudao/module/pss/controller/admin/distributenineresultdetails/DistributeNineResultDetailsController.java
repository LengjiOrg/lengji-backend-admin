package cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails;

import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult.DistributeNineResultMapper;
import cn.iocoder.yudao.module.pss.service.distributenineexcludestore.DistributeNineExcludeStoreService;
import cn.iocoder.yudao.module.pss.service.distributeninemodifyproduct.DistributeNineModifyProductService;
import cn.iocoder.yudao.module.pss.service.distributenineresultdetails.DistributeNineResultDetailsService;
import cn.iocoder.yudao.module.pss.service.distributepackageplan.DistributePackagePlanService;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 九点配结果明细")
@RestController
@RequestMapping("/pss/distribute-nine-result-details")
@Validated
@Slf4j
public class DistributeNineResultDetailsController {

    @Resource
    private DistributeNineResultDetailsService distributeNineResultDetailsService;

    @Resource
    private DistributeNineModifyProductService distributeNineModifyProductService;

    @Resource
    private DistributeNineResultMapper distributeNineResultMapper;

    @Resource
    private DistributePackagePlanService distributePackagePlanService;

    @Resource
    private DistributeNineExcludeStoreService distributeNineExcludeStoreService;
    @PostMapping("/create")
    @Operation(summary = "创建九点配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:create')")
    public CommonResult<Integer> createDistributeNineResultDetails(@RequestBody DistributeNineResultDetailsSaveReqVO createReqVO) {
        return success(distributeNineResultDetailsService.createDistributeNineResultDetails(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新九点配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:update')")
    public CommonResult<Boolean> updateDistributeNineResultDetails(@RequestBody DistributeNineResultDetailsSaveReqVO updateReqVO) {
        distributeNineResultDetailsService.updateDistributeNineResultDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除九点配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:delete')")
    public CommonResult<Boolean> deleteDistributeNineResultDetails(@RequestParam("id") Integer id) {
        distributeNineResultDetailsService.deleteDistributeNineResultDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得九点配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:query')")
    public CommonResult<DistributeNineResultDetailsRespVO> getDistributeNineResultDetails(@RequestParam("id") Integer id) {
        DistributeNineResultDetailsRespVO result = distributeNineResultDetailsService.getDistributeNineResultDetails(id);
        return success(result);
    }

    @GetMapping("/list")
    @Operation(summary = "获得九点配结果明细列表")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:query')")
    public ResponseEntity<StreamingResponseBody> getDistributeNineResultDetailsList(@Valid DistributeNineResultDetailsReqVO reqVO) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    List<DistributeNineResultDetailsRespVO> data = distributeNineResultDetailsService.getDistributeNineResultDetailsList(reqVO);
                    CommonResult<List<DistributeNineResultDetailsRespVO>> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/page")
    @Operation(summary = "获得九点配称重返回分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:page')")
    public CommonResult<PageResult<DistributeNineResultScaleRespVO>> getDistributeNineResultDetailsPage(@Valid DistributeNineResultDetailsReqVO reqVO) {
        PageResult<DistributeNineResultScaleRespVO> result = distributeNineResultDetailsService.getDistributeNineResultDetailsPage(reqVO);
        return success(result);

    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出九点配结果明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeNineResultDetailsExcel(@Valid DistributeNineResultDetailsReqVO reqVO, HttpServletResponse response){
        try {
            log.info("开始导出九点配结果详情 Excel，请求参数：{}", reqVO);
            DistributeNineResultDO result = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultNo, reqVO.getResultNo());
            if (Objects.isNull(result)) {
                return;
            }
            List<DistributeNineResultDetailsRespVO> detailsRespVOList = distributeNineResultDetailsService.getDistributeNineResultDetailsList(new DistributeNineResultDetailsReqVO().setResultNo(reqVO.getResultNo()));
            List<DistributeNineModifyProductRespVO> modifyProductList = distributeNineModifyProductService.getDistributeNineModifyProductList(new DistributeNineModifyProductReqVO().setResultNo(reqVO.getResultNo()));
            List<DistributeNineExcludeStoreRespVO> excludeStoreList = distributeNineExcludeStoreService.getDistributeNineExcludeStoreList(new DistributeNineExcludeStoreReqVO().setResultNo(reqVO.getResultNo()));
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("date", result.getResultDate());
            dataMap.put("batchModifyRatio", result.getBatchModifyRatio());
            dataMap.put("morningPlanIncludeOrder", result.getMorningPlanIncludeOrderTotalAmount());
            dataMap.put("ninePlan", result.getNinePlanTotalAmount());
            dataMap.put("leftData", CommonUtils.convertToMapListWithSchemaDescription(modifyProductList));
            dataMap.put("middleData", CommonUtils.convertToMapListWithSchemaDescription(detailsRespVOList));
            dataMap.put("rightData", CommonUtils.convertToMapListWithSchemaDescription(excludeStoreList));
            String templatePath = "/templates/九点配明细.xlsx";
            ExcelExporter.exportNineResult(
                    templatePath,
                    dataMap,
                    "九点配明细.xlsx",
                    response
            );
            log.info("九点配明细结果详情 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出九点配明细结果详情 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @GetMapping("/export-scale-excel")
    @Operation(summary = "导出九点配称重返回 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:export-scale-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeNineResultScaleExcel(DistributeNineResultDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出午配称重返回 Excel，请求参数：{}", reqVO);
            DistributeNineResultDO result = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
            if (Objects.isNull(result)) {
                return;
            }
            reqVO.setPageSize(PAGE_SIZE_NONE);
            reqVO.setResultNo(result.getResultNo());
            List<DistributeNineResultScaleRespVO> list = distributeNineResultDetailsService.getDistributeNineResultDetailsPage(reqVO).getList();
            Map<String, Object> dataMap = new HashMap<>();
            String salesDate = result.getResultDate();
            // 解析为日期对象并计算前一天
            dataMap.put("curDate",  DateUtil.format(DateUtil.parse(salesDate).toLocalDateTime().minusDays(1), "yyyy-MM-dd"));
            dataMap.put("salesDate", result.getResultDate());
            dataMap.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            ExcelExporter.exportExcel(
                    "/templates/九点配称重返回.xlsx",
                    "九点配称重返回",
                    dataMap,
                    4,
                    1,
                    5,
                    1,
                    "九点配称重返回.xlsx",
                    response
            );
            log.info("九点配称重返回 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出九点配称重返回 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

}