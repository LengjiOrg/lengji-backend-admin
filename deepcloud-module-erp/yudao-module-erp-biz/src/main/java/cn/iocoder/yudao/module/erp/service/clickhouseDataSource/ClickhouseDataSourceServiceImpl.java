package cn.iocoder.yudao.module.erp.service.clickhouseDataSource;

import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

/**
 * @author zong peng
 * @since 2025-07-11
 */
@Service
public class ClickhouseDataSourceServiceImpl implements ClickhouseDataSourceService {

  @Resource
  private DataSource dataSource;

  @Override
  @DS("clickhouse")
  public void executeBatchInsert(List<ErpForecastHisShopItemRespVO> batchInsertList) {
    String sql = "INSERT INTO EmptyRestoreSalesData (" +
        "businessDate, shopCode, shopName, itemCode, " +
        "itemName, itemPrice, salesAtMorning, salesAtAfternoon, salesAll" +
        ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      for (ErpForecastHisShopItemRespVO data : batchInsertList) {
        int paramIndex = 1;

        // 1. businessDate (LocalDate -> Date)
        pstmt.setDate(paramIndex++, java.sql.Date.valueOf(data.getSaleDate()));

        // 2-5. 字符串字段
        pstmt.setString(paramIndex++, data.getShopCode());
        pstmt.setString(paramIndex++, data.getShopName());
        pstmt.setString(paramIndex++, data.getItemCode());
        pstmt.setString(paramIndex++, data.getItemName());

        // 6. itemPrice (BigDecimal)
        pstmt.setBigDecimal(paramIndex++,
            Objects.requireNonNullElse(data.getItemPrice(), BigDecimal.ZERO));

        // 7-8. 销售数据 (BigDecimal)
        pstmt.setBigDecimal(paramIndex++,
            Objects.requireNonNullElse(data.getSalesAtMorning(), BigDecimal.ZERO));
        pstmt.setBigDecimal(paramIndex++,
            Objects.requireNonNullElse(data.getSalesAtAfternoon(), BigDecimal.ZERO));

        // 9. salesAll (BigDecimal)
        pstmt.setBigDecimal(paramIndex,
            Objects.requireNonNullElse(data.getSaleAllDay(), BigDecimal.ZERO));

        pstmt.addBatch();
      }

      pstmt.executeBatch();

    } catch (SQLException e) {
      throw new RuntimeException("批量插入 EmptyRestoreSalesData 失败", e);
    }
  }

  @Override
  @DS("clickhouse")
  public List<ErpForecastHisShopItemRespVO> fetchHistoricalDateRangeSalesWithJdbc(
      String productCode, List<LocalDate> historyDateList) {

    final int queryPageSize = 100000;
    List<ErpForecastHisShopItemRespVO> historicalSales = new ArrayList<>();

    // 1. 获取总记录数
    long totalCount = countSalesDataJdbc(productCode, historyDateList);

    // 2. 分页查询
    try (Connection conn = dataSource.getConnection()) {
      for (long offset = 0; offset < totalCount; offset += queryPageSize) {
        List<ErpForecastHisShopItemRespVO> chunk = fetchPageJdbc(
            conn, productCode, historyDateList, offset
        );
        historicalSales.addAll(chunk);
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return historicalSales;
  }

  // 统计总数方法
  protected long countSalesDataJdbc(String itemCode, List<LocalDate> historyDateList) {
    // 处理空日期列表直接返回0
    if (historyDateList == null || historyDateList.isEmpty()) {
      return 0;
    }

    // 构建动态SQL：IN子句占位符 + 可选商品编码条件
    StringBuilder placeholders = new StringBuilder();
    for (int i = 0; i < historyDateList.size(); i++) {
      placeholders.append(i == 0 ? "?" : ",?");
    }
    String sql = "SELECT COUNT(*) FROM SalesData WHERE businessDate IN (" + placeholders + ")"
        + (StringUtils.isNotBlank(itemCode) ? " AND itemCode = ?" : "");

    try (Connection conn = dataSource.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      // 设置日期参数
      for (int i = 0; i < historyDateList.size(); i++) {
        pstmt.setDate(i + 1, Date.valueOf(historyDateList.get(i)));
      }

      if (StringUtils.isNotBlank(itemCode)) {
        pstmt.setString(historyDateList.size() + 1, itemCode);
      }

      try (ResultSet rs = pstmt.executeQuery()) {
        return rs.next() ? rs.getLong(1) : 0;
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  // 分页查询方法
  protected List<ErpForecastHisShopItemRespVO> fetchPageJdbc(
      Connection conn, String itemCode, List<LocalDate> historyDateList,
      long offset) throws SQLException {

    // 构建动态SQL：IN子句占位符 + 可选商品编码条件
    StringBuilder placeholders = new StringBuilder();
    for (int i = 0; i < historyDateList.size(); i++) {
      placeholders.append(i == 0 ? "?" : ",?");
    }

    String sql = "SELECT "
        + "businessDate, shopCode, shopName, itemCode, itemName, itemPrice, "
        + "GREATEST(0, emptyMorning) AS emptyMorning, "
        + "GREATEST(0, emptyAfternoon) AS emptyAfternoon, "
        + "GREATEST(0, inventoryYesterday) AS inventoryYesterday, "
        + "GREATEST(0, deliveryMorning) AS deliveryMorning, "
        + "GREATEST(0, deliveryNoon) AS deliveryNoon, "
        + "transferQuantity, "
        + "GREATEST(0, orderAtMorning) AS orderAtMorning, "
        + "GREATEST(0, orderAtAfternoon) AS orderAtAfternoon, "
        + "GREATEST(0, inventoryToday) AS inventoryToday, "
        + "GREATEST(0, returnQuantity) AS returnQuantity, "
        + "GREATEST(0, salesBefore07) AS salesBefore07, "
        + "GREATEST(0, salesBefore08) AS salesBefore08, "
        + "GREATEST(0, salesBefore09) AS salesBefore09, "
        + "GREATEST(0, salesBefore10) AS salesBefore10, "
        + "GREATEST(0, salesBefore11) AS salesBefore11, "
        + "GREATEST(0, salesBefore12) AS salesBefore12, "
        + "GREATEST(0, salesBefore13) AS salesBefore13, "
        + "GREATEST(0, salesBefore14) AS salesBefore14, "
        + "GREATEST(0, salesBefore15) AS salesBefore15, "
        + "GREATEST(0, salesBefore16) AS salesBefore16, "
        + "GREATEST(0, salesBefore17) AS salesBefore17, "
        + "GREATEST(0, salesBefore18) AS salesBefore18, "
        + "GREATEST(0, salesBefore19) AS salesBefore19, "
        + "GREATEST(0, salesBefore20) AS salesBefore20, "
        + "GREATEST(0, salesAfter20) AS salesAfter20, "
        + "GREATEST(0, salesAll) AS salesAll "
        + "FROM SalesData "
        + "WHERE businessDate IN (" + placeholders + ")"
        + (itemCode != null ? "AND itemCode = ? " : "")
        + "ORDER BY businessDate, itemCode "
        + "LIMIT ?, ?";
    List<ErpForecastHisShopItemRespVO> result = new ArrayList<>(100000);

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      // 设置日期参数
      for (int i = 0; i < historyDateList.size(); i++) {
        pstmt.setDate(i + 1, Date.valueOf(historyDateList.get(i)));
      }

      int paramIdx = 1;
      if (itemCode != null) {
        pstmt.setString(historyDateList.size() + paramIdx, itemCode);
        paramIdx++;
      }

      pstmt.setLong(historyDateList.size() + paramIdx, offset);
      paramIdx++;
      pstmt.setInt(historyDateList.size() + paramIdx, 100000);
      paramIdx++;

      try (ResultSet rs = pstmt.executeQuery()) {
        while (rs.next()) {
          result.add(mapResultSetToVO(rs));
        }
      }
    }
    return result;
  }

  // ResultSet 映射逻辑
  private BigDecimal getSafeBigDecimal(ResultSet rs, String columnLabel) throws SQLException {
    BigDecimal value = rs.getBigDecimal(columnLabel);
    return value == null ? BigDecimal.ZERO : value;
  }

  private ErpForecastHisShopItemRespVO mapResultSetToVO(ResultSet rs) throws SQLException {
    ErpForecastHisShopItemRespVO vo = new ErpForecastHisShopItemRespVO();

    vo.setSaleDate(rs.getDate("businessDate").toLocalDate());
    vo.setShopCode(rs.getString("shopCode"));
    vo.setShopName(rs.getString("shopName"));
    vo.setItemCode(rs.getString("itemCode"));
    vo.setItemName(rs.getString("itemName"));

    vo.setItemPrice(getSafeBigDecimal(rs, "itemPrice"));

    vo.setEmptyMorning(rs.getInt("emptyMorning"));
    vo.setEmptyAfternoon(rs.getInt("emptyAfternoon"));

    vo.setInventoryYesterday(getSafeBigDecimal(rs, "inventoryYesterday"));
    vo.setDeliveryMorning(getSafeBigDecimal(rs, "deliveryMorning"));
    vo.setDeliveryNoon(getSafeBigDecimal(rs, "deliveryNoon"));
    vo.setTransferQuantity(getSafeBigDecimal(rs, "transferQuantity"));

    vo.setOrderAtMorning(getSafeBigDecimal(rs, "orderAtMorning"));
    vo.setOrderAtAfternoon(getSafeBigDecimal(rs, "orderAtAfternoon"));
    vo.setInventoryToday(getSafeBigDecimal(rs, "inventoryToday"));
    vo.setReturnQuantity(getSafeBigDecimal(rs, "returnQuantity"));

    vo.setSaleQty7(getSafeBigDecimal(rs, "salesBefore07"));
    vo.setSaleQty8(getSafeBigDecimal(rs, "salesBefore08"));
    vo.setSaleQty9(getSafeBigDecimal(rs, "salesBefore09"));
    vo.setSaleQty10(getSafeBigDecimal(rs, "salesBefore10"));
    vo.setSaleQty11(getSafeBigDecimal(rs, "salesBefore11"));
    vo.setSaleQty12(getSafeBigDecimal(rs, "salesBefore12"));
    vo.setSaleQty13(getSafeBigDecimal(rs, "salesBefore13"));
    vo.setSaleQty14(getSafeBigDecimal(rs, "salesBefore14"));
    vo.setSaleQty15(getSafeBigDecimal(rs, "salesBefore15"));
    vo.setSaleQty16(getSafeBigDecimal(rs, "salesBefore16"));
    vo.setSaleQty17(getSafeBigDecimal(rs, "salesBefore17"));
    vo.setSaleQty18(getSafeBigDecimal(rs, "salesBefore18"));
    vo.setSaleQty19(getSafeBigDecimal(rs, "salesBefore19"));
    vo.setSaleQty20(getSafeBigDecimal(rs, "salesBefore20"));
    vo.setSaleQty21(getSafeBigDecimal(rs, "salesAfter20"));

    vo.setSaleAllDay(getSafeBigDecimal(rs, "salesAll"));

    return vo;
  }

  @Override
  @DS("clickhouse")
  public void executeBatchDelete(LocalDate startDate, LocalDate endDate, String itemCode) {
    // 1. 构建删除SQL
    final String sql = "ALTER TABLE EmptyRestoreSalesData DELETE " +
        "WHERE businessDate BETWEEN ? AND ? " +
        "AND itemCode = ?";

    try (Connection conn = dataSource.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      // 2. 设置参数
      pstmt.setDate(1, java.sql.Date.valueOf(startDate));
      pstmt.setDate(2, java.sql.Date.valueOf(endDate));
      pstmt.setString(3, itemCode);

      // 3. 执行删除
      pstmt.executeUpdate();

    } catch (SQLException e) {
      throw new RuntimeException("批量删除 EmptyRestoreSalesData 失败", e);
    }
  }
}
