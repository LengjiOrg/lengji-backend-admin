package cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分组管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GroupManageRespVO {

    @Schema(description = "id")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "分组名称")
    @ExcelProperty("分组名称")
    private String groupName;

}