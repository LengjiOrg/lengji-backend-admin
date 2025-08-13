package cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributenineexcludestore.DistributeNineExcludeStoreService;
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
@Tag(name = "管理后台 - 九点配排除门店")
@RestController
@RequestMapping("/pss/distribute-nine-exclude-store")
@Validated
public class DistributeNineExcludeStoreController {

    @Resource
    private DistributeNineExcludeStoreService distributeNineExcludeStoreService;

    @PostMapping("/create")
    @Operation(summary = "创建九点配排除门店")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-exclude-store:create')")
    public CommonResult<Integer> createDistributeNineExcludeStore(@Valid @RequestBody DistributeNineExcludeStoreSaveReqVO createReqVO) {
        return success(distributeNineExcludeStoreService.createDistributeNineExcludeStore(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新九点配排除门店")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-exclude-store:update')")
    public CommonResult<Boolean> updateDistributeNineExcludeStore(@Valid @RequestBody DistributeNineExcludeStoreSaveReqVO updateReqVO) {
        distributeNineExcludeStoreService.updateDistributeNineExcludeStore(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除九点配排除门店")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-exclude-store:delete')")
    public CommonResult<Boolean> deleteDistributeNineExcludeStore(@RequestParam("id") Integer id) {
        distributeNineExcludeStoreService.deleteDistributeNineExcludeStore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得九点配排除门店")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-exclude-store:query')")
    public CommonResult<DistributeNineExcludeStoreRespVO> getDistributeNineExcludeStore(@RequestParam("id") Integer id) {
        DistributeNineExcludeStoreRespVO result = distributeNineExcludeStoreService.getDistributeNineExcludeStore(id);
        return success(result);
    }

    @GetMapping("/list")
    @Operation(summary = "获得九点配排除门店分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-exclude-store:query')")
    public CommonResult<List<DistributeNineExcludeStoreRespVO>> getDistributeNineExcludeStoreList(@Valid DistributeNineExcludeStoreReqVO reqVO) {
        List<DistributeNineExcludeStoreRespVO> result = distributeNineExcludeStoreService.getDistributeNineExcludeStoreList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出九点配排除门店 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-nine-exclude-store:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeNineExcludeStoreExcel(@Valid DistributeNineExcludeStoreReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        List<DistributeNineExcludeStoreRespVO> list = distributeNineExcludeStoreService.getDistributeNineExcludeStoreList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "九点配排除门店.xls", "数据", DistributeNineExcludeStoreRespVO.class,
                        BeanUtils.toBean(list, DistributeNineExcludeStoreRespVO.class));
    }

}