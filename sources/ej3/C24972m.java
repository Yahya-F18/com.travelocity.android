package ej3;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import okio.Utf8;

/* compiled from: UTF8Writer.java */
/* renamed from: ej3.m */
/* loaded from: classes9.dex */
public final class C24972m extends Writer {

    /* renamed from: d */
    public final C24964e f89848d;

    /* renamed from: e */
    public OutputStream f89849e;

    /* renamed from: f */
    public byte[] f89850f;

    /* renamed from: g */
    public final int f89851g;

    /* renamed from: h */
    public int f89852h = 0;

    /* renamed from: i */
    public int f89853i;

    public C24972m(C24964e c24964e, OutputStream outputStream) {
        this.f89848d = c24964e;
        this.f89849e = outputStream;
        this.f89850f = c24964e.m74170j();
        this.f89851g = r1.length - 4;
    }

    /* renamed from: b */
    public static void m74239b(int i14) throws IOException {
        throw new IOException(m74240c(i14));
    }

    /* renamed from: c */
    public static String m74240c(int i14) {
        if (i14 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i14) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i14 < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i14) + ") to output";
        }
        if (i14 <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i14) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i14) + ")";
    }

    /* renamed from: a */
    public int m74241a(int i14) throws IOException {
        int i15 = this.f89853i;
        this.f89853i = 0;
        if (i14 >= 56320 && i14 <= 57343) {
            return ((i15 - 55296) << 10) + 65536 + (i14 - Utf8.LOG_SURROGATE_HEADER);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i15) + ", second 0x" + Integer.toHexString(i14) + "; illegal combination");
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.f89849e;
        if (outputStream != null) {
            int i14 = this.f89852h;
            if (i14 > 0) {
                outputStream.write(this.f89850f, 0, i14);
                this.f89852h = 0;
            }
            OutputStream outputStream2 = this.f89849e;
            this.f89849e = null;
            byte[] bArr = this.f89850f;
            if (bArr != null) {
                this.f89850f = null;
                this.f89848d.m74180t(bArr);
            }
            outputStream2.close();
            int i15 = this.f89853i;
            this.f89853i = 0;
            if (i15 > 0) {
                m74239b(i15);
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.f89849e;
        if (outputStream != null) {
            int i14 = this.f89852h;
            if (i14 > 0) {
                outputStream.write(this.f89850f, 0, i14);
                this.f89852h = 0;
            }
            this.f89849e.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c14) throws IOException {
        write(c14);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0025, code lost:
    
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(char[] r9, int r10, int r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ej3.C24972m.write(char[], int, int):void");
    }

    @Override // java.io.Writer
    public void write(int i14) throws IOException {
        int i15;
        if (this.f89853i > 0) {
            i14 = m74241a(i14);
        } else if (i14 >= 55296 && i14 <= 57343) {
            if (i14 > 56319) {
                m74239b(i14);
            }
            this.f89853i = i14;
            return;
        }
        int i16 = this.f89852h;
        if (i16 >= this.f89851g) {
            this.f89849e.write(this.f89850f, 0, i16);
            this.f89852h = 0;
        }
        if (i14 < 128) {
            byte[] bArr = this.f89850f;
            int i17 = this.f89852h;
            this.f89852h = i17 + 1;
            bArr[i17] = (byte) i14;
            return;
        }
        int i18 = this.f89852h;
        if (i14 < 2048) {
            byte[] bArr2 = this.f89850f;
            int i19 = i18 + 1;
            bArr2[i18] = (byte) ((i14 >> 6) | 192);
            i15 = i18 + 2;
            bArr2[i19] = (byte) ((i14 & 63) | 128);
        } else if (i14 <= 65535) {
            byte[] bArr3 = this.f89850f;
            bArr3[i18] = (byte) ((i14 >> 12) | 224);
            int i24 = i18 + 2;
            bArr3[i18 + 1] = (byte) (((i14 >> 6) & 63) | 128);
            i15 = i18 + 3;
            bArr3[i24] = (byte) ((i14 & 63) | 128);
        } else {
            if (i14 > 1114111) {
                m74239b(i14);
            }
            byte[] bArr4 = this.f89850f;
            bArr4[i18] = (byte) ((i14 >> 18) | 240);
            bArr4[i18 + 1] = (byte) (((i14 >> 12) & 63) | 128);
            int i25 = i18 + 3;
            bArr4[i18 + 2] = (byte) (((i14 >> 6) & 63) | 128);
            i15 = i18 + 4;
            bArr4[i25] = (byte) ((i14 & 63) | 128);
        }
        this.f89852h = i15;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0029, code lost:
    
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(java.lang.String r9, int r10, int r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ej3.C24972m.write(java.lang.String, int, int):void");
    }
}
