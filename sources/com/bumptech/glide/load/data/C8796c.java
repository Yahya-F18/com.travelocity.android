package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: BufferedOutputStream.java */
/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: classes17.dex */
public final class C8796c extends OutputStream {

    /* renamed from: d */
    @NonNull
    public final OutputStream f44078d;

    /* renamed from: e */
    public byte[] f44079e;

    /* renamed from: f */
    public InterfaceC27039b f44080f;

    /* renamed from: g */
    public int f44081g;

    public C8796c(@NonNull OutputStream outputStream, @NonNull InterfaceC27039b interfaceC27039b) {
        this(outputStream, interfaceC27039b, 65536);
    }

    /* renamed from: a */
    public final void m35268a() throws IOException {
        int i14 = this.f44081g;
        if (i14 > 0) {
            this.f44078d.write(this.f44079e, 0, i14);
            this.f44081g = 0;
        }
    }

    /* renamed from: b */
    public final void m35269b() throws IOException {
        if (this.f44081g == this.f44079e.length) {
            m35268a();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f44078d.close();
            release();
        } catch (Throwable th4) {
            this.f44078d.close();
            throw th4;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m35268a();
        this.f44078d.flush();
    }

    public final void release() {
        byte[] bArr = this.f44079e;
        if (bArr != null) {
            this.f44080f.put(bArr);
            this.f44079e = null;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i14) throws IOException {
        byte[] bArr = this.f44079e;
        int i15 = this.f44081g;
        this.f44081g = i15 + 1;
        bArr[i15] = (byte) i14;
        m35269b();
    }

    public C8796c(@NonNull OutputStream outputStream, InterfaceC27039b interfaceC27039b, int i14) {
        this.f44078d = outputStream;
        this.f44080f = interfaceC27039b;
        this.f44079e = (byte[]) interfaceC27039b.mo80236c(i14, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i14, int i15) throws IOException {
        int i16 = 0;
        do {
            int i17 = i15 - i16;
            int i18 = i14 + i16;
            int i19 = this.f44081g;
            if (i19 == 0 && i17 >= this.f44079e.length) {
                this.f44078d.write(bArr, i18, i17);
                return;
            }
            int iMin = Math.min(i17, this.f44079e.length - i19);
            System.arraycopy(bArr, i18, this.f44079e, this.f44081g, iMin);
            this.f44081g += iMin;
            i16 += iMin;
            m35269b();
        } while (i16 < i15);
    }
}
