package com.example.jameai;


import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;

import java.io.IOException;
import java.io.InputStream;

/** Loads a gallery photo in a small size, so it fits in memory and in Room. */
public class ImageUtils {

    public static Bitmap decodeSmall(ContentResolver resolver, Uri uri, int maxSize) {
        try {
            // First read: only the width and height
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            InputStream boundsStream = resolver.openInputStream(uri);
            if (boundsStream == null) {
                return null;
            }
            BitmapFactory.decodeStream(boundsStream, null, options);
            boundsStream.close();

            // Second read: the real photo, made smaller
            options.inSampleSize = sampleSize(options.outWidth, options.outHeight, maxSize);
            options.inJustDecodeBounds = false;
            InputStream photoStream = resolver.openInputStream(uri);
            if (photoStream == null) {
                return null;
            }
            Bitmap photo = BitmapFactory.decodeStream(photoStream, null, options);
            photoStream.close();
            return photo;
        } catch (IOException | SecurityException e) {
            return null;
        }
    }

    /** Power of two that brings the longer side down to maxSize or less. */
    static int sampleSize(int width, int height, int maxSize) {
        int sample = 1;
        int longerSide = Math.max(width, height);
        while (longerSide / sample > maxSize) {
            sample = sample * 2;
        }
        return sample;
    }
}
