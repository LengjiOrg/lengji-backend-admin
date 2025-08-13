package cn.iocoder.yudao.module.pss.controller.admin.distributeline;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeBoxRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLinePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLineRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLineSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributeline.DistributeLineService;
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
@Tag(name = "管理后台 - 配送线路")
@RestController
@RequestMapping("/pss/distribute-line")
@Validated
public class DistributeLineController {

    @Resource
    private DistributeLineService distributeLineService;

    @PostMapping("/create")
    @Operation(summary = "创建配送线路")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:create')")
    public CommonResult<Integer> createDistributeLine(@RequestBody DistributeLineSaveReqVO createReqVO) {
        return success(distributeLineService.createDistributeLine(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新配送线路")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:update')")
    public CommonResult<Boolean> updateDistributeLine(@RequestBody DistributeLineSaveReqVO updateReqVO) {
        distributeLineService.updateDistributeLine(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除配送线路")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:delete')")
    public CommonResult<Boolean> deleteDistributeLine(@RequestParam("id") Integer id) {
        distributeLineService.deleteDistributeLine(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得配送线路")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:query')")
    public CommonResult<DistributeLineRespVO> getDistributeLine(@RequestParam("id") Integer id) {
        DistributeLineRespVO result = distributeLineService.getDistributeLine(id);
        return success(result);
    }

    @GetMapping("/page")
    @Operation(summary = "获得配送线路分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:query')")
    public CommonResult<PageResult<DistributeLineRespVO>> getDistributeLinePage(@Valid DistributeLinePageReqVO pageReqVO) {
        PageResult<DistributeLineRespVO> pageResult = distributeLineService.getDistributeLinePage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出配送线路 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeLineExcel(@Valid DistributeLinePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DistributeLineRespVO> list = distributeLineService.getDistributeLinePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "配送线路.xls", "数据", DistributeLineRespVO.class, list);
    }

    @GetMapping("/calculateDistributeBox")
    @Operation(summary = "早配盒子数量预估")
    @PreAuthorize("@ss.hasPermission('pss:distribute-line:calculateDistributeBox')")
    public CommonResult<List<DistributeBoxRespVO>> calculateDistributeBox(@RequestParam("resultDate") String resultDate, @RequestParam("type") Integer type) {
        List<DistributeBoxRespVO> result = distributeLineService.calculateDistributeBox(resultDate, type);
        return success(result);
    }

}