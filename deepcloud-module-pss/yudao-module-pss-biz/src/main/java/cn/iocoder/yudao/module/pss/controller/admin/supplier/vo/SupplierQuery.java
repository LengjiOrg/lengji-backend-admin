package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

/**
 * 供应商
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierQuery extends PageParam {

    @Schema(description = "供应商id")
    private Long id;

    @Schema(description = "供应商编码")
    private String code;

    @Schema(description = "供应商名称")
    private String name;

    @Schema(description = "所属分类")
    private String category;

    @Schema(description = "合作周期")
    private String type;

    @Schema(description = "启用状态")
    private String isActive;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "类别")
    private String property;

    @Schema(description = "曾用名")
    private String originName;

    @Schema(description = "证件有效期（临近证件）起")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String expirationDateStart;

    @Schema(description = "证件有效期（临近证件）止")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String expirationDateEnd;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "联系方式")
    private String phone;

    @Schema(description = "手机号")
    private String mobilePhone;

    @Schema(description = "入库配置")
    private String inboundConfig;

}
