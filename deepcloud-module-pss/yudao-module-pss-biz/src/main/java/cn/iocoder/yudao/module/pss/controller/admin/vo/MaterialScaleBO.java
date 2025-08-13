package cn.iocoder.yudao.module.pss.controller.admin.vo;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 物料称重请求对象
 *
 * @author temol@sina.com
 */
@Data
public class MaterialScaleBO {
    @NotNull(message = "物料编码不能为空")
    @Schema(description = "物料编码")
    private String materialCode;

    @NotNull(message = "称重完结标识不能为空")
    @Schema(description = "称重完结")
    private Boolean completed;

    @Schema(description = "称重明细")
    private List<WeightDetailsScaleVO> currentWeightList;

    /**
     * 计算称重合计
     *
     * @return 总重量
     */
    public String getScaleCodes() {
        if (CollUtil.isEmpty(currentWeightList)) {
            return null;
        }
        return currentWeightList.stream().map(WeightDetailsScaleVO::getScaleCode).collect(Collectors.joining(","));
    }

    /**
     * 称重人
     *
     * @return
     */
    public String getOperatorIds() {
        if (CollUtil.isEmpty(currentWeightList)) {
            return null;
        }
        return currentWeightList.stream().map(WeightDetailsScaleVO::getOperatorId).collect(Collectors.joining(","));
    }

    /**
     * 计算称重合计
     *
     * @return 总重量
     */
    public BigDecimal totalWeight() {
        if (CollUtil.isEmpty(currentWeightList)) {
            return BigDecimal.ZERO;
        }
        return currentWeightList.stream().map(WeightDetailsScaleVO::getNetWeight).reduce(BigDecimal.ZERO,
                BigDecimal::add);
    }

    /**
     * 计算件数合计
     *
     * @return 总件数
     */
    public BigDecimal totalPieces() {
        if (CollUtil.isEmpty(currentWeightList)) {
            return BigDecimal.ZERO;
        }
        return currentWeightList.stream().map(WeightDetailsScaleVO::getPiecesQty).reduce(BigDecimal.ZERO,
                BigDecimal::add);
    }
}
