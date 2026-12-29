package com.example.jameai;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ImageUtilsTest {

    @Test
    public void smallPhotoIsNotResized() {
        assertEquals(1, ImageUtils.sampleSize(600, 400, 800));
    }

    @Test
    public void largePhotoIsReducedToMaxSize() {
        // 4000 / 8 = 500, which is the first power of two under 800
        assertEquals(8, ImageUtils.sampleSize(4000, 3000, 800));
    }
}