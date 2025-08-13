package cn.iocoder.yudao.module.pss.controller.admin.inoutconfig;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inoutconfig.vo.InOutConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inoutconfig.InOutConfigDO;
import cn.iocoder.yudao.module.pss.service.inoutconfig.InOutConfigService;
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
@Tag(name = "管理后台 - 入库即出库设置")
@RestController
@RequestMapping("/pss/in-out-config")
@Validated
public class InOutConfigController {

    @Resource
    private InOutConfigService inOutConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建入库即出库设置")
    @PreAuthorize("@ss.hasPermission('pss:in-out-config:create')")
    public CommonResult<Boolean> createInOutConfig(@Valid @RequestBody InOutConfigSaveReqVO createReqVO) {
        inOutConfigService.createInOutConfig(createReqVO);
        return success(true);
    }

    @PostMapping("/update")
    @Operation(summary = "更新入库即出库设置")
    @PreAuthorize("@ss.hasPermission('pss:in-out-config:update')")
    public CommonResult<Boolean> updateInOutConfig(@Valid @RequestBody InOutConfigSaveReqVO updateReqVO) {
        inOutConfigService.updateInOutConfig(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除入库即出库设置")
    @PreAuthorize("@ss.hasPermission('pss:in-out-config:delete')")
    public CommonResult<Boolean> deleteInOutConfig(@RequestParam("id") Integer id) {
        inOutConfigService.deleteInOutConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得入库即出库设置")
    @PreAuthorize("@ss.hasPermission('pss:in-out-config:query')")
    public CommonResult<InOutConfigRespVO> getInOutConfig(@RequestParam("id") Integer id) {
        InOutConfigDO inOutConfig = inOutConfigService.getInOutConfig(id);
        return success(BeanUtils.toBean(inOutConfig, InOutConfigRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得入库即出库设置列表")
    @PreAuthorize("@ss.hasPermission('pss:in-out-config:query')")
    public CommonResult<List<InOutConfigRespVO>> getInOutConfigList(@Valid InOutConfigReqVO reqVO) {
        List<InOutConfigRespVO> result = inOutConfigService.getInOutConfigList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出入库即出库设置 Excel")
    @PreAuthorize("@ss.hasPermission('pss:in-out-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInOutConfigExcel(@Valid InOutConfigReqVO reqVO, HttpServletResponse response) throws IOException {
        List<InOutConfigRespVO> list = inOutConfigService.getInOutConfigList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "入库即出库设置.xls", "数据", InOutConfigRespVO.class, list);
    }

}