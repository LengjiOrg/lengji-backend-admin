package cn.iocoder.yudao.module.erp.service.pyService;

import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyRatioDTO;
import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyTotalDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PyFunctionServiceImpl implements PyFunctionService {

  // 从配置文件注入敏感信息
  @Value("${erp_py.clickhouse.host}")
  private String clickhouseHost;
  @Value("${erp_py.clickhouse.port}")
  private String clickhousePort;
  @Value("${erp_py.clickhouse.user}")
  private String clickhouseUser;
  @Value("${erp_py.clickhouse.password}")
  private String clickhousePassword;
  @Value("${erp_py.clickhouse.database}")
  private String clickhouseDatabase;

  // 常量定义
  private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
  private static final List<String> FQFP_ITEMS = List.of(
      "11002000", "11003000", "11004000", "11005000"
  );
  private static final String PY_SCRIPT_PATH_TOTAL = "/scripts/fqfp_daily_total_prophet_forecast.py";
  private static final String PY_SCRIPT_PATH_RATIO = "/scripts/fqfp_daily_ratio_forecast.py";

  @Override
  public List<ForecastFQFPDailyTotalDTO> forecastFQFPDailyQty(LocalDate forecastStartDate, LocalDate forecastEndDate) {
    try {
      // 计算预测天数
      long days = ChronoUnit.DAYS.between(forecastStartDate, forecastEndDate) + 1;

      // 构建参数
      Map<String, String> params = new LinkedHashMap<>();
      params.put("--start_date", forecastStartDate.format(DATE_FORMATTER));
      params.put("--forecast_days", String.valueOf(days));
      addClickhouseParams(params);

      // 执行脚本
      String output = executePythonScript(PY_SCRIPT_PATH_TOTAL, params);
      return parseOutput(output, new TypeReference<>() {});
    } catch (Exception e) {
      log.error("肺片总量预测失败", e);
      return Collections.emptyList();
    }
  }

  @Override
  public List<ForecastFQFPDailyRatioDTO> forecastFQFPDailyRatio(LocalDate forecastStartDate, LocalDate forecastEndDate) {
    try {
      // 生成日期列表
      List<LocalDate> predDates = forecastStartDate.datesUntil(forecastEndDate.plusDays(1))
          .collect(Collectors.toList());

      // 构建参数
      Map<String, String> params = new LinkedHashMap<>();
      params.put("--pred_dates", formatDates(predDates));
      params.put("--items", String.join(",", FQFP_ITEMS));
      params.put("--weeks_for_dow", "12");
      params.put("--recent_days", "28");
      params.put("--auto_lambda", "1");
      addClickhouseParams(params);

      // 执行脚本
      String output = executePythonScript(PY_SCRIPT_PATH_RATIO, params);
      return parseOutput(output, new TypeReference<>() {});
    } catch (Exception e) {
      log.error("肺片占比预测失败", e);
      return Collections.emptyList();
    }
  }

  // 公共Python执行方法
  private String executePythonScript(String scriptPath, Map<String, String> params) throws Exception {
    try (InputStream is = getClass().getResourceAsStream(scriptPath)) {
      if (is == null) {
        throw new RuntimeException("Python脚本未找到: " + scriptPath);
      }

      // 创建临时文件
      Path tempScript = Files.createTempFile("py_script_", ".py");
      Files.copy(is, tempScript, StandardCopyOption.REPLACE_EXISTING);
      log.debug("创建临时脚本: {}", tempScript);

      try {
        // 构建命令
        List<String> command = new ArrayList<>();
        command.add("python");
        command.add(tempScript.toAbsolutePath().toString());

        // 添加参数
        params.forEach((k, v) -> {
          command.add(k);
          command.add(v);
        });

        // 执行进程
        Process process = new ProcessBuilder(command)
            .redirectErrorStream(true)
            .start();

        log.info("执行命令: {}", String.join(" ", command));

        // 读取输出
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
            new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {

          String line;
          while ((line = reader.readLine()) != null) {
            log.debug("[PYTHON] {}", line);
            output.append(line).append("\n");
          }
        }

        // 等待执行完成（带超时）
        if (!process.waitFor(10, TimeUnit.MINUTES)) {
          process.destroyForcibly();
          throw new RuntimeException("Python脚本执行超时");
        }

        if (process.exitValue() != 0) {
          throw new RuntimeException("Python脚本异常退出: " + process.exitValue());
        }

        return output.toString();
      } finally {
        // 确保删除临时文件
        Files.deleteIfExists(tempScript);
      }
    }
  }

  // 添加Clickhouse连接参数
  private void addClickhouseParams(Map<String, String> params) {
    params.put("--ch_host", clickhouseHost);
    params.put("--ch_port", clickhousePort);
    params.put("--ch_user", clickhouseUser);
    params.put("--ch_password", clickhousePassword);
    params.put("--ch_database", clickhouseDatabase);
  }

  // JSON解析方法
  private <T> List<T> parseOutput(String output, TypeReference<List<T>> typeRef) {
    try {
      if (output.isBlank()) {
        return Collections.emptyList();
      }

      // 尝试提取最后有效行
      String[] lines = output.split("\n");
      String lastLine = lines[lines.length - 1].trim();

      if (lastLine.isEmpty() && lines.length > 1) {
        lastLine = lines[lines.length - 2].trim();
      }

      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
      return objectMapper.readValue(lastLine, typeRef);

    } catch (Exception e) {
      log.error("解析Python输出失败", e);
      return Collections.emptyList();
    }
  }

  // 日期格式化工具
  private String formatDates(List<LocalDate> dates) {
    return dates.stream()
        .map(DATE_FORMATTER::format)
        .reduce((a, b) -> a + "," + b)
        .orElse("");
  }
}