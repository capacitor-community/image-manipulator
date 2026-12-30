package com.ryltsov.alex.plugins.image.manipulator;

import static org.junit.Assert.*;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import java.io.FileOutputStream;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ImageManipulatorInstrumentedTest {

    private final Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
    private final ImageManipulator plugin = new ImageManipulator(context, "https://localhost");

    @Test
    public void preservesRotatedJpegWhenItsDisplayedSizeFits() throws Exception {
        for (int orientation : new int[] { ExifInterface.ORIENTATION_ROTATE_90, ExifInterface.ORIENTATION_ROTATE_270 }) {
            File file = File.createTempFile("portrait", ".jpg", context.getCacheDir());
            try {
                Bitmap bitmap = Bitmap.createBitmap(800, 600, Bitmap.Config.ARGB_8888);
                try (FileOutputStream stream = new FileOutputStream(file)) {
                    assertTrue(bitmap.compress(Bitmap.CompressFormat.JPEG, 95, stream));
                }
                ExifInterface exif = new ExifInterface(file.getPath());
                exif.setAttribute(ExifInterface.TAG_ORIENTATION, Integer.toString(orientation));
                exif.saveAttributes();

                String uri = Uri.fromFile(file).toString();
                assertUnchangedPortrait(uri, 600, 800);
                assertUnchangedPortrait(uri, 601, 801);
                assertUnchangedPortrait(uri, 600, 0);
                assertUnchangedPortrait(uri, 0, 800);
            } finally {
                file.delete();
            }
        }
    }

    private void assertUnchangedPortrait(String uri, int width, int height) throws Exception {
        ImageResizingResult result = plugin.resize(uri, "ResizedImages", null, 95, width, height, true);
        assertFalse(result.resized());
        assertEquals(uri, result.imagePath());
        assertEquals(600, result.originalWidth());
        assertEquals(800, result.originalHeight());
        assertEquals(600, result.resizedWidth());
        assertEquals(800, result.resizedHeight());
        assertEquals(new ImageDimensions(600, 800), plugin.getDimensions(result.imagePath()));
    }
}
