package ej3;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import okio.Utf8;

/* compiled from: UTF32Reader.java */
/* renamed from: ej3.l */
/* loaded from: classes9.dex */
public class C24971l extends Reader {

    /* renamed from: d */
    public final C24964e f89837d;

    /* renamed from: e */
    public InputStream f89838e;

    /* renamed from: f */
    public byte[] f89839f;

    /* renamed from: g */
    public int f89840g;

    /* renamed from: h */
    public int f89841h;

    /* renamed from: i */
    public final boolean f89842i;

    /* renamed from: j */
    public char f89843j = 0;

    /* renamed from: k */
    public int f89844k;

    /* renamed from: l */
    public int f89845l;

    /* renamed from: m */
    public final boolean f89846m;

    /* renamed from: n */
    public char[] f89847n;

    public C24971l(C24964e c24964e, InputStream inputStream, byte[] bArr, int i14, int i15, boolean z14) {
        this.f89837d = c24964e;
        this.f89838e = inputStream;
        this.f89839f = bArr;
        this.f89840g = i14;
        this.f89841h = i15;
        this.f89842i = z14;
        this.f89846m = inputStream != null;
    }

    /* renamed from: a */
    public final void m74233a() {
        byte[] bArr = this.f89839f;
        if (bArr != null) {
            this.f89839f = null;
            C24964e c24964e = this.f89837d;
            if (c24964e != null) {
                c24964e.m74178r(bArr);
            }
        }
    }

    /* renamed from: b */
    public final boolean m74234b(int i14) throws IOException {
        byte[] bArr;
        InputStream inputStream = this.f89838e;
        if (inputStream == null || (bArr = this.f89839f) == null) {
            return false;
        }
        this.f89845l += this.f89841h - i14;
        if (i14 > 0) {
            int i15 = this.f89840g;
            if (i15 > 0) {
                System.arraycopy(bArr, i15, bArr, 0, i14);
                this.f89840g = 0;
            }
            this.f89841h = i14;
        } else {
            this.f89840g = 0;
            int i16 = inputStream.read(bArr);
            if (i16 < 1) {
                this.f89841h = 0;
                if (i16 < 0) {
                    if (this.f89846m) {
                        m74233a();
                    }
                    return false;
                }
                m74237e();
            }
            this.f89841h = i16;
        }
        while (true) {
            int i17 = this.f89841h;
            if (i17 >= 4) {
                return true;
            }
            InputStream inputStream2 = this.f89838e;
            byte[] bArr2 = this.f89839f;
            int i18 = inputStream2.read(bArr2, i17, bArr2.length - i17);
            if (i18 < 1) {
                if (i18 < 0) {
                    if (this.f89846m) {
                        m74233a();
                    }
                    m74238f(this.f89841h, 4);
                }
                m74237e();
            }
            this.f89841h += i18;
        }
    }

    /* renamed from: c */
    public final void m74235c(char[] cArr, int i14, int i15) throws IOException {
        throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(cArr.length)));
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f89838e;
        if (inputStream != null) {
            this.f89838e = null;
            m74233a();
            inputStream.close();
        }
    }

    /* renamed from: d */
    public final void m74236d(int i14, int i15, String str) throws IOException {
        int i16 = (this.f89845l + this.f89840g) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i14) + str + " at char #" + (this.f89844k + i15) + ", byte #" + i16 + ")");
    }

    /* renamed from: e */
    public final void m74237e() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    /* renamed from: f */
    public final void m74238f(int i14, int i15) throws IOException {
        int i16 = this.f89845l + i14;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i14 + ", needed " + i15 + ", at char #" + this.f89844k + ", byte #" + i16 + ")");
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (this.f89847n == null) {
            this.f89847n = new char[1];
        }
        if (read(this.f89847n, 0, 1) < 1) {
            return -1;
        }
        return this.f89847n[0];
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i14, int i15) throws IOException {
        int i16;
        int i17;
        int i18;
        if (this.f89839f == null) {
            return -1;
        }
        if (i15 < 1) {
            return i15;
        }
        if (i14 < 0 || i14 + i15 > cArr.length) {
            m74235c(cArr, i14, i15);
        }
        int i19 = i15 + i14;
        char c14 = this.f89843j;
        if (c14 != 0) {
            i16 = i14 + 1;
            cArr[i14] = c14;
            this.f89843j = (char) 0;
        } else {
            int i24 = this.f89841h - this.f89840g;
            if (i24 < 4 && !m74234b(i24)) {
                if (i24 == 0) {
                    return -1;
                }
                m74238f(this.f89841h - this.f89840g, 4);
            }
            i16 = i14;
        }
        int i25 = this.f89841h - 4;
        while (true) {
            if (i16 >= i19) {
                break;
            }
            int i26 = this.f89840g;
            if (i26 > i25) {
                break;
            }
            if (this.f89842i) {
                byte[] bArr = this.f89839f;
                i17 = (bArr[i26] << 8) | (bArr[i26 + 1] & 255);
                i18 = (bArr[i26 + 3] & 255) | ((bArr[i26 + 2] & 255) << 8);
            } else {
                byte[] bArr2 = this.f89839f;
                int i27 = (bArr2[i26] & 255) | ((bArr2[i26 + 1] & 255) << 8);
                i17 = (bArr2[i26 + 3] << 8) | (bArr2[i26 + 2] & 255);
                i18 = i27;
            }
            this.f89840g = i26 + 4;
            if (i17 != 0) {
                int i28 = 65535 & i17;
                int i29 = i18 | ((i28 - 1) << 16);
                if (i28 > 16) {
                    m74236d(i29, i16 - i14, String.format(" (above 0x%08x)", 1114111));
                }
                int i34 = i16 + 1;
                cArr[i16] = (char) ((i29 >> 10) + 55296);
                int i35 = (i29 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                if (i34 >= i19) {
                    this.f89843j = (char) i29;
                    i16 = i34;
                    break;
                }
                i18 = i35;
                i16 = i34;
            }
            cArr[i16] = (char) i18;
            i16++;
        }
        int i36 = i16 - i14;
        this.f89844k += i36;
        return i36;
    }
}
