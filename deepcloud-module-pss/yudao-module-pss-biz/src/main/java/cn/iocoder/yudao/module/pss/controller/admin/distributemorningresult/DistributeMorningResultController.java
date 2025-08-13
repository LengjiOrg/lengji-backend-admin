package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributemorningresult.DistributeMorningResultService;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 早配结果")
@RestController
@RequestMapping("/pss/distribute-morning-result")
@Validated
public class DistributeMorningResultController {

    @Resource
    private DistributeMorningResultService distributeMorningResultService;

    @PostMapping("/create")
    @Operation(summary = "创建早配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result:create')")
    public CommonResult<Integer> createDistributeMorningResult(@Valid @RequestBody DistributeMorningResultSaveReqVO createReqVO) {
        return success(distributeMorningResultService.createDistributeMorningResult(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新早配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result:update')")
    public CommonResult<Boolean> updateDistributeMorningResult(@Valid @RequestBody DistributeMorningResultSaveReqVO updateReqVO) {
        distributeMorningResultService.updateDistributeMorningResult(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除早配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result:delete')")
    public CommonResult<Boolean> deleteDistributeMorningResult(@RequestParam("id") Integer id) {
        distributeMorningResultService.deleteDistributeMorningResult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得早配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result:query')")
    public ResponseEntity<StreamingResponseBody> getDistributeMorningResult(@RequestParam("id") Integer id) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    DistributeMorningResultRespVO data = distributeMorningResultService.getDistributeMorningResult(id);
                    CommonResult<DistributeMorningResultRespVO> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/page")
    @Operation(summary = "获得早配结果分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result:query')")
    public CommonResult<PageResult<DistributeMorningResultRespVO>> getDistributeMorningResultPage(@Valid DistributeMorningResultPageReqVO pageReqVO) {
        PageResult<DistributeMorningResultRespVO> pageResult = distributeMorningResultService.getDistributeMorningResultPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出早配结果 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeMorningResultExcel(@Valid DistributeMorningResultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        List<DistributeMorningResultRespVO> list = distributeMorningResultService.getDistributeMorningResultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "早配结果.xls", "数据", DistributeMorningResultRespVO.class,
                        BeanUtils.toBean(list, DistributeMorningResultRespVO.class));
    }

}