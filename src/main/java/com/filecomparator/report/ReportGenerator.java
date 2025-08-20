package com.filecomparator.report;

import com.filecomparator.comparator.ComparisonResult;

/**
 * Interface for generating a comparison report.
 */
public interface ReportGenerator {

    /**
     * Generates a report from the given comparison result.
     *
     * @param result      The result of the file comparison.
     * @param outputPath  The path where the report file should be saved.
     * @throws Exception  if an error occurs during report generation.
     */
    void generate(ComparisonResult result, String outputPath) throws Exception;
}
