package mx3;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import okio.Utf8;

/* compiled from: Base64.java */
/* renamed from: mx3.a */
/* loaded from: classes11.dex */
public class C53337a {

    /* renamed from: a */
    public static final byte[] f213807a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b */
    public static final byte[] f213808b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: c */
    public static final byte[] f213809c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: d */
    public static final byte[] f213810d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, Utf8.REPLACEMENT_BYTE, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: e */
    public static final byte[] f213811e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: f */
    public static final byte[] f213812f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, Utf8.REPLACEMENT_BYTE, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: d */
    public static int m167173d(byte[] bArr, int i14, byte[] bArr2, int i15, int i16) {
        int i17;
        int i18;
        if (bArr == null) {
            throw new IllegalArgumentException("Source array was null.");
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Destination array was null.");
        }
        if (i14 < 0 || (i17 = i14 + 3) >= bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i14)));
        }
        if (i15 < 0 || (i18 = i15 + 2) >= bArr2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i15)));
        }
        byte[] bArrM167180k = m167180k(i16);
        byte b14 = bArr[i14 + 2];
        if (b14 == 61) {
            bArr2[i15] = (byte) ((((bArrM167180k[bArr[i14 + 1]] & 255) << 12) | ((bArrM167180k[bArr[i14]] & 255) << 18)) >>> 16);
            return 1;
        }
        byte b15 = bArr[i17];
        if (b15 == 61) {
            int i19 = ((bArrM167180k[bArr[i14 + 1]] & 255) << 12) | ((bArrM167180k[bArr[i14]] & 255) << 18) | ((bArrM167180k[b14] & 255) << 6);
            bArr2[i15] = (byte) (i19 >>> 16);
            bArr2[i15 + 1] = (byte) (i19 >>> 8);
            return 2;
        }
        int i24 = ((bArrM167180k[bArr[i14 + 1]] & 255) << 12) | ((bArrM167180k[bArr[i14]] & 255) << 18) | ((bArrM167180k[b14] & 255) << 6) | (bArrM167180k[b15] & 255);
        bArr2[i15] = (byte) (i24 >> 16);
        bArr2[i15 + 1] = (byte) (i24 >> 8);
        bArr2[i18] = (byte) i24;
        return 3;
    }

    /* renamed from: e */
    public static byte[] m167174e(byte[] bArr, int i14, int i15, byte[] bArr2, int i16, int i17) {
        byte[] bArrM167179j = m167179j(i17);
        int i18 = (i15 > 0 ? (bArr[i14] << 24) >>> 8 : 0) | (i15 > 1 ? (bArr[i14 + 1] << 24) >>> 16 : 0) | (i15 > 2 ? (bArr[i14 + 2] << 24) >>> 24 : 0);
        if (i15 == 1) {
            bArr2[i16] = bArrM167179j[i18 >>> 18];
            bArr2[i16 + 1] = bArrM167179j[(i18 >>> 12) & 63];
            bArr2[i16 + 2] = 61;
            bArr2[i16 + 3] = 61;
            return bArr2;
        }
        if (i15 == 2) {
            bArr2[i16] = bArrM167179j[i18 >>> 18];
            bArr2[i16 + 1] = bArrM167179j[(i18 >>> 12) & 63];
            bArr2[i16 + 2] = bArrM167179j[(i18 >>> 6) & 63];
            bArr2[i16 + 3] = 61;
            return bArr2;
        }
        if (i15 != 3) {
            return bArr2;
        }
        bArr2[i16] = bArrM167179j[i18 >>> 18];
        bArr2[i16 + 1] = bArrM167179j[(i18 >>> 12) & 63];
        bArr2[i16 + 2] = bArrM167179j[(i18 >>> 6) & 63];
        bArr2[i16 + 3] = bArrM167179j[i18 & 63];
        return bArr2;
    }

    /* renamed from: f */
    public static byte[] m167175f(byte[] bArr, byte[] bArr2, int i14, int i15) {
        m167174e(bArr2, 0, i14, bArr, 0, i15);
        return bArr;
    }

    /* renamed from: g */
    public static String m167176g(byte[] bArr) {
        try {
            return m167177h(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m167177h(byte[] bArr, int i14, int i15, int i16) throws Throwable {
        byte[] bArrM167178i = m167178i(bArr, i14, i15, i16);
        try {
            return new String(bArrM167178i, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArrM167178i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m167178i(byte[] r16, int r17, int r18, int r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.C53337a.m167178i(byte[], int, int, int):byte[]");
    }

    /* renamed from: j */
    public static final byte[] m167179j(int i14) {
        return (i14 & 16) == 16 ? f213809c : (i14 & 32) == 32 ? f213811e : f213807a;
    }

    /* renamed from: k */
    public static final byte[] m167180k(int i14) {
        return (i14 & 16) == 16 ? f213810d : (i14 & 32) == 32 ? f213812f : f213808b;
    }

    /* compiled from: Base64.java */
    /* renamed from: mx3.a$a */
    public static class a extends FilterOutputStream {

        /* renamed from: d */
        public boolean f213813d;

        /* renamed from: e */
        public int f213814e;

        /* renamed from: f */
        public byte[] f213815f;

        /* renamed from: g */
        public int f213816g;

        /* renamed from: h */
        public int f213817h;

        /* renamed from: i */
        public boolean f213818i;

        /* renamed from: j */
        public byte[] f213819j;

        /* renamed from: k */
        public boolean f213820k;

        /* renamed from: l */
        public int f213821l;

        /* renamed from: m */
        public byte[] f213822m;

        public a(OutputStream outputStream, int i14) {
            super(outputStream);
            this.f213818i = (i14 & 8) != 0;
            boolean z14 = (i14 & 1) != 0;
            this.f213813d = z14;
            int i15 = z14 ? 3 : 4;
            this.f213816g = i15;
            this.f213815f = new byte[i15];
            this.f213814e = 0;
            this.f213817h = 0;
            this.f213820k = false;
            this.f213819j = new byte[4];
            this.f213821l = i14;
            this.f213822m = C53337a.m167180k(i14);
        }

        /* renamed from: a */
        public void m167181a() throws IOException {
            int i14 = this.f213814e;
            if (i14 > 0) {
                if (!this.f213813d) {
                    throw new IOException("Base64 input not properly padded.");
                }
                ((FilterOutputStream) this).out.write(C53337a.m167175f(this.f213819j, this.f213815f, i14, this.f213821l));
                this.f213814e = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            m167181a();
            super.close();
            this.f213815f = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i14) throws IOException {
            if (this.f213820k) {
                ((FilterOutputStream) this).out.write(i14);
                return;
            }
            if (!this.f213813d) {
                byte b14 = this.f213822m[i14 & 127];
                if (b14 <= -5) {
                    if (b14 != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bArr = this.f213815f;
                int i15 = this.f213814e;
                int i16 = i15 + 1;
                this.f213814e = i16;
                bArr[i15] = (byte) i14;
                if (i16 >= this.f213816g) {
                    ((FilterOutputStream) this).out.write(this.f213819j, 0, C53337a.m167173d(bArr, 0, this.f213819j, 0, this.f213821l));
                    this.f213814e = 0;
                    return;
                }
                return;
            }
            byte[] bArr2 = this.f213815f;
            int i17 = this.f213814e;
            int i18 = i17 + 1;
            this.f213814e = i18;
            bArr2[i17] = (byte) i14;
            int i19 = this.f213816g;
            if (i18 >= i19) {
                ((FilterOutputStream) this).out.write(C53337a.m167175f(this.f213819j, bArr2, i19, this.f213821l));
                int i24 = this.f213817h + 4;
                this.f213817h = i24;
                if (this.f213818i && i24 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.f213817h = 0;
                }
                this.f213814e = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i14, int i15) throws IOException {
            if (this.f213820k) {
                ((FilterOutputStream) this).out.write(bArr, i14, i15);
                return;
            }
            for (int i16 = 0; i16 < i15; i16++) {
                write(bArr[i14 + i16]);
            }
        }
    }
}
