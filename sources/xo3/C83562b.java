package xo3;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;
import vo3.C78152h;

/* compiled from: InstrHttpOutputStream.java */
/* renamed from: xo3.b */
/* loaded from: classes10.dex */
public final class C83562b extends OutputStream {

    /* renamed from: d */
    public final OutputStream f344537d;

    /* renamed from: e */
    public final Timer f344538e;

    /* renamed from: f */
    public C78152h f344539f;

    /* renamed from: g */
    public long f344540g = -1;

    public C83562b(OutputStream outputStream, C78152h c78152h, Timer timer) {
        this.f344537d = outputStream;
        this.f344539f = c78152h;
        this.f344538e = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j14 = this.f344540g;
        if (j14 != -1) {
            this.f344539f.m245519r(j14);
        }
        this.f344539f.m245523w(this.f344538e.m53718c());
        try {
            this.f344537d.close();
        } catch (IOException e14) {
            this.f344539f.m245524x(this.f344538e.m53718c());
            C83568h.m263423d(this.f344539f);
            throw e14;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f344537d.flush();
        } catch (IOException e14) {
            this.f344539f.m245524x(this.f344538e.m53718c());
            C83568h.m263423d(this.f344539f);
            throw e14;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i14) throws IOException {
        try {
            this.f344537d.write(i14);
            long j14 = this.f344540g + 1;
            this.f344540g = j14;
            this.f344539f.m245519r(j14);
        } catch (IOException e14) {
            this.f344539f.m245524x(this.f344538e.m53718c());
            C83568h.m263423d(this.f344539f);
            throw e14;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f344537d.write(bArr);
            long length = this.f344540g + bArr.length;
            this.f344540g = length;
            this.f344539f.m245519r(length);
        } catch (IOException e14) {
            this.f344539f.m245524x(this.f344538e.m53718c());
            C83568h.m263423d(this.f344539f);
            throw e14;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i14, int i15) throws IOException {
        try {
            this.f344537d.write(bArr, i14, i15);
            long j14 = this.f344540g + i15;
            this.f344540g = j14;
            this.f344539f.m245519r(j14);
        } catch (IOException e14) {
            this.f344539f.m245524x(this.f344538e.m53718c());
            C83568h.m263423d(this.f344539f);
            throw e14;
        }
    }
}
