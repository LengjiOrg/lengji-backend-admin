package cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo.MaterialConvertConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.service.materialconvertconfig.MaterialConvertConfigService;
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

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 物料转换参数")
@RestController
@RequestMapping("/pss/material-convert-config")
@Validated
@Slf4j
public class MaterialConvertConfigController {

    @Resource
    private MaterialConvertConfigService materialConvertConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建物料转换参数")
    @PreAuthorize("@ss.hasPermission('pss:material-convert-config:create')")
    public CommonResult<Integer> createMaterialConvertConfig(@Valid @RequestBody MaterialConvertConfigSaveReqVO createReqVO) {
        return success(materialConvertConfigService.createMaterialConvertConfig(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新物料转换参数")
    @PreAuthorize("@ss.hasPermission('pss:material-convert-config:update')")
    public CommonResult<Boolean> updateMaterialConvertConfig(@Valid @RequestBody MaterialConvertConfigSaveReqVO updateReqVO) {
        materialConvertConfigService.updateMaterialConvertConfig(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除物料转换参数")
    @PreAuthorize("@ss.hasPermission('pss:material-convert-config:delete')")
    public CommonResult<Boolean> deleteMaterialConvertConfig(@RequestParam("id") Integer id) {
        materialConvertConfigService.deleteMaterialConvertConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料转换参数")
    @PreAuthorize("@ss.hasPermission('pss:material-convert-config:query')")
    public CommonResult<MaterialConvertConfigRespVO> getMaterialConvertConfig(@RequestParam("id") Integer id) {
        MaterialConvertConfigRespVO materialConvertConfig = materialConvertConfigService.getMaterialConvertConfig(id);
        return success(materialConvertConfig);
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料转换参数分页")
    @PreAuthorize("@ss.hasPermission('pss:material-convert-config:query')")
    public CommonResult<PageResult<MaterialConvertConfigRespVO>> getMaterialConvertConfigPage(@Valid MaterialConvertConfigPageReqVO pageReqVO) {
        PageResult<MaterialConvertConfigRespVO> pageResult = materialConvertConfigService.getMaterialConvertConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialConvertConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料转换参数 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-convert-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialSemiConvertConfigExcel(@Valid MaterialConvertConfigPageReqVO reqVO,
              HttpServletResponse response) throws IOException {
        try {
            log.info("开始导出物料转换参数 Excel，请求参数：{}", reqVO);

            List<MaterialConvertConfigRespVO> list = materialConvertConfigService.getMaterialConvertConfigWithoutPage(reqVO);

            if (CollUtil.isEmpty(list)) {
                return;
            }

            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            dataMap.put("物料转换参数", dataSheet);

            String templatePath = "/templates/物料转换参数.xlsx";
            String sheetName = "物料转换参数";
            Map<String, Integer> headerRowMap = Map.of(sheetName, 0);
            Map<String, Integer> headerRowCountMap = Map.of(sheetName, 2);
            Map<String, Integer> startRowMap = Map.of(sheetName, 2);
            Map<String, Integer> startColMap = Map.of(sheetName, 0);

            ExcelExporter.exportExcelWithDynamicHeaderStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "物料转换参数.xlsx",
                    response
            );

            log.info("物料转换参数 Excel 导出完成");

        } catch (Exception e) {
            log.error("导出物料转换参数 Excel 异常", e);
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "导出失败，请稍后再试");
            } catch (IOException ex) {
                log.error("发送错误响应失败", ex);
            }
        }
    }

}