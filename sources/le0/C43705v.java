package le0;

import androidx.annotation.NonNull;
import fe0.InterfaceC27039b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RecyclableBufferedInputStream.java */
/* renamed from: le0.v */
/* loaded from: classes17.dex */
public class C43705v extends FilterInputStream {

    /* renamed from: d */
    public volatile byte[] f174978d;

    /* renamed from: e */
    public int f174979e;

    /* renamed from: f */
    public int f174980f;

    /* renamed from: g */
    public int f174981g;

    /* renamed from: h */
    public int f174982h;

    /* renamed from: i */
    public final InterfaceC27039b f174983i;

    /* compiled from: RecyclableBufferedInputStream.java */
    /* renamed from: le0.v$a */
    public static class a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public a(String str) {
            super(str);
        }
    }

    public C43705v(@NonNull InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b) {
        this(inputStream, interfaceC27039b, 65536);
    }

    /* renamed from: c */
    public static IOException m137209c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public final int m137210a(InputStream inputStream, byte[] bArr) throws IOException {
        int i14 = this.f174981g;
        if (i14 != -1) {
            int i15 = this.f174982h - i14;
            int i16 = this.f174980f;
            if (i15 < i16) {
                if (i14 == 0 && i16 > bArr.length && this.f174979e == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i16) {
                        i16 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f174983i.mo80236c(i16, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f174978d = bArr2;
                    this.f174983i.put(bArr);
                    bArr = bArr2;
                } else if (i14 > 0) {
                    System.arraycopy(bArr, i14, bArr, 0, bArr.length - i14);
                }
                int i17 = this.f174982h - this.f174981g;
                this.f174982h = i17;
                this.f174981g = 0;
                this.f174979e = 0;
                int i18 = inputStream.read(bArr, i17, bArr.length - i17);
                int i19 = this.f174982h;
                if (i18 > 0) {
                    i19 += i18;
                }
                this.f174979e = i19;
                return i18;
            }
        }
        int i24 = inputStream.read(bArr);
        if (i24 > 0) {
            this.f174981g = -1;
            this.f174982h = 0;
            this.f174979e = i24;
        }
        return i24;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f174978d == null || inputStream == null) {
            throw m137209c();
        }
        return (this.f174979e - this.f174982h) + inputStream.available();
    }

    /* renamed from: b */
    public synchronized void m137211b() {
        this.f174980f = this.f174978d.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f174978d != null) {
            this.f174983i.put(this.f174978d);
            this.f174978d = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i14) {
        this.f174980f = Math.max(this.f174980f, i14);
        this.f174981g = this.f174982h;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f174978d;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m137209c();
        }
        if (this.f174982h >= this.f174979e && m137210a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f174978d && (bArr = this.f174978d) == null) {
            throw m137209c();
        }
        int i14 = this.f174979e;
        int i15 = this.f174982h;
        if (i14 - i15 <= 0) {
            return -1;
        }
        this.f174982h = i15 + 1;
        return bArr[i15] & 255;
    }

    public synchronized void release() {
        if (this.f174978d != null) {
            this.f174983i.put(this.f174978d);
            this.f174978d = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f174978d == null) {
            throw new IOException("Stream is closed");
        }
        int i14 = this.f174981g;
        if (-1 == i14) {
            throw new a("Mark has been invalidated, pos: " + this.f174982h + " markLimit: " + this.f174980f);
        }
        this.f174982h = i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j14) throws IOException {
        if (j14 < 1) {
            return 0L;
        }
        byte[] bArr = this.f174978d;
        if (bArr == null) {
            throw m137209c();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m137209c();
        }
        int i14 = this.f174979e;
        int i15 = this.f174982h;
        if (i14 - i15 >= j14) {
            this.f174982h = (int) (i15 + j14);
            return j14;
        }
        long j15 = i14 - i15;
        this.f174982h = i14;
        if (this.f174981g == -1 || j14 > this.f174980f) {
            long jSkip = inputStream.skip(j14 - j15);
            if (jSkip > 0) {
                this.f174981g = -1;
            }
            return j15 + jSkip;
        }
        if (m137210a(inputStream, bArr) == -1) {
            return j15;
        }
        int i16 = this.f174979e;
        int i17 = this.f174982h;
        if (i16 - i17 >= j14 - j15) {
            this.f174982h = (int) ((i17 + j14) - j15);
            return j14;
        }
        long j16 = (j15 + i16) - i17;
        this.f174982h = i16;
        return j16;
    }

    public C43705v(@NonNull InputStream inputStream, @NonNull InterfaceC27039b interfaceC27039b, int i14) {
        super(inputStream);
        this.f174981g = -1;
        this.f174983i = interfaceC27039b;
        this.f174978d = (byte[]) interfaceC27039b.mo80236c(i14, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i14, int i15) throws IOException {
        int i16;
        int i17;
        byte[] bArr2 = this.f174978d;
        if (bArr2 == null) {
            throw m137209c();
        }
        if (i15 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i18 = this.f174982h;
            int i19 = this.f174979e;
            if (i18 < i19) {
                int i24 = i19 - i18 >= i15 ? i15 : i19 - i18;
                System.arraycopy(bArr2, i18, bArr, i14, i24);
                this.f174982h += i24;
                if (i24 == i15 || inputStream.available() == 0) {
                    return i24;
                }
                i14 += i24;
                i16 = i15 - i24;
            } else {
                i16 = i15;
            }
            while (true) {
                if (this.f174981g == -1 && i16 >= bArr2.length) {
                    i17 = inputStream.read(bArr, i14, i16);
                    if (i17 == -1) {
                        return i16 != i15 ? i15 - i16 : -1;
                    }
                } else {
                    if (m137210a(inputStream, bArr2) == -1) {
                        return i16 != i15 ? i15 - i16 : -1;
                    }
                    if (bArr2 != this.f174978d && (bArr2 = this.f174978d) == null) {
                        throw m137209c();
                    }
                    int i25 = this.f174979e;
                    int i26 = this.f174982h;
                    i17 = i25 - i26 >= i16 ? i16 : i25 - i26;
                    System.arraycopy(bArr2, i26, bArr, i14, i17);
                    this.f174982h += i17;
                }
                i16 -= i17;
                if (i16 == 0) {
                    return i15;
                }
                if (inputStream.available() == 0) {
                    return i15 - i16;
                }
                i14 += i17;
            }
        } else {
            throw m137209c();
        }
    }
}
