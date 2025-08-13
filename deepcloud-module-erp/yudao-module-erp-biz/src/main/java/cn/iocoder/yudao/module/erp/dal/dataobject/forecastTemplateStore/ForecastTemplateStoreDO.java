package cn.iocoder.yudao.module.erp.dal.dataobject.forecastTemplateStore;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * ERP 预测模型-模板门店配置 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_template_store")
@KeySequence("erp_forecast_template_store_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastTemplateStoreDO extends BaseDO {

    /**
     * 模板门店配置编号
     */
    @TableId
    private Long id;
    /**
     * 日期
     */
    private LocalDate date;
    /**
     * 门店编码
     */
    private String storeCode;
    /**
     * 门店名称
     */
    private String storeName;
    /**
     * 模板门店编码
     */
    private String templateStoreCode;
    /**
     * 模板门店名称
     */
    private String templateStoreName;

}