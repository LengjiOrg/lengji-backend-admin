package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributeafternoonresult.DistributeAfternoonResultService;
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
@Tag(name = "管理后台 - 午配结果")
@RestController
@RequestMapping("/pss/distribute-afternoon-result")
@Validated
public class DistributeAfternoonResultController {

    @Resource
    private DistributeAfternoonResultService distributeAfternoonResultService;

    @PostMapping("/create")
    @Operation(summary = "创建午配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result:create')")
    public CommonResult<Integer> createDistributeAfternoonResult(@Valid @RequestBody DistributeAfternoonResultSaveReqVO createReqVO) {
        return success(distributeAfternoonResultService.createDistributeAfternoonResult(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新午配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result:update')")
    public CommonResult<Boolean> updateDistributeAfternoonResult(@Valid @RequestBody DistributeAfternoonResultSaveReqVO updateReqVO) {
        distributeAfternoonResultService.updateDistributeAfternoonResult(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除午配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result:delete')")
    public CommonResult<Boolean> deleteDistributeAfternoonResult(@RequestParam("id") Integer id) {
        distributeAfternoonResultService.deleteDistributeAfternoonResult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得午配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result:query')")
    public ResponseEntity<StreamingResponseBody> getDistributeAfternoonResult(@RequestParam("id") Integer id) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    DistributeAfternoonResultRespVO data = distributeAfternoonResultService.getDistributeAfternoonResult(id);
                    CommonResult<DistributeAfternoonResultRespVO> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/page")
    @Operation(summary = "获得午配结果分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result:query')")
    public CommonResult<PageResult<DistributeAfternoonResultRespVO>> getDistributeAfternoonResultPage(@Valid DistributeAfternoonResultPageReqVO pageReqVO) {
        PageResult<DistributeAfternoonResultRespVO> pageResult = distributeAfternoonResultService.getDistributeAfternoonResultPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出午配结果 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeAfternoonResultExcel(@Valid DistributeAfternoonResultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DistributeAfternoonResultRespVO> list = distributeAfternoonResultService.getDistributeAfternoonResultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "午配结果.xls", "数据", DistributeAfternoonResultRespVO.class,
                        BeanUtils.toBean(list, DistributeAfternoonResultRespVO.class));
    }

}