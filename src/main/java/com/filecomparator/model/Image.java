package com.filecomparator.model;

import java.util.Arrays;
import java.util.Objects;

/**
 * Represents an extracted image.
 */
public class Image {

    private final byte[] imageData;
    private final String formatName; // e.g., "png", "jpeg"

    public Image(byte[] imageData, String formatName) {
        this.imageData = imageData;
        this.formatName = formatName;
    }

    public byte[] getImageData() {
        return imageData;
    }

    public String getFormatName() {
        return formatName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Image image = (Image) o;
        return Arrays.equals(imageData, image.imageData) &&
               Objects.equals(formatName, image.formatName);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(formatName);
        result = 31 * result + Arrays.hashCode(imageData);
        return result;
    }

    @Override
    public String toString() {
        return "Image{" +
                "formatName='" + formatName + '\'' +
                ", size=" + (imageData != null ? imageData.length : 0) + " bytes" +
                '}';
    }
}
