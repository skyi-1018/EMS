package com.songfu.utils;

import com.songfu.model.ProcessProductionArea;
import com.songfu.pojo.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Component
@Slf4j
public class MonthlyReportExportUtil {

    public XSSFWorkbook exportMonthlyReport(
            List<BizExpenditure> expenditureList, // 支出列表
            List<BizRevenue> revenueList, // 收入列表
            List<BizMaterialIn> materialInList, // 普通材料进料列表
            List<BizFilmIn> filmInList, // 膜材料进料列表
            List<BizOrder> orderList, // 订单列表
            List<BizMaterialUse> materialUseList, // 普通材料用料列表
            List<BizFilmUse> filmUseList, // 膜材料用料列表
            List<ProcessProductionArea> processProductionAreaList // 各工艺生产面积列表
    ) {
        // 1.创建工作薄
        XSSFWorkbook workbook = new XSSFWorkbook();

        // 2.创建利润表
        XSSFSheet profitSheet = workbook.createSheet("利润");

        // 3.样式设置
        XSSFCellStyle numberCellStyle_0 = workbook.createCellStyle();
        DataFormat dataFormat = workbook.createDataFormat();
        numberCellStyle_0.setDataFormat(dataFormat.getFormat("0_);-0"));

        XSSFCellStyle numberCellStyle_1 = workbook.createCellStyle();
        numberCellStyle_1.setDataFormat(dataFormat.getFormat("0.0_);-0.0"));

        XSSFCellStyle numberCellStyle_2 = workbook.createCellStyle();
        numberCellStyle_2.setDataFormat(dataFormat.getFormat("0.00_);-0.00"));

        XSSFCellStyle numberCellStyle_3 = workbook.createCellStyle();
        numberCellStyle_3.setDataFormat(dataFormat.getFormat("0.000_);-0.000"));

        XSSFCellStyle dateStyle = workbook.createCellStyle();
        dateStyle.setDataFormat(dataFormat.getFormat("yyyy年MM月dd日"));

        // 4. 构建表头
        XSSFRow profitHeaderRow = profitSheet.createRow(0);
        String[] profitHeaders = {"支出项目", "金额", "", "收入项目", "金额"};
        for (int colIndex = 0; colIndex < profitHeaders.length; colIndex++) {
            profitHeaderRow.createCell(colIndex).setCellValue(profitHeaders[colIndex]);
        }



        log.info(expenditureList.toString());
        // 5. 循环写入支出数据
        int expenditurePoiRowIndex = 1; // POI索引，从0开始
        for (BizExpenditure expenditure : expenditureList) {
            XSSFRow row = profitSheet.createRow(expenditurePoiRowIndex);

            // 写入数据
            row.createCell(0).setCellValue(expenditure.getName()); // 项目名
            Cell amount = row.createCell( 1); // 金额
            amount.setCellValue(expenditure.getAmount());
            amount.setCellStyle(numberCellStyle_2);

            expenditurePoiRowIndex++;
        }

        // 6. 循环写入收入数据
        int revenuePoiRowIndex = 1;
        for (BizRevenue revenue : revenueList) {
            XSSFRow row = profitSheet.getRow(revenuePoiRowIndex);

            if (row == null) {
                row = profitSheet.createRow(revenuePoiRowIndex);
            }

            row.createCell(3).setCellValue(revenue.getName());
            Cell amount = row.createCell(4);
            amount.setCellValue(revenue.getAmount());
            amount.setCellStyle(numberCellStyle_2);

            revenuePoiRowIndex++;
        }

        int maxRowIndex = Math.max(expenditurePoiRowIndex, revenuePoiRowIndex);
        XSSFRow profitRow = profitSheet.createRow(maxRowIndex);
        if (!expenditureList.isEmpty()) {
            profitRow.createCell(0).setCellValue("总计");
            profitRow.createCell(1).setCellFormula("SUM(B2:B" + expenditurePoiRowIndex + ")");
        }
        if (!revenueList.isEmpty()) {
            profitRow.createCell(3).setCellValue("总计");
            profitRow.createCell(4).setCellFormula("SUM(E2:E" + revenuePoiRowIndex + ")");
        }
        if (!expenditureList.isEmpty() && !revenueList.isEmpty()) {
            profitRow.createCell(5).setCellValue("利润");
            profitRow.createCell(6).setCellFormula("E" + (maxRowIndex + 1) + "-B" + (maxRowIndex + 1));
        }


        // 设置列宽度
        profitSheet.setColumnWidth(0, 12 * 256);
        profitSheet.setColumnWidth(1, 12 * 256);
        profitSheet.setColumnWidth(2, 12 * 256);
        profitSheet.setColumnWidth(3, 12 * 256);
        profitSheet.setColumnWidth(4, 12 * 256);
        profitSheet.setColumnWidth(5, 12 * 256);
        profitSheet.setColumnWidth(6, 12 * 256);

        // 创建普通进料表
        XSSFSheet materialInSheet = workbook.createSheet("普通进料");
        int materialInPoiRowIndex = 1;

        // 构建表头
        XSSFRow materialInHeaderRow = materialInSheet.createRow(0);
        String[] materialInHeaders = {"进料日期", "材料", "单价", "数量", "金额", "备注"};
        for (int colIndex = 0; colIndex < materialInHeaders.length; colIndex++) {
            materialInHeaderRow.createCell(colIndex).setCellValue(materialInHeaders[colIndex]);
        }

        for (BizMaterialIn materialIn : materialInList) {
            XSSFRow row = materialInSheet.createRow(materialInPoiRowIndex);
            int showRowIndex = materialInPoiRowIndex + 1;
            Cell inDate = row.createCell(0);
            inDate.setCellValue(materialIn.getInDate());
            inDate.setCellStyle(dateStyle);
            row.createCell(1).setCellValue(materialIn.getMaterialName());
            Cell unitPrice = row.createCell(2);
            unitPrice.setCellValue(materialIn.getUnitPrice());
            unitPrice.setCellStyle(numberCellStyle_2);
            Cell quantity = row.createCell(3);
            quantity.setCellValue(materialIn.getQuantity());
            quantity.setCellStyle(numberCellStyle_0);
            Cell amount = row.createCell(4);
            amount.setCellFormula("ROUND(C" + showRowIndex + "*D" + showRowIndex + ", 2)");
            amount.setCellStyle(numberCellStyle_2);
            row.createCell(5).setCellValue(materialIn.getRemark());

            materialInPoiRowIndex++;
        }

        // 合计
        if (!materialInList.isEmpty()) {
            XSSFRow materialInTotalRow = materialInSheet.createRow(materialInPoiRowIndex);
            materialInTotalRow.createCell(3).setCellValue("合计");
            materialInTotalRow.createCell(4).setCellFormula("SUM(E2:E" + materialInPoiRowIndex + ")");
        }

        // 设置列宽度
        materialInSheet.setColumnWidth(0, 17 * 256);
        materialInSheet.setColumnWidth(1, 12 * 256);
        materialInSheet.setColumnWidth(2, 8 * 256);
        materialInSheet.setColumnWidth(3, 8 * 256);
        materialInSheet.setColumnWidth(4, 12 * 256);
        materialInSheet.setColumnWidth(5, 40 * 256);


        // 创建膜进料表
        XSSFSheet filmInSheet = workbook.createSheet("膜进料");
        int filmInPoiRowIndex = 1;

        // 构建表头
        XSSFRow filmInHeaderRow = filmInSheet.createRow(0);
        String[] filmInHeaders = {"进料日期", "膜类型", "厚度", "规格", "重量", "单价", "金额", "备注"};
        for (int colIndex = 0; colIndex < filmInHeaders.length; colIndex++) {
            filmInHeaderRow.createCell(colIndex).setCellValue(filmInHeaders[colIndex]);
        }

        for (BizFilmIn filmIn : filmInList) {
            XSSFRow row = filmInSheet.createRow(filmInPoiRowIndex);
            int showRowIndex = filmInPoiRowIndex + 1;
            Cell inDate = row.createCell(0);
            inDate.setCellValue(filmIn.getInDate());
            inDate.setCellStyle(dateStyle);
            row.createCell(1).setCellValue(filmIn.getFilmName());
            Cell thickness = row.createCell(2);
            thickness.setCellValue(filmIn.getThickness());
            thickness.setCellStyle(numberCellStyle_0);
            Cell spec = row.createCell(3);
            spec.setCellValue(filmIn.getSpec());
            spec.setCellStyle(numberCellStyle_1);
            Cell weight = row.createCell(4);
            weight.setCellValue(filmIn.getWeight());
            weight.setCellStyle(numberCellStyle_1);
            Cell unitPrice = row.createCell(5);
            unitPrice.setCellValue(filmIn.getUnitPrice());
            unitPrice.setCellStyle(numberCellStyle_1);
            Cell amount = row.createCell(6);
            amount.setCellFormula("ROUND(E" + showRowIndex + "*F" + showRowIndex + ", 2)");
            amount.setCellStyle(numberCellStyle_2);
            row.createCell(7).setCellValue(filmIn.getRemark());

            filmInPoiRowIndex++;
        }

        // 合计
        if (!filmInList.isEmpty()) {
            XSSFRow filmInTotalRow = filmInSheet.createRow(filmInPoiRowIndex);
            filmInTotalRow.createCell(5).setCellValue("合计");
            filmInTotalRow.createCell(6).setCellFormula("SUM(G2:G" + filmInPoiRowIndex + ")");
        }

        // 设置列宽度
        filmInSheet.setColumnWidth(0, 17 * 256);
        filmInSheet.setColumnWidth(1, 12 * 256);
        filmInSheet.setColumnWidth(2, 8 * 256);
        filmInSheet.setColumnWidth(3, 8 * 256);
        filmInSheet.setColumnWidth(4, 8 * 256);
        filmInSheet.setColumnWidth(5, 8 * 256);
        filmInSheet.setColumnWidth(6, 12 * 256);
        filmInSheet.setColumnWidth(7, 40 * 256);


        // 创建订单表
        XSSFSheet orderSheet = workbook.createSheet("订单");
        int orderPoiRowIndex = 1;

        // 构建表头
        XSSFRow orderHeaderRow = orderSheet.createRow(0);
        String[] orderHeaders = {"客户", "工艺", "产品名称", "日期", "单号", "规格一", "规格二", "数量", "单价", "金额", "备注"};
        for (int colIndex = 0; colIndex < orderHeaders.length; colIndex++){
            orderHeaderRow.createCell(colIndex).setCellValue(orderHeaders[colIndex]);
        }

        for (BizOrder order : orderList) {
            XSSFRow row = orderSheet.createRow(orderPoiRowIndex);
            int showRowIndex = orderPoiRowIndex + 1;

            row.createCell(0).setCellValue(order.getCustomerName());
            row.createCell(1).setCellValue(order.getProcessName());
            row.createCell(2).setCellValue(order.getProductName());

            Cell orderDate = row.createCell(3);
            orderDate.setCellValue(order.getOrderDate());
            orderDate.setCellStyle(dateStyle);

            row.createCell(4).setCellValue(order.getId());

            Cell spec1 = row.createCell(5);
            spec1.setCellValue(order.getSpec1().doubleValue());
            spec1.setCellStyle(numberCellStyle_1);

            Cell spec2 = row.createCell(6);  // G
            spec2.setCellValue(order.getSpec2().doubleValue());
            spec2.setCellStyle(numberCellStyle_1);

            Cell quantity = row.createCell(7);  // H
            quantity.setCellValue(order.getQuantity());
            quantity.setCellStyle(numberCellStyle_0);

            Cell unitPrice = row.createCell(8);  // I
            String remark = order.getRemark();
            if (order.getSpecialUnitPrice() != null && order.getSpecialUnitPrice().compareTo(BigDecimal.ZERO) != 0) {
                order.setUnitPrice(order.getSpecialUnitPrice());
                remark += "(特价)";
            }
            unitPrice.setCellValue(order.getUnitPrice().doubleValue());
            unitPrice.setCellStyle(numberCellStyle_3);

            Cell totalCell = row.createCell(9);
            totalCell.setCellFormula("ROUND(F" + showRowIndex + "*G" + showRowIndex + "*H" + showRowIndex + "*I" + showRowIndex + "*0.0001, 2)");  // 修复精度问题
            totalCell.setCellStyle(numberCellStyle_2);
            row.createCell(10).setCellValue(remark);

            orderPoiRowIndex++;
        }

        // 合计
        if (!orderList.isEmpty()) {
            XSSFRow orderTotalRow = orderSheet.createRow(orderPoiRowIndex);
            orderTotalRow.createCell(8).setCellValue("合计");
            orderTotalRow.createCell(9).setCellFormula("SUM(J2:J" + orderPoiRowIndex + ")");
        }

        // 设置列宽度
        orderSheet.setColumnWidth(0, 12 * 256);
        orderSheet.setColumnWidth(1, 12 * 256);
        orderSheet.setColumnWidth(2, 30 * 256);
        orderSheet.setColumnWidth(3, 17 * 256);
        orderSheet.setColumnWidth(4, 8 * 256);
        orderSheet.setColumnWidth(5, 8 * 256);
        orderSheet.setColumnWidth(6, 8 * 256);
        orderSheet.setColumnWidth(7, 9 * 256);
        orderSheet.setColumnWidth(8, 7 * 256);
        orderSheet.setColumnWidth(9, 11 * 256);
        orderSheet.setColumnWidth(10, 40 * 256);

        // 创建用料表
        XSSFSheet materialUseSheet = workbook.createSheet("用料");
        int materialUsePoiRowIndex = 1;

        // 构建表头
        XSSFRow materialUseHeaderRow = materialUseSheet.createRow(0);
        String[] materialUseHeaders = {"材料", "数量", "单位", "单价", "金额", "备注"};
        for (int colIndex = 0; colIndex < materialUseHeaders.length; colIndex++){
            materialUseHeaderRow.createCell(colIndex).setCellValue(materialUseHeaders[colIndex]);
        }

        for(BizMaterialUse materialUse : materialUseList) {
            XSSFRow row = materialUseSheet.createRow(materialUsePoiRowIndex);
            int showRowIndex = materialUsePoiRowIndex + 1;

            row.createCell(0).setCellValue(materialUse.getMaterialName());

            Cell quantity = row.createCell(1);
            quantity.setCellValue(materialUse.getQuantity());
            quantity.setCellStyle(numberCellStyle_0);

            row.createCell(2).setCellValue(materialUse.getUnit());

            Cell unitPrice = row.createCell(3);
            unitPrice.setCellValue(materialUse.getUnitPrice());
            unitPrice.setCellStyle(numberCellStyle_2);

            Cell amount = row.createCell(4);
            amount.setCellFormula("ROUND(B" + showRowIndex + "*D" + showRowIndex + ", 2)");
            amount.setCellStyle(numberCellStyle_2);

            row.createCell(5).setCellValue(materialUse.getRemark());

            materialUsePoiRowIndex++;
        }

        for (BizFilmUse filmUse : filmUseList) {
            XSSFRow row = materialUseSheet.createRow(materialUsePoiRowIndex);
            int showRowIndex = materialUsePoiRowIndex + 1;

            log.info("filmUse: {}", filmUse);

            row.createCell(0).setCellValue(filmUse.getFilmName());

            Cell quantity = row.createCell(1);
            quantity.setCellValue(filmUse.getQuantity());
            quantity.setCellStyle(numberCellStyle_0);

            row.createCell(2).setCellValue("m²");

            Cell unitPrice = row.createCell(3);
            unitPrice.setCellValue(filmUse.getUnitPrice());
            unitPrice.setCellStyle(numberCellStyle_2);

            Cell amount = row.createCell(4);
            amount.setCellFormula("ROUND(B" + showRowIndex + "*D" + showRowIndex + ", 2)");
            amount.setCellStyle(numberCellStyle_2);

            row.createCell(5).setCellValue(filmUse.getRemark());

            materialUsePoiRowIndex++;
        }
        // 合计
        if (!materialUseList.isEmpty() || !filmUseList.isEmpty()) {
            XSSFRow materialUseTotalRow = materialUseSheet.createRow(materialUsePoiRowIndex);
            materialUseTotalRow.createCell(3).setCellValue("合计");
            materialUseTotalRow.createCell(4).setCellFormula("SUM(E2:E" + materialUsePoiRowIndex + ")");
        }

        // 设置列宽度
        materialUseSheet.setColumnWidth(0, 12 * 256);
        materialUseSheet.setColumnWidth(1, 10 * 256);
        materialUseSheet.setColumnWidth(2, 6 * 256);
        materialUseSheet.setColumnWidth(3, 10 * 256);
        materialUseSheet.setColumnWidth(4, 12 * 256);
        materialUseSheet.setColumnWidth(5, 30 * 256);

        // 创建生产面积表
        XSSFSheet productionAreaSheet = workbook.createSheet("生产面积");
        int productionAreaPoiRowIndex = 1;

        // 构建表头
        XSSFRow productionAreaHeaderRow = productionAreaSheet.createRow(0);
        String[] productionAreaHeaders = {"工艺", "面积", "金额"};
        for (int colIndex = 0; colIndex < productionAreaHeaders.length; colIndex++){
            productionAreaHeaderRow.createCell(colIndex).setCellValue(productionAreaHeaders[colIndex]);
        }

        for(ProcessProductionArea productionArea : processProductionAreaList) {
            XSSFRow row = productionAreaSheet.createRow(productionAreaPoiRowIndex);

            row.createCell(0).setCellValue(productionArea.getProcessName());

            Cell area = row.createCell(1);
            area.setCellValue(productionArea.getArea());
            area.setCellStyle(numberCellStyle_2);

            Cell amount = row.createCell(2);
            amount.setCellValue(productionArea.getAmount());
            amount.setCellStyle(numberCellStyle_2);

            productionAreaPoiRowIndex++;
        }


        // 设置列宽度
        productionAreaSheet.setColumnWidth(0, 12 * 256);
        productionAreaSheet.setColumnWidth(1, 12 * 256);
        productionAreaSheet.setColumnWidth(2, 12 * 256);

        return workbook;
    }

    /*
    * 转为字节数据
     */
    public byte[] buildBytes(XSSFWorkbook workbook) throws IOException {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream(); workbook) {
            workbook.write(bos);
            return bos.toByteArray();
        }
    }
}
