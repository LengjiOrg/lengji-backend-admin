package cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo;

import cn.iocoder.yudao.module.pss.controller.admin.material.vo.MaterialListRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤分组管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScaleGroupInformationRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "秤编码")
    @ExcelProperty("秤编码")
    private String scaleCode;

    @Schema(description = "位置信息")
    @ExcelProperty("位置信息")
    private String description;

    @Schema(description = "分组id")
    private Integer groupId;

    @Schema(description = "分组名称")
    @ExcelProperty("分组名称")
    private String groupName;

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Schema(description = "物料明细")
    private List<MaterialListRespVO> materialList;

    @Schema(description = "分组")
    private List<GroupInformationVO> groupInfoList;

}