package com.activeandroid.util;

import android.database.Cursor;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes12.dex */
public class IOUtils {
    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e14) {
            Log.m34671e("Couldn't close closeable.", e14);
        }
    }

    public static void closeQuietly(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        try {
            cursor.close();
        } catch (Exception e14) {
            Log.m34671e("Couldn't close cursor.", e14);
        }
    }
}
