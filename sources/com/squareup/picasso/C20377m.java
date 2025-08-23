package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: MarkableInputStream.java */
/* renamed from: com.squareup.picasso.m */
/* loaded from: classes11.dex */
public final class C20377m extends InputStream {

    /* renamed from: d */
    public final InputStream f69801d;

    /* renamed from: e */
    public long f69802e;

    /* renamed from: f */
    public long f69803f;

    /* renamed from: g */
    public long f69804g;

    /* renamed from: h */
    public long f69805h;

    public C20377m(InputStream inputStream) {
        this(inputStream, 4096);
    }

    /* renamed from: a */
    public void m59210a(long j14) throws IOException {
        if (this.f69802e > this.f69804g || j14 < this.f69803f) {
            throw new IOException("Cannot reset");
        }
        this.f69801d.reset();
        m59213d(this.f69803f, j14);
        this.f69802e = j14;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f69801d.available();
    }

    /* renamed from: b */
    public long m59211b(int i14) throws IOException {
        long j14 = this.f69802e + i14;
        if (this.f69804g < j14) {
            m59212c(j14);
        }
        return this.f69802e;
    }

    /* renamed from: c */
    public final void m59212c(long j14) throws IOException {
        try {
            long j15 = this.f69803f;
            long j16 = this.f69802e;
            if (j15 >= j16 || j16 > this.f69804g) {
                this.f69803f = j16;
                this.f69801d.mark((int) (j14 - j16));
            } else {
                this.f69801d.reset();
                this.f69801d.mark((int) (j14 - this.f69803f));
                m59213d(this.f69803f, this.f69802e);
            }
            this.f69804g = j14;
        } catch (IOException e14) {
            throw new IllegalStateException("Unable to mark: " + e14);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f69801d.close();
    }

    /* renamed from: d */
    public final void m59213d(long j14, long j15) throws IOException {
        while (j14 < j15) {
            long jSkip = this.f69801d.skip(j15 - j14);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j14 += jSkip;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i14) {
        this.f69805h = m59211b(i14);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f69801d.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i14 = this.f69801d.read();
        if (i14 != -1) {
            this.f69802e++;
        }
        return i14;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        m59210a(this.f69805h);
    }

    @Override // java.io.InputStream
    public long skip(long j14) throws IOException {
        long jSkip = this.f69801d.skip(j14);
        this.f69802e += jSkip;
        return jSkip;
    }

    public C20377m(InputStream inputStream, int i14) {
        this.f69805h = -1L;
        this.f69801d = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, i14);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i14 = this.f69801d.read(bArr);
        if (i14 != -1) {
            this.f69802e += i14;
        }
        return i14;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        int i16 = this.f69801d.read(bArr, i14, i15);
        if (i16 != -1) {
            this.f69802e += i16;
        }
        return i16;
    }
}
