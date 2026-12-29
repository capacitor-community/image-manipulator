package com.ryltsov.alex.plugins.image.manipulator;

public record ImageDimensions(int width, int height) {
    ImageDimensions rotated(int degrees) {
        return degrees == 90 || degrees == 270 ? new ImageDimensions(height, width) : this;
    }
}
