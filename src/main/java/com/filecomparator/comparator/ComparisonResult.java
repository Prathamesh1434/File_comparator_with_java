package com.filecomparator.comparator;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the results of a comparison between two files.
 */
public class ComparisonResult {

    private final String file1Path;
    private final String file2Path;
    private final List<String> summary;
    private final List<String> textDifferences;
    private final List<String> tableDifferences;
    private final List<String> imageDifferences;

    public ComparisonResult(String file1Path, String file2Path) {
        this.file1Path = file1Path;
        this.file2Path = file2Path;
        this.summary = new ArrayList<>();
        this.textDifferences = new ArrayList<>();
        this.tableDifferences = new ArrayList<>();
        this.imageDifferences = new ArrayList<>();
    }

    public void addSummary(String message) {
        summary.add(message);
    }

    public void addTextDifference(String difference) {
        textDifferences.add(difference);
    }

    public void addTableDifference(String difference) {
        tableDifferences.add(difference);
    }

    public void addImageDifference(String difference) {
        imageDifferences.add(difference);
    }

    public String getFile1Path() {
        return file1Path;
    }

    public String getFile2Path() {
        return file2Path;
    }

    public List<String> getSummary() {
        return summary;
    }

    public List<String> getTextDifferences() {
        return textDifferences;
    }

    public List<String> getTableDifferences() {
        return tableDifferences;
    }

    public List<String> getImageDifferences() {
        return imageDifferences;
    }

    public boolean hasDifferences() {
        return !textDifferences.isEmpty() || !tableDifferences.isEmpty() || !imageDifferences.isEmpty();
    }
}
