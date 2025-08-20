package com.filecomparator.comparator;

import com.filecomparator.model.FileContent;
import com.filecomparator.model.Image;
import com.filecomparator.model.Table;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

/**
 * Compares the content of two FileContent objects.
 */
public class ContentComparator {

    private static final Logger logger = LoggerFactory.getLogger(ContentComparator.class);

    public ComparisonResult compare(FileContent content1, FileContent content2) {
        logger.info("Starting comparison between {} and {}", content1.getOriginalFilePath(), content2.getOriginalFilePath());
        ComparisonResult result = new ComparisonResult(content1.getOriginalFilePath(), content2.getOriginalFilePath());

        compareText(content1.getTextContent(), content2.getTextContent(), result);
        compareTables(content1.getTables(), content2.getTables(), result);
        compareImages(content1.getImages(), content2.getImages(), result);

        if (!result.hasDifferences()) {
            result.addSummary("Files are identical.");
        } else {
            result.addSummary("Files have differences.");
        }

        logger.info("Comparison finished.");
        return result;
    }

    private void compareText(List<String> text1, List<String> text2, ComparisonResult result) {
        if (!text1.equals(text2)) {
            result.addTextDifference("Text content does not match.");
            // In a real scenario, a more detailed diff (e.g., line by line) would be generated here.
        }
    }

    private void compareTables(List<Table> tables1, List<Table> tables2, ComparisonResult result) {
        if (tables1.size() != tables2.size()) {
            result.addTableDifference("Number of tables is different: " + tables1.size() + " vs " + tables2.size());
            return;
        }

        for (int i = 0; i < tables1.size(); i++) {
            if (!tables1.get(i).equals(tables2.get(i))) {
                result.addTableDifference("Table " + (i + 1) + " does not match.");
                // A more detailed row/cell diff could be added here.
            }
        }
    }

    private void compareImages(List<Image> images1, List<Image> images2, ComparisonResult result) {
        if (images1.size() != images2.size()) {
            result.addImageDifference("Number of images is different: " + images1.size() + " vs " + images2.size());
            return;
        }

        for (int i = 0; i < images1.size(); i++) {
            Image img1 = images1.get(i);
            Image img2 = images2.get(i);

            if (!Arrays.equals(img1.getImageData(), img2.getImageData())) {
                result.addImageDifference("Image " + (i + 1) + " (format: " + img1.getFormatName() + ") does not match.");
            }
        }
    }
}
