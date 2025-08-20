package com.filecomparator.extractor;

import com.filecomparator.model.FileContent;

import java.io.File;

/**
 * Interface for all file content extractors.
 */
public interface FileExtractor {

    /**
     * Extracts content from the given file.
     *
     * @param file The file to process.
     * @return A FileContent object containing the extracted text, tables, and images.
     * @throws Exception if an error occurs during extraction.
     */
    FileContent extract(File file) throws Exception;
}
