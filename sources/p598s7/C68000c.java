package p598s7;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* compiled from: Encoding.java */
/* renamed from: s7.c */
/* loaded from: classes12.dex */
public class C68000c {
    /* renamed from: a */
    public static int m213410a(int i14) {
        return ((i14 + 7) & (-8)) / 8;
    }

    /* renamed from: b */
    public static byte[] m213411b(@NonNull byte[] bArr) throws IOException {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th4) {
            deflater.end();
            throw th4;
        }
    }

    @NonNull
    /* renamed from: c */
    public static RuntimeException m213412c(String str) {
        return new IllegalStateException(str);
    }

    @NonNull
    /* renamed from: d */
    public static byte[] m213413d(@NonNull InputStream inputStream, int i14) throws IOException {
        byte[] bArr = new byte[i14];
        int i15 = 0;
        while (i15 < i14) {
            int i16 = inputStream.read(bArr, i15, i14 - i15);
            if (i16 < 0) {
                throw m213412c("Not enough bytes to read: " + i14);
            }
            i15 += i16;
        }
        return bArr;
    }

    @NonNull
    /* renamed from: e */
    public static byte[] m213414e(@NonNull InputStream inputStream, int i14, int i15) throws IOException {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i15];
            byte[] bArr2 = new byte[2048];
            int i16 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i16 < i14) {
                int i17 = inputStream.read(bArr2);
                if (i17 < 0) {
                    throw m213412c("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i14 + " bytes");
                }
                inflater.setInput(bArr2, 0, i17);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i15 - iInflate);
                    i16 += i17;
                } catch (DataFormatException e14) {
                    throw m213412c(e14.getMessage());
                }
            }
            if (i16 == i14) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw m213412c("Inflater did not finish");
            }
            throw m213412c("Didn't read enough bytes during decompression. expected=" + i14 + " actual=" + i16);
        } finally {
            inflater.end();
        }
    }

    @NonNull
    /* renamed from: f */
    public static String m213415f(InputStream inputStream, int i14) throws IOException {
        return new String(m213413d(inputStream, i14), StandardCharsets.UTF_8);
    }

    /* renamed from: g */
    public static long m213416g(@NonNull InputStream inputStream, int i14) throws IOException {
        byte[] bArrM213413d = m213413d(inputStream, i14);
        long j14 = 0;
        for (int i15 = 0; i15 < i14; i15++) {
            j14 += (bArrM213413d[i15] & 255) << (i15 * 8);
        }
        return j14;
    }

    /* renamed from: h */
    public static int m213417h(@NonNull InputStream inputStream) throws IOException {
        return (int) m213416g(inputStream, 2);
    }

    /* renamed from: i */
    public static long m213418i(@NonNull InputStream inputStream) throws IOException {
        return m213416g(inputStream, 4);
    }

    /* renamed from: j */
    public static int m213419j(@NonNull InputStream inputStream) throws IOException {
        return (int) m213416g(inputStream, 1);
    }

    /* renamed from: k */
    public static int m213420k(@NonNull String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    /* renamed from: l */
    public static void m213421l(@NonNull InputStream inputStream, @NonNull OutputStream outputStream, FileLock fileLock) throws IOException {
        if (fileLock == null || !fileLock.isValid()) {
            throw new IOException("Unable to acquire a lock on the underlying file channel.");
        }
        byte[] bArr = new byte[512];
        while (true) {
            int i14 = inputStream.read(bArr);
            if (i14 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i14);
            }
        }
    }

    /* renamed from: m */
    public static void m213422m(@NonNull OutputStream outputStream, byte[] bArr) throws IOException {
        m213426q(outputStream, bArr.length);
        byte[] bArrM213411b = m213411b(bArr);
        m213426q(outputStream, bArrM213411b.length);
        outputStream.write(bArrM213411b);
    }

    /* renamed from: n */
    public static void m213423n(@NonNull OutputStream outputStream, @NonNull String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    /* renamed from: o */
    public static void m213424o(@NonNull OutputStream outputStream, long j14, int i14) throws IOException {
        byte[] bArr = new byte[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            bArr[i15] = (byte) ((j14 >> (i15 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    /* renamed from: p */
    public static void m213425p(@NonNull OutputStream outputStream, int i14) throws IOException {
        m213424o(outputStream, i14, 2);
    }

    /* renamed from: q */
    public static void m213426q(@NonNull OutputStream outputStream, long j14) throws IOException {
        m213424o(outputStream, j14, 4);
    }

    /* renamed from: r */
    public static void m213427r(@NonNull OutputStream outputStream, int i14) throws IOException {
        m213424o(outputStream, i14, 1);
    }
}
