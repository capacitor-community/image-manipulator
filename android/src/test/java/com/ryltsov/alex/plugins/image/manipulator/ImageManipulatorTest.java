package com.ryltsov.alex.plugins.image.manipulator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ImageManipulatorTest {

    @Test
    public void appliesPortraitBoundsBeforeQuarterTurn() {
        for (int rotation : new int[] { 90, 270 }) {
            ImageDimensions bounds = new ImageDimensions(200, 300).rotated(rotation);
            ImageDimensions scaled = ImageManipulator.getResultingImageDimensions(800, 600, bounds.width(), bounds.height());
            assertEquals(new ImageDimensions(266, 200), scaled);
            assertEquals(new ImageDimensions(0, 200), new ImageDimensions(200, 0).rotated(rotation));
        }
    }

    @Test
    public void preservesLandscapeBoundsAndNonzeroPixels() {
        assertEquals(new ImageDimensions(200, 300), new ImageDimensions(200, 300).rotated(180));
        assertEquals(new ImageDimensions(200, 150), ImageManipulator.getResultingImageDimensions(800, 600, 200, 300));
        assertEquals(new ImageDimensions(1, 1), ImageManipulator.getResultingImageDimensions(800, 600, 1, 0));
    }
}
