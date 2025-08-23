package p336j5;

import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataSourceInputStream.java */
/* renamed from: j5.d */
/* loaded from: classes.dex */
public final class C36135d extends InputStream {

    /* renamed from: d */
    public final InterfaceC4223a f138657d;

    /* renamed from: e */
    public final C36137f f138658e;

    /* renamed from: i */
    public long f138662i;

    /* renamed from: g */
    public boolean f138660g = false;

    /* renamed from: h */
    public boolean f138661h = false;

    /* renamed from: f */
    public final byte[] f138659f = new byte[1];

    public C36135d(InterfaceC4223a interfaceC4223a, C36137f c36137f) {
        this.f138657d = interfaceC4223a;
        this.f138658e = c36137f;
    }

    /* renamed from: a */
    public final void m108182a() throws IOException {
        if (this.f138660g) {
            return;
        }
        this.f138657d.mo19440a(this.f138658e);
        this.f138660g = true;
    }

    /* renamed from: b */
    public void m108183b() throws IOException {
        m108182a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f138661h) {
            return;
        }
        this.f138657d.close();
        this.f138661h = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f138659f) == -1) {
            return -1;
        }
        return this.f138659f[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        C4176a.m19076g(!this.f138661h);
        m108182a();
        int i16 = this.f138657d.read(bArr, i14, i15);
        if (i16 == -1) {
            return -1;
        }
        this.f138662i += i16;
        return i16;
    }
}
