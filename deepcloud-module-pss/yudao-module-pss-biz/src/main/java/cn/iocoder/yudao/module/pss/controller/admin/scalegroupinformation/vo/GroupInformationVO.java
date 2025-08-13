package cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤分组管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GroupInformationVO {

    @Schema(description = "分组id")
    private Integer groupId;

    @Schema(description = "分组名称")
    private String groupName;

}