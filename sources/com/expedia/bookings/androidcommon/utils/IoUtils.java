package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* loaded from: classes3.dex */
public class IoUtils {
    private static final String TMP_FILE = "mobiata-tmpfile";

    public static String convertStreamToString(InputStream inputStream) {
        return convertStreamToString(inputStream, Segment.SIZE, "UTF-8");
    }

    public static synchronized String readStringFromFile(@NonNull String str, @NonNull Context context) throws IOException {
        return convertStreamToString(new GZIPInputStream(context.openFileInput(str)));
    }

    public static synchronized void writeStringToFile(@NonNull String str, @NonNull String str2, @NonNull Context context) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new GZIPOutputStream(context.openFileOutput(TMP_FILE, 0))));
        bufferedWriter.write(str2);
        bufferedWriter.close();
        context.getFileStreamPath(TMP_FILE).renameTo(context.getFileStreamPath(str));
    }

    public static String convertStreamToString(InputStream inputStream, int i14, String str) throws IOException {
        char[] cArr = new char[i14];
        StringBuilder sb4 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str));
            while (true) {
                try {
                    int i15 = bufferedReader.read(cArr, 0, i14);
                    if (i15 == -1) {
                        return sb4.toString();
                    }
                    sb4.append(cArr, 0, i15);
                } finally {
                    bufferedReader.close();
                }
            }
        } catch (IOException e14) {
            Log.m40571w("Could not convert InputStream to String", e14);
            return null;
        }
    }
}
