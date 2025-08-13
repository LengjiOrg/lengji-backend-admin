package cn.iocoder.yudao.module.pss.controller.admin.supplier.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 供应商联系人
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierContactVO {

    /**
     * 联系人
     */
    @Schema(description = "联系人")
    private String name;

    /**
     * 联系方式
     */
    @Schema(description = "联系方式")
    private String phone;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String mobilePhone;

    /**
     * 其他信息
     */
    @Schema(description = "其他信息")
    private String description;

}
