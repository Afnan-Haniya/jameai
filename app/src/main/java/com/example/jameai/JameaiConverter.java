package com.example.jameai;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.room.TypeConverter;
import java.io.ByteArrayOutputStream;
import java.util.Date;
public class JameaiConverter {
    @TypeConverter
    public static Long toLong(Date date) {
        if (date == null) {
            return null;
        }
        return date.getTime();
    }
    @TypeConverter
    public static Date toDate(Long date) {
        if (date == null) {
            return null;
        }
        return new Date(date);
    }
    @TypeConverter
    public static byte[] getBitmapAsByteArray(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        // JPEG keeps the photo small: Room cannot read a row larger than about 2 MB
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream);
        return outputStream.toByteArray();
    }
    @TypeConverter
    public static Bitmap getByteArrayAsBitmap(byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
    }
}
