package com.filecomparator.extractor;

import com.filecomparator.model.FileContent;
import com.filecomparator.model.Image;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Iterator;

/**
 * Extracts content from a PDF file.
 */
public class PdfExtractor implements FileExtractor {

    private static final Logger logger = LoggerFactory.getLogger(PdfExtractor.class);

    @Override
    public FileContent extract(File file) throws Exception {
        logger.info("Starting PDF extraction from: {}", file.getAbsolutePath());
        FileContent fileContent = new FileContent(file.getAbsolutePath());

        try (PDDocument document = PDDocument.load(file)) {
            // Extract text
            PDFTextStripper pdfStripper = new PDFTextStripper();
            String text = pdfStripper.getText(document);
            fileContent.addTextContent(text);

            // Extract images
            for (PDPage page : document.getPages()) {
                PDResources resources = page.getResources();
                Iterable<org.apache.pdfbox.cos.COSName> xObjectNames = resources.getXObjectNames();

                for (org.apache.pdfbox.cos.COSName cosName : xObjectNames) {
                    if (resources.isImageXObject(cosName)) {
                        PDImageXObject imageXObject = (PDImageXObject) resources.getXObject(cosName);
                        String format = imageXObject.getSuffix();
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        ImageIO.write(imageXObject.getImage(), format, baos);
                        baos.flush();
                        Image image = new Image(baos.toByteArray(), format);
                        fileContent.addImage(image);
                        baos.close();
                    }
                }
            }
        }

        logger.info("Finished PDF extraction. Found {} text blocks and {} images.",
                fileContent.getTextContent().size(), fileContent.getImages().size());
        return fileContent;
    }
}
