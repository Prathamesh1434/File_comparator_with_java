package com.filecomparator.extractor;

import com.filecomparator.model.FileContent;
import com.filecomparator.model.Image;
import com.filecomparator.model.Table;
import org.apache.poi.xslf.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Extracts content from a PowerPoint file (.pptx).
 */
public class PptxExtractor implements FileExtractor {

    private static final Logger logger = LoggerFactory.getLogger(PptxExtractor.class);

    @Override
    public FileContent extract(File file) throws Exception {
        logger.info("Starting PPTX extraction from: {}", file.getAbsolutePath());
        FileContent fileContent = new FileContent(file.getAbsolutePath());

        try (FileInputStream fis = new FileInputStream(file);
             XMLSlideShow ppt = new XMLSlideShow(fis)) {

            for (XSLFSlide slide : ppt.getSlides()) {
                for (XSLFShape shape : slide.getShapes()) {
                    if (shape instanceof XSLFTextShape) {
                        XSLFTextShape textShape = (XSLFTextShape) shape;
                        fileContent.addTextContent(textShape.getText());
                    } else if (shape instanceof XSLFTable) {
                        XSLFTable pptxTable = (XSLFTable) shape;
                        Table table = new Table();
                        for (XSLFTableRow row : pptxTable.getRows()) {
                            List<String> rowData = new ArrayList<>();
                            for (XSLFTableCell cell : row.getCells()) {
                                rowData.add(cell.getText());
                            }
                            table.addRow(rowData);
                        }
                        fileContent.addTable(table);
                    } else if (shape instanceof XSLFPictureShape) {
                        XSLFPictureShape pictureShape = (XSLFPictureShape) shape;
                        XSLFPictureData pictureData = pictureShape.getPictureData();
                        byte[] data = pictureData.getData();
                        String contentType = pictureData.getContentType();
                        String format = contentType.substring(contentType.lastIndexOf('/') + 1);
                        fileContent.addImage(new Image(data, format));
                    }
                }
            }
        }

        logger.info("Finished PPTX extraction. Found {} text blocks, {} tables, and {} images.",
                fileContent.getTextContent().size(), fileContent.getTables().size(), fileContent.getImages().size());
        return fileContent;
    }
}
