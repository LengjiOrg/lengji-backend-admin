package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 供应商管理 Export VO")
@Data
@ExcelIgnoreUnannotated
public class SupplierExportVO {

    @Schema(description = "供应商编码")
    @ExcelProperty("供应商编码")
    private String code;

    @Schema(description = "供应商名称")
    @ExcelProperty("供应商名称")
    private String name;

    @Schema(description = "曾用名")
    @ExcelProperty("曾用名")
    private String originName;

    @Schema(description = "所属分类")
    @ExcelProperty("所属分类")
    private String categoryName;

    @Schema(description = "类别")
    @ExcelProperty("类别")
    private String propertyName;

    @Schema(description = "合作周期")
    @ExcelProperty("合作周期")
    private String typeName;

    @Schema(description = "启用状态")
    @ExcelProperty("启用状态")
    private String isActiveName;

    @Schema(description = "入库配置")
    @ExcelProperty("入库配置")
    private String inboundConfigName;

    @Schema(description = "证件有效期（临近证件）")
    @ExcelProperty("证件有效期（临近证件）")
    private String expirationDate;

    @Schema(description = "联系人")
    @ExcelProperty("联系人")
    private String contactName;

    @Schema(description = "手机号码")
    @ExcelProperty("手机号码")
    private String mobilePhone;

    @Schema(description = "座机号码")
    @ExcelProperty("座机号码")
    private String phone;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String memo;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private Date updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private Date createTime;

}