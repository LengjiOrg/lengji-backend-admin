package cn.iocoder.yudao.module.pss.controller.admin.distributenineresult;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributenineresult.DistributeNineResultService;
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
@Tag(name = "管理后台 - 九点配结果")
@RestController
@RequestMapping("/pss/distribute-nine-result")
@Validated
public class DistributeNineResultController {

    @Resource
    private DistributeNineResultService distributeNineResultService;

    @PostMapping("/create")
    @Operation(summary = "创建九点配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result:create')")
    public CommonResult<Integer> createDistributeNineResult(@Valid @RequestBody DistributeNineResultSaveReqVO createReqVO) {
        return success(distributeNineResultService.createDistributeNineResult(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新九点配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result:update')")
    public CommonResult<Boolean> updateDistributeNineResult(@Valid @RequestBody DistributeNineResultSaveReqVO updateReqVO) {
        distributeNineResultService.updateDistributeNineResult(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除九点配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result:delete')")
    public CommonResult<Boolean> deleteDistributeNineResult(@RequestParam("id") Integer id) {
        distributeNineResultService.deleteDistributeNineResult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得九点配结果")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result:query')")
    public ResponseEntity<StreamingResponseBody> getDistributeNineResult(@RequestParam("id") Integer id) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    DistributeNineResultRespVO data = distributeNineResultService.getDistributeNineResult(id);
                    CommonResult<DistributeNineResultRespVO> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/page")
    @Operation(summary = "获得九点配结果分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result:query')")
    public CommonResult<PageResult<DistributeNineResultRespVO>> getDistributeNineResultPage(@Valid DistributeNineResultPageReqVO pageReqVO) {
        PageResult<DistributeNineResultRespVO> pageResult = distributeNineResultService.getDistributeNineResultPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出九点配结果 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-result:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeNineResultExcel(@Valid DistributeNineResultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DistributeNineResultRespVO> list = distributeNineResultService.getDistributeNineResultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "九点配结果.xls", "数据", DistributeNineResultRespVO.class,
                        BeanUtils.toBean(list, DistributeNineResultRespVO.class));
    }

}