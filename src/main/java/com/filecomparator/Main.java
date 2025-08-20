package com.filecomparator;

import com.filecomparator.comparator.ComparisonResult;
import com.filecomparator.comparator.ContentComparator;
import com.filecomparator.extractor.*;
import com.filecomparator.model.FileContent;
import com.filecomparator.report.ReportGenerator;
import com.filecomparator.report.WordReportGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        if (args.length != 3) {
            logger.error("Usage: java -jar file-comparison-tool.jar <file1> <file2> <output.docx>");
            System.exit(1);
        }

        String filePath1 = args[0];
        String filePath2 = args[1];
        String outputPath = args[2];

        try {
            File file1 = new File(filePath1);
            File file2 = new File(filePath2);

            // Extract content
            FileContent content1 = extractContent(file1);
            FileContent content2 = extractContent(file2);

            // Compare content
            ContentComparator comparator = new ContentComparator();
            ComparisonResult result = comparator.compare(content1, content2);

            // Generate report
            ReportGenerator reportGenerator = new WordReportGenerator();
            reportGenerator.generate(result, outputPath);

            logger.info("Comparison complete. Report saved to {}", outputPath);

        } catch (Exception e) {
            logger.error("An error occurred during file comparison.", e);
            System.exit(1);
        }
    }

    private static FileContent extractContent(File file) throws Exception {
        String fileName = file.getName();
        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();

        FileExtractor extractor;
        switch (extension) {
            case "txt":
                extractor = new TxtExtractor();
                break;
            case "csv":
                extractor = new CsvExtractor();
                break;
            case "xlsx":
            case "xls":
                extractor = new ExcelExtractor();
                break;
            case "pdf":
                extractor = new PdfExtractor();
                break;
            case "pptx":
                extractor = new PptxExtractor();
                break;
            default:
                throw new IllegalArgumentException("Unsupported file type: " + extension);
        }
        return extractor.extract(file);
    }
}
