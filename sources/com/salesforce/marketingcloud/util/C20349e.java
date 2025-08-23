package com.salesforce.marketingcloud.util;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.util.e */
/* loaded from: classes11.dex */
public final class C20349e {

    /* renamed from: a */
    public static final Charset f69682a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f69683b = Charset.forName("ISO-8859-1");

    /* renamed from: c */
    public static final Charset f69684c = Charset.forName("UTF-8");

    private C20349e() {
    }

    /* renamed from: a */
    public static void m59047a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m59053b(@NonNull File file) {
        try {
            file.delete();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m59049a(File file, OutputStream outputStream) throws IOException {
        m59051a(new FileInputStream(file), outputStream);
    }

    /* renamed from: a */
    public static void m59050a(InputStream inputStream, File file) throws IOException {
        m59051a(inputStream, new FileOutputStream(file));
    }

    /* renamed from: a */
    public static void m59051a(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i14 = inputStream.read(bArr);
                if (-1 == i14) {
                    outputStream.flush();
                    m59047a((Closeable) inputStream);
                    m59047a(outputStream);
                    return;
                }
                outputStream.write(bArr, 0, i14);
            }
        } catch (Throwable th4) {
            m59047a((Closeable) inputStream);
            m59047a(outputStream);
            throw th4;
        }
    }

    /* renamed from: a */
    public static void m59048a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m59048a(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }

    /* renamed from: a */
    public static String m59046a(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i14 = reader.read(cArr);
                if (i14 == -1) {
                    String string = stringWriter.toString();
                    reader.close();
                    return string;
                }
                stringWriter.write(cArr, 0, i14);
            }
        } catch (Throwable th4) {
            reader.close();
            throw th4;
        }
    }

    /* renamed from: a */
    public static byte[] m59052a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m59051a(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        m59047a(byteArrayOutputStream);
        return byteArray;
    }
}
