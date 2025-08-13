package cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.OutboundRecordRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.service.inboundoutboundrecord.InboundOutboundRecordService;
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
import static cn.iocoder.yudao.module.pss.constants.PssConstants.OUT_BOUND_RECORD_TYPE;

@Tag(name = "管理后台 - 出入库明细记录")
@RestController
@RequestMapping("/pss/inbound-outbound-record")
@Validated
public class InboundOutboundRecordController {

    @Resource
    private InboundOutboundRecordService inboundOutboundRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建出入库明细记录")
    @PreAuthorize("@ss.hasPermission('pss:inbound-outbound-record:create')")
    public CommonResult<Long> createInboundOutboundRecord(@Valid @RequestBody InboundOutboundRecordSaveReqVO createReqVO) {
        return success(inboundOutboundRecordService.createInboundOutboundRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新出入库明细记录")
    @PreAuthorize("@ss.hasPermission('pss:inbound-outbound-record:update')")
    public CommonResult<Boolean> updateInboundOutboundRecord(@Valid @RequestBody InboundOutboundRecordSaveReqVO updateReqVO) {
        inboundOutboundRecordService.updateInboundOutboundRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除出入库明细记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:inbound-outbound-record:delete')")
    public CommonResult<Boolean> deleteInboundOutboundRecord(@RequestParam("id") Long id) {
        inboundOutboundRecordService.deleteInboundOutboundRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得出入库明细记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:inbound-outbound-record:query')")
    public CommonResult<InboundOutboundRecordRespVO> getInboundOutboundRecord(@RequestParam("id") Long id) {
        InboundOutboundRecordDO inboundOutboundRecord = inboundOutboundRecordService.getInboundOutboundRecord(id);
        return success(BeanUtils.toBean(inboundOutboundRecord, InboundOutboundRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得出入库明细记录分页")
    @PreAuthorize("@ss.hasPermission('pss:inbound-outbound-record:query')")
    public CommonResult<PageResult<InboundOutboundRecordRespVO>> getInboundOutboundRecordPage(@Valid InboundOutboundRecordPageReqVO pageReqVO) {
        PageResult<InboundOutboundRecordRespVO> pageResult = inboundOutboundRecordService.getInboundOutboundRecordPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出出入库明细记录 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inbound-outbound-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInboundOutboundRecordExcel(@Valid InboundOutboundRecordPageReqVO pageReqVO,
                                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InboundOutboundRecordRespVO> list = inboundOutboundRecordService.getInboundOutboundRecordPage(pageReqVO).getList();

        if (OUT_BOUND_RECORD_TYPE.equals(pageReqVO.getQueryType())) {
            // 导出 Excel
            ExcelUtils.write(response, "出库明细记录.xls", "数据", OutboundRecordRespVO.class,
                    BeanUtils.toBean(list, OutboundRecordRespVO.class));
        } else {
            // 导出 Excel
            ExcelUtils.write(response, "入库明细记录.xls", "数据", InboundOutboundRecordRespVO.class,
                    list);
        }
    }

}