package com.filecomparator.model;

import java.util.ArrayList;
import java.util.List;

/**
 * A container for all extracted content from a single file.
 */
public class FileContent {

    private final String originalFilePath;
    private final List<String> textContent;
    private final List<Table> tables;
    private final List<Image> images;

    public FileContent(String originalFilePath) {
        this.originalFilePath = originalFilePath;
        this.textContent = new ArrayList<>();
        this.tables = new ArrayList<>();
        this.images = new ArrayList<>();
    }

    public String getOriginalFilePath() {
        return originalFilePath;
    }

    public List<String> getTextContent() {
        return textContent;
    }

    public void addTextContent(String text) {
        if (text != null && !text.isBlank()) {
            this.textContent.add(text);
        }
    }

    public List<Table> getTables() {
        return tables;
    }

    public void addTable(Table table) {
        if (table != null) {
            this.tables.add(table);
        }
    }

    public List<Image> getImages() {
        return images;
    }

    public void addImage(Image image) {
        if (image != null) {
            this.images.add(image);
        }
    }

    @Override
    public String toString() {
        return "FileContent{" +
                "originalFilePath='" + originalFilePath + '\'' +
                ", textLines=" + textContent.size() +
                ", tables=" + tables.size() +
                ", images=" + images.size() +
                '}';
    }
}
