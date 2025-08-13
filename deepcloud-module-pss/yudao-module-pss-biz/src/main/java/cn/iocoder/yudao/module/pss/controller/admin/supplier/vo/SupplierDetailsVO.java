package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 采购订单 Export VO")
@Data
@ExcelIgnoreUnannotated
public class SupplierDetailsVO {

    @Schema(description = "供应商id")
    private Long id;

    @Schema(description = "供应商编码")
    private String code;

    @Schema(description = "供应商名称")
    private String name;

    @Schema(description = "所属分类")
    private String category;

    @Schema(description = "所属分类")
    private String categoryName;

    @Schema(description = "启用状态")
    private String isActive;

    @Schema(description = "启用状态")
    private String isActiveName;

    @Schema(description = "供应商类型")
    private String type;

    @Schema(description = "供应商类型")
    private String typeName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "类别")
    private String property;

    @Schema(description = "类别名称")
    private String propertyName;

    @Schema(description = "曾用名")
    private String originName;

    @Schema(description = "入库配置")
    private String inboundConfig;

    @Schema(description = "入库配置")
    private String inboundConfigName;

    @Schema(description = "证件有效期（临近证件）")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String expirationDate;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "座机号码")
    private String phone;

    @Schema(description = "手机号码")
    private String mobilePhone;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

}