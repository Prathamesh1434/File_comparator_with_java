package com.filecomparator.extractor;

import com.filecomparator.model.FileContent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

/**
 * Extracts content from a plain text file (.txt).
 */
public class TxtExtractor implements FileExtractor {

    private static final Logger logger = LoggerFactory.getLogger(TxtExtractor.class);

    @Override
    public FileContent extract(File file) throws Exception {
        logger.info("Starting text extraction from: {}", file.getAbsolutePath());
        FileContent fileContent = new FileContent(file.getAbsolutePath());

        List<String> lines = Files.readAllLines(file.toPath());
        for (String line : lines) {
            fileContent.addTextContent(line);
        }

        logger.info("Finished text extraction. Found {} lines.", lines.size());
        return fileContent;
    }
}
