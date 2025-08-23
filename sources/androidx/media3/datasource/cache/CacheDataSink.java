package androidx.media3.datasource.cache;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.datasource.cache.Cache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p336j5.C36137f;
import p336j5.InterfaceC36134c;
import p371k5.C38704m;

/* loaded from: classes.dex */
public final class CacheDataSink implements InterfaceC36134c {

    /* renamed from: a */
    public final Cache f23165a;

    /* renamed from: b */
    public final long f23166b;

    /* renamed from: c */
    public final int f23167c;

    /* renamed from: d */
    public C36137f f23168d;

    /* renamed from: e */
    public long f23169e;

    /* renamed from: f */
    public File f23170f;

    /* renamed from: g */
    public OutputStream f23171g;

    /* renamed from: h */
    public long f23172h;

    /* renamed from: i */
    public long f23173i;

    /* renamed from: j */
    public C38704m f23174j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: androidx.media3.datasource.cache.CacheDataSink$a */
    public static final class C4227a implements InterfaceC36134c.a {

        /* renamed from: a */
        public Cache f23175a;

        /* renamed from: b */
        public long f23176b = 5242880;

        /* renamed from: c */
        public int f23177c = 20480;

        @Override // p336j5.InterfaceC36134c.a
        /* renamed from: a */
        public InterfaceC36134c mo19494a() {
            return new CacheDataSink((Cache) C4176a.m19074e(this.f23175a), this.f23176b, this.f23177c);
        }

        /* renamed from: b */
        public C4227a m19495b(Cache cache) {
            this.f23175a = cache;
            return this;
        }
    }

    public CacheDataSink(Cache cache, long j14, int i14) {
        C4176a.m19077h(j14 > 0 || j14 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j14 != -1 && j14 < 2097152) {
            C4203p.m19342h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f23165a = (Cache) C4176a.m19074e(cache);
        this.f23166b = j14 == -1 ? Long.MAX_VALUE : j14;
        this.f23167c = i14;
    }

    @Override // p336j5.InterfaceC36134c
    /* renamed from: a */
    public void mo19491a(C36137f c36137f) throws CacheDataSinkException {
        C4176a.m19074e(c36137f.f138671i);
        if (c36137f.f138670h == -1 && c36137f.m108188d(2)) {
            this.f23168d = null;
            return;
        }
        this.f23168d = c36137f;
        this.f23169e = c36137f.m108188d(4) ? this.f23166b : Long.MAX_VALUE;
        this.f23173i = 0L;
        try {
            m19493c(c36137f);
        } catch (IOException e14) {
            throw new CacheDataSinkException(e14);
        }
    }

    /* renamed from: b */
    public final void m19492b() throws IOException {
        OutputStream outputStream = this.f23171g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            C4197k0.m19272m(this.f23171g);
            this.f23171g = null;
            File file = (File) C4197k0.m19260i(this.f23170f);
            this.f23170f = null;
            this.f23165a.mo19487h(file, this.f23172h);
        } catch (Throwable th4) {
            C4197k0.m19272m(this.f23171g);
            this.f23171g = null;
            File file2 = (File) C4197k0.m19260i(this.f23170f);
            this.f23170f = null;
            file2.delete();
            throw th4;
        }
    }

    /* renamed from: c */
    public final void m19493c(C36137f c36137f) throws IOException {
        long j14 = c36137f.f138670h;
        this.f23170f = this.f23165a.mo19484e((String) C4197k0.m19260i(c36137f.f138671i), c36137f.f138669g + this.f23173i, j14 != -1 ? Math.min(j14 - this.f23173i, this.f23169e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f23170f);
        if (this.f23167c > 0) {
            C38704m c38704m = this.f23174j;
            if (c38704m == null) {
                this.f23174j = new C38704m(fileOutputStream, this.f23167c);
            } else {
                c38704m.m115759a(fileOutputStream);
            }
            this.f23171g = this.f23174j;
        } else {
            this.f23171g = fileOutputStream;
        }
        this.f23172h = 0L;
    }

    @Override // p336j5.InterfaceC36134c
    public void close() throws CacheDataSinkException {
        if (this.f23168d == null) {
            return;
        }
        try {
            m19492b();
        } catch (IOException e14) {
            throw new CacheDataSinkException(e14);
        }
    }

    @Override // p336j5.InterfaceC36134c
    public void write(byte[] bArr, int i14, int i15) throws IOException {
        C36137f c36137f = this.f23168d;
        if (c36137f == null) {
            return;
        }
        int i16 = 0;
        while (i16 < i15) {
            try {
                if (this.f23172h == this.f23169e) {
                    m19492b();
                    m19493c(c36137f);
                }
                int iMin = (int) Math.min(i15 - i16, this.f23169e - this.f23172h);
                ((OutputStream) C4197k0.m19260i(this.f23171g)).write(bArr, i14 + i16, iMin);
                i16 += iMin;
                long j14 = iMin;
                this.f23172h += j14;
                this.f23173i += j14;
            } catch (IOException e14) {
                throw new CacheDataSinkException(e14);
            }
        }
    }
}
