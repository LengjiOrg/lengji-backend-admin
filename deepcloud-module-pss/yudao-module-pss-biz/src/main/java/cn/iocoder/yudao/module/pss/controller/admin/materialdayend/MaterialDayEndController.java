package cn.iocoder.yudao.module.pss.controller.admin.materialdayend;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo.MaterialDayEndRespVO;
import cn.iocoder.yudao.module.pss.service.materialdayend.MaterialDayEndService;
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
@Tag(name = "管理后台 - 仓库日盘点记录")
@RestController
@RequestMapping("/pss/material-day-end")
@Validated
public class MaterialDayEndController {

    @Resource
    private MaterialDayEndService materialDayEndService;


    @PostMapping("/createByGroupName")
    @Operation(summary = "开始日盘点")
    @PreAuthorize("@ss.hasRole('scale')")
    public CommonResult<Boolean> createMaterialDayEndByGroupName(@Valid @RequestBody MaterialDayEndReqVO createReqVO) {
        return success(materialDayEndService.createMaterialDayEndByGroupName(createReqVO));
    }


    @GetMapping("/page")
    @Operation(summary = "获得仓库日盘点记录分页")
    @PreAuthorize("@ss.hasPermission('pss:material-day-end:query')")
    public CommonResult<PageResult<MaterialDayEndRespVO>> getMaterialDayEndPage(@Valid MaterialDayEndPageReqVO pageReqVO) {
        PageResult<MaterialDayEndRespVO> pageResult = materialDayEndService.getMaterialDayEndPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出仓库日盘点记录 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-day-end:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialDayEndExcel(@Valid MaterialDayEndPageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialDayEndRespVO> list = materialDayEndService.getMaterialDayEndPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "仓库日盘点记录.xls", "数据", MaterialDayEndRespVO.class,
                list);
    }

}