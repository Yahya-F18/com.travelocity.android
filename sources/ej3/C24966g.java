package ej3;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: MergedStream.java */
/* renamed from: ej3.g */
/* loaded from: classes9.dex */
public final class C24966g extends InputStream {

    /* renamed from: d */
    public final C24964e f89813d;

    /* renamed from: e */
    public final InputStream f89814e;

    /* renamed from: f */
    public byte[] f89815f;

    /* renamed from: g */
    public int f89816g;

    /* renamed from: h */
    public final int f89817h;

    public C24966g(C24964e c24964e, InputStream inputStream, byte[] bArr, int i14, int i15) {
        this.f89813d = c24964e;
        this.f89814e = inputStream;
        this.f89815f = bArr;
        this.f89816g = i14;
        this.f89817h = i15;
    }

    /* renamed from: a */
    public final void m74195a() {
        byte[] bArr = this.f89815f;
        if (bArr != null) {
            this.f89815f = null;
            C24964e c24964e = this.f89813d;
            if (c24964e != null) {
                c24964e.m74178r(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f89815f != null ? this.f89817h - this.f89816g : this.f89814e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m74195a();
        this.f89814e.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i14) {
        if (this.f89815f == null) {
            this.f89814e.mark(i14);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f89815f == null && this.f89814e.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.f89815f;
        if (bArr == null) {
            return this.f89814e.read();
        }
        int i14 = this.f89816g;
        int i15 = i14 + 1;
        this.f89816g = i15;
        int i16 = bArr[i14] & 255;
        if (i15 >= this.f89817h) {
            m74195a();
        }
        return i16;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f89815f == null) {
            this.f89814e.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j14) throws IOException {
        long j15;
        if (this.f89815f != null) {
            int i14 = this.f89817h;
            int i15 = this.f89816g;
            j15 = i14 - i15;
            if (j15 > j14) {
                this.f89816g = i15 + ((int) j14);
                return j14;
            }
            m74195a();
            j14 -= j15;
        } else {
            j15 = 0;
        }
        return j14 > 0 ? j15 + this.f89814e.skip(j14) : j15;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        byte[] bArr2 = this.f89815f;
        if (bArr2 != null) {
            int i16 = this.f89817h;
            int i17 = this.f89816g;
            int i18 = i16 - i17;
            if (i15 > i18) {
                i15 = i18;
            }
            System.arraycopy(bArr2, i17, bArr, i14, i15);
            int i19 = this.f89816g + i15;
            this.f89816g = i19;
            if (i19 >= this.f89817h) {
                m74195a();
            }
            return i15;
        }
        return this.f89814e.read(bArr, i14, i15);
    }
}
