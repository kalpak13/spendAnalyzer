package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Dto.TransactionRowDto;
import org.apache.poi.openxml4j.util.ZipSecureFile;
import org.apache.poi.ss.usermodel.*;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

@Service
public class ExcelReader implements Reader {
    List<Document> data;
    public ExcelReader(){
        data = new ArrayList<>();
    }
    public List<TransactionRowDto> read(MultipartFile file) {
        ZipSecureFile.setMinInflateRatio(0);
        List<TransactionRowDto> rows = new ArrayList<>();
        // Using try-with-resources to ensure streams and workbooks are closed
        try (InputStream fis = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(1); // Get first sheet
            Iterator<Row> rowIterator = sheet.iterator();

            if (!rowIterator.hasNext()) return rows;

            Row headerRow = rowIterator.next();
            Map<String, Integer> headerMap = buildHeaderMap(headerRow);

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();

                if (isRowEmpty(row)) continue;

                TransactionRowDto dto = new TransactionRowDto(
                        getCellValue(row, headerMap, "Date"),
                        getCellValue(row, headerMap, "Time"),
                        getCellValue(row, headerMap, "Transaction Details"),
                        getCellValue(row, headerMap, "Other Transaction Details (UPI ID or A/c No)"),
                        getCellValue(row, headerMap, "Your Account"),
                        getCellValue(row, headerMap, "Amount"),
                        getCellValue(row, headerMap, "UPI Ref No."),
                        getCellValue(row, headerMap, "Order ID"),
                        getCellValue(row, headerMap, "Remarks"),
                        getCellValue(row, headerMap, "Tags"),
                        getCellValue(row, headerMap, "Comment")
                );

                rows.add(dto);
            }

        }
         catch (IOException e) {
            e.printStackTrace();
        }
        return rows;
    }

    private Map<String, Integer> buildHeaderMap(Row headerRow) {
        Map<String, Integer> map = new HashMap<>();
        for (Cell cell : headerRow) {
            map.put(cell.getStringCellValue().trim(), cell.getColumnIndex());
        }
        return map;
    }

    private String getCellValue(Row row, Map<String, Integer> headerMap, String header) {
        Integer index = headerMap.get(header);
        if (index == null) return "";
        Cell cell = row.getCell(index, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    yield cell.getLocalDateTimeCellValue().toString();
                }
                yield DataFormatterHolder.FORMATTER.formatCellValue(cell).trim();
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> DataFormatterHolder.FORMATTER.formatCellValue(cell).trim();
            default -> "";
        };
    }

    private boolean isRowEmpty(Row row) {
        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                return false;
            }
        }
        return true;
    }

    static class DataFormatterHolder {
        static final DataFormatter FORMATTER = new DataFormatter();
    }

    @Override
    public List<Document> getData() {
        return data;
    }
}
