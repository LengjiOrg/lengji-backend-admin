package cn.iocoder.yudao.module.erp.service.forecastSales;

import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.*;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastSales.ErpForecastSalesMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * ERP 销售模型预测 Service 实现类
 *
 * @author zone peng
 */

@Service
@Validated
@Slf4j
public class ErpForecastSalesServiceImpl implements ErpForecastSalesService {

    // 预加载Python脚本内容到内存
    private static final String DAILY_FORECAST_PYTHON_SCRIPT = loadPythonScript();

    private static String loadPythonScript() {
        try (InputStream is = ErpForecastSalesServiceImpl.class.getResourceAsStream("/prophet_forecast.py")) {
            if (is == null) throw new RuntimeException("找不到脚本文件");
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("脚本加载失败", e);
        }
    }

    @Resource
    private ErpForecastSalesMapper erpForecastSalesMapper;

    @Override
    public List<ErpForecastDetailRespVO> forecastDailySaleAmount(ErpForecastSalesReqVO reqVO) {
        List<String> command = new ArrayList<>();
        command.add("python");
        command.add("-");  // 从标准输入读取脚本
        command.add("--start_date");
        command.add(formatDate(reqVO.getStartDate()));
        command.add("--end_date");
        command.add(formatDate(reqVO.getEndDate()));
        command.add("--forecast_days");
        command.add(String.valueOf(reqVO.getForecastDay()));

        try {
            Process process = new ProcessBuilder(command)
                    .redirectErrorStream(true)
                    .start();

            // 向Python进程写入脚本内容
            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(process.getOutputStream()))) {
                writer.write(DAILY_FORECAST_PYTHON_SCRIPT);
                writer.flush();
            }

            // 读取输出
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println("[Python输出] " + line);
                }
            }

            int exitCode = process.waitFor();
            System.out.println("退出码: " + exitCode);

        } catch (IOException | InterruptedException e) {
            log.error("执行异常", e);
            Thread.currentThread().interrupt();
        }

        return erpForecastSalesMapper.getForecastDailySaleAmount(reqVO);
    }

    private String formatDate(LocalDate date) {
        return date.format(DateTimeFormatter.ISO_DATE);
    }
}
