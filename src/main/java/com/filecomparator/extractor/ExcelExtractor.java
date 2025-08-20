package com.filecomparator.extractor;

import com.filecomparator.model.FileContent;
import com.filecomparator.model.Table;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Extracts content from an Excel file (.xls, .xlsx).
 */
public class ExcelExtractor implements FileExtractor {

    private static final Logger logger = LoggerFactory.getLogger(ExcelExtractor.class);

    @Override
    public FileContent extract(File file) throws Exception {
        logger.info("Starting Excel extraction from: {}", file.getAbsolutePath());
        FileContent fileContent = new FileContent(file.getAbsolutePath());

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = WorkbookFactory.create(fis)) {

            DataFormatter dataFormatter = new DataFormatter();

            for (Sheet sheet : workbook) {
                logger.info("Processing sheet: {}", sheet.getSheetName());
                Table table = new Table();
                for (Row row : sheet) {
                    List<String> rowData = new ArrayList<>();
                    for (Cell cell : row) {
                        String cellValue = dataFormatter.formatCellValue(cell);
                        rowData.add(cellValue);
                    }
                    table.addRow(rowData);
                }
                if (table.getRowCount() > 0) {
                    fileContent.addTable(table);
                }
            }
        }

        logger.info("Finished Excel extraction. Found {} tables.", fileContent.getTables().size());
        return fileContent;
    }
}
