package cn.iocoder.yudao.module.pss.controller.admin.storeinfo;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.service.storeinfo.StoreInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
@Tag(name = "管理后台 - 门店信息")
@RestController
@RequestMapping("/pss/store-info")
@Validated
public class StoreInfoController {

    @Resource
    private StoreInfoService storeInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建门店信息")
    @PreAuthorize("@ss.hasPermission('pss:store-info:create')")
    public CommonResult<Long> createStoreInfo(@Valid @RequestBody StoreInfoSaveReqVO createReqVO) {
        return success(storeInfoService.createStoreInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新门店信息")
    @PreAuthorize("@ss.hasPermission('pss:store-info:update')")
    public CommonResult<Boolean> updateStoreInfo(@Valid @RequestBody StoreInfoSaveReqVO updateReqVO) {
        storeInfoService.updateStoreInfo(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除门店信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:store-info:delete')")
    public CommonResult<Boolean> deleteStoreInfo(@RequestParam("id") Long id) {
        storeInfoService.deleteStoreInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得门店信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:store-info:query')")
    public CommonResult<StoreInfoGetRespVO> getStoreInfo(@RequestParam("id") Long id) {
        return success(storeInfoService.getStoreInfo(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得门店信息分页")
    @PreAuthorize("@ss.hasPermission('pss:store-info:query')")
    public CommonResult<PageResult<StoreInfoRespVO>> getStoreInfoPage(@Valid StoreInfoPageReqVO pageReqVO) {
        return success(storeInfoService.getStoreInfoPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出门店信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:store-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStoreInfoExcel(@Valid StoreInfoPageReqVO pageReqVO,
                                     HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StoreInfoRespVO> list = storeInfoService.getStoreInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "门店信息.xls", "数据", StoreInfoRespVO.class,
                list);
    }

    @GetMapping("/list")
    @Operation(summary = "获取门店编码和名称")
    @PreAuthorize("@ss.hasPermission('pss:store-info:query')")
    public CommonResult<List<StoreInfoListRespVO>> getStoreInfoList() {
        List<StoreInfoDO> pageResult = storeInfoService.getStoreInfoList();
        return success(BeanUtils.toBean(pageResult, StoreInfoListRespVO.class));
    }

}