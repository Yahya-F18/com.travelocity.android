package xo3;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import vo3.C78152h;

/* compiled from: InstrHttpInputStream.java */
/* renamed from: xo3.a */
/* loaded from: classes10.dex */
public final class C83561a extends InputStream {

    /* renamed from: d */
    public final InputStream f344531d;

    /* renamed from: e */
    public final C78152h f344532e;

    /* renamed from: f */
    public final Timer f344533f;

    /* renamed from: h */
    public long f344535h;

    /* renamed from: g */
    public long f344534g = -1;

    /* renamed from: i */
    public long f344536i = -1;

    public C83561a(InputStream inputStream, C78152h c78152h, Timer timer) {
        this.f344533f = timer;
        this.f344531d = inputStream;
        this.f344532e = c78152h;
        this.f344535h = c78152h.m245511e();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f344531d.available();
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jM53718c = this.f344533f.m53718c();
        if (this.f344536i == -1) {
            this.f344536i = jM53718c;
        }
        try {
            this.f344531d.close();
            long j14 = this.f344534g;
            if (j14 != -1) {
                this.f344532e.m245522u(j14);
            }
            long j15 = this.f344535h;
            if (j15 != -1) {
                this.f344532e.m245525z(j15);
            }
            this.f344532e.m245524x(this.f344536i);
            this.f344532e.m245509b();
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i14) {
        this.f344531d.mark(i14);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f344531d.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i14 = this.f344531d.read();
            long jM53718c = this.f344533f.m53718c();
            if (this.f344535h == -1) {
                this.f344535h = jM53718c;
            }
            if (i14 == -1 && this.f344536i == -1) {
                this.f344536i = jM53718c;
                this.f344532e.m245524x(jM53718c);
                this.f344532e.m245509b();
                return i14;
            }
            long j14 = this.f344534g + 1;
            this.f344534g = j14;
            this.f344532e.m245522u(j14);
            return i14;
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.f344531d.reset();
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j14) throws IOException {
        try {
            long jSkip = this.f344531d.skip(j14);
            long jM53718c = this.f344533f.m53718c();
            if (this.f344535h == -1) {
                this.f344535h = jM53718c;
            }
            if (jSkip == -1 && this.f344536i == -1) {
                this.f344536i = jM53718c;
                this.f344532e.m245524x(jM53718c);
                return jSkip;
            }
            long j15 = this.f344534g + jSkip;
            this.f344534g = j15;
            this.f344532e.m245522u(j15);
            return jSkip;
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        try {
            int i16 = this.f344531d.read(bArr, i14, i15);
            long jM53718c = this.f344533f.m53718c();
            if (this.f344535h == -1) {
                this.f344535h = jM53718c;
            }
            if (i16 == -1 && this.f344536i == -1) {
                this.f344536i = jM53718c;
                this.f344532e.m245524x(jM53718c);
                this.f344532e.m245509b();
                return i16;
            }
            long j14 = this.f344534g + i16;
            this.f344534g = j14;
            this.f344532e.m245522u(j14);
            return i16;
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i14 = this.f344531d.read(bArr);
            long jM53718c = this.f344533f.m53718c();
            if (this.f344535h == -1) {
                this.f344535h = jM53718c;
            }
            if (i14 == -1 && this.f344536i == -1) {
                this.f344536i = jM53718c;
                this.f344532e.m245524x(jM53718c);
                this.f344532e.m245509b();
                return i14;
            }
            long j14 = this.f344534g + i14;
            this.f344534g = j14;
            this.f344532e.m245522u(j14);
            return i14;
        } catch (IOException e14) {
            this.f344532e.m245524x(this.f344533f.m53718c());
            C83568h.m263423d(this.f344532e);
            throw e14;
        }
    }
}
