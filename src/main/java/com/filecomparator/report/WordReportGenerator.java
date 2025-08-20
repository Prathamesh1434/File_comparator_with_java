package com.filecomparator.report;

import com.filecomparator.comparator.ComparisonResult;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileOutputStream;
import java.util.List;

/**
 * Generates a comparison report in Microsoft Word (.docx) format.
 */
public class WordReportGenerator implements ReportGenerator {

    private static final Logger logger = LoggerFactory.getLogger(WordReportGenerator.class);

    @Override
    public void generate(ComparisonResult result, String outputPath) throws Exception {
        logger.info("Generating Word report at: {}", outputPath);
        try (XWPFDocument document = new XWPFDocument()) {
            // Title
            XWPFParagraph title = document.createParagraph();
            XWPFRun titleRun = title.createRun();
            titleRun.setText("File Comparison Report");
            titleRun.setBold(true);
            titleRun.setFontSize(20);

            // File paths
            addHeading(document, "Compared Files");
            addText(document, "File 1: " + result.getFile1Path());
            addText(document, "File 2: " + result.getFile2Path());

            // Summary
            addHeading(document, "Summary");
            for (String summaryLine : result.getSummary()) {
                addText(document, "- " + summaryLine);
            }

            // Text Differences
            addSection(document, "Text Differences", result.getTextDifferences());

            // Table Differences
            addSection(document, "Table Differences", result.getTableDifferences());

            // Image Differences
            addSection(document, "Image Differences", result.getImageDifferences());

            try (FileOutputStream out = new FileOutputStream(outputPath)) {
                document.write(out);
            }
        }
        logger.info("Word report generated successfully.");
    }

    private void addHeading(XWPFDocument document, String text) {
        XWPFParagraph paragraph = document.createParagraph();
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setBold(true);
        run.setFontSize(16);
    }

    private void addText(XWPFDocument document, String text) {
        XWPFParagraph paragraph = document.createParagraph();
        XWPFRun run = paragraph.createRun();
        run.setText(text);
    }

    private void addSection(XWPFDocument document, String title, List<String> differences) {
        if (!differences.isEmpty()) {
            addHeading(document, title);
            for (String diff : differences) {
                addText(document, diff);
            }
        }
    }
}
