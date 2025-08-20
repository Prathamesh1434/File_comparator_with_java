package com.filecomparator.extractor;

import com.filecomparator.model.FileContent;
import com.filecomparator.model.Table;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Extracts content from a CSV file.
 */
public class CsvExtractor implements FileExtractor {

    private static final Logger logger = LoggerFactory.getLogger(CsvExtractor.class);

    @Override
    public FileContent extract(File file) throws IOException, CsvException {
        logger.info("Starting CSV extraction from: {}", file.getAbsolutePath());
        FileContent fileContent = new FileContent(file.getAbsolutePath());
        Table table = new Table();

        try (CSVReader reader = new CSVReader(new FileReader(file))) {
            List<String[]> allRows = reader.readAll();
            for (String[] row : allRows) {
                table.addRow(Arrays.asList(row));
            }
        }

        fileContent.addTable(table);
        logger.info("Finished CSV extraction. Found 1 table with {} rows.", table.getRowCount());
        return fileContent;
    }
}
