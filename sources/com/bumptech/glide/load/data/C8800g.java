package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ExifOrientationStream.java */
/* renamed from: com.bumptech.glide.load.data.g */
/* loaded from: classes17.dex */
public final class C8800g extends FilterInputStream {

    /* renamed from: f */
    public static final byte[] f44085f;

    /* renamed from: g */
    public static final int f44086g;

    /* renamed from: h */
    public static final int f44087h;

    /* renamed from: d */
    public final byte f44088d;

    /* renamed from: e */
    public int f44089e;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f44085f = bArr;
        int length = bArr.length;
        f44086g = length;
        f44087h = length + 2;
    }

    public C8800g(InputStream inputStream, int i14) {
        super(inputStream);
        if (i14 >= -1 && i14 <= 8) {
            this.f44088d = (byte) i14;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i14);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i14;
        int i15 = this.f44089e;
        int i16 = (i15 < 2 || i15 > (i14 = f44087h)) ? super.read() : i15 == i14 ? this.f44088d : f44085f[i15 - 2] & 255;
        if (i16 != -1) {
            this.f44089e++;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j14) throws IOException {
        long jSkip = super.skip(j14);
        if (jSkip > 0) {
            this.f44089e = (int) (this.f44089e + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i14, int i15) throws IOException {
        int i16;
        int i17 = this.f44089e;
        int i18 = f44087h;
        if (i17 > i18) {
            i16 = super.read(bArr, i14, i15);
        } else if (i17 == i18) {
            bArr[i14] = this.f44088d;
            i16 = 1;
        } else if (i17 < 2) {
            i16 = super.read(bArr, i14, 2 - i17);
        } else {
            int iMin = Math.min(i18 - i17, i15);
            System.arraycopy(f44085f, this.f44089e - 2, bArr, i14, iMin);
            i16 = iMin;
        }
        if (i16 > 0) {
            this.f44089e += i16;
        }
        return i16;
    }
}
