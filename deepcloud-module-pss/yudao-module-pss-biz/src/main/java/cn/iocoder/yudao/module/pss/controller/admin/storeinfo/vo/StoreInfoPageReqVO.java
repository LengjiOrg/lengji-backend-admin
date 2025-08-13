package cn.iocoder.yudao.module.pss.controller.admin.storeinfo.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 门店信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StoreInfoPageReqVO extends PageParam {

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "开业开始时间")
    private String openStartTime;

    @Schema(description = "开业结束时间")
    private String openEndTime;

    @Schema(description = "启用开始时间")
    private String beginStartTime;

    @Schema(description = "启用结束时间")
    private String beginEndTime;

    @Schema(description = "是否关店")
    private Boolean closeStore;

    @Schema(description = "不计算占比")
    private Boolean calculateProportion;

    @Schema(description = "业务人员")
    private String businessPerson;

    @Schema(description = "业务人员账号")
    private String businessPersonAccount;

    @Schema(description = "分区")
    private String storePartition;

    @Schema(description = "管理区域")
    private String regionManage;

    @Schema(description = "打印早配标签")
    private Boolean earlyLabel;

    @Schema(description = "打印午配标签")
    private Boolean noonLabel;

}