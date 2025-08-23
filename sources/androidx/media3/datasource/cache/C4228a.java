package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.C4231d;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSink;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p336j5.C36137f;
import p336j5.C36143l;
import p336j5.C36145n;
import p336j5.InterfaceC36134c;
import p336j5.InterfaceC36146o;
import p371k5.C38696e;
import p371k5.C38700i;
import p371k5.InterfaceC38695d;
import p371k5.InterfaceC38699h;

/* compiled from: CacheDataSource.java */
/* renamed from: androidx.media3.datasource.cache.a */
/* loaded from: classes.dex */
public final class C4228a implements InterfaceC4223a {

    /* renamed from: a */
    public final Cache f23178a;

    /* renamed from: b */
    public final InterfaceC4223a f23179b;

    /* renamed from: c */
    public final InterfaceC4223a f23180c;

    /* renamed from: d */
    public final InterfaceC4223a f23181d;

    /* renamed from: e */
    public final InterfaceC38695d f23182e;

    /* renamed from: f */
    public final boolean f23183f;

    /* renamed from: g */
    public final boolean f23184g;

    /* renamed from: h */
    public final boolean f23185h;

    /* renamed from: i */
    public Uri f23186i;

    /* renamed from: j */
    public C36137f f23187j;

    /* renamed from: k */
    public C36137f f23188k;

    /* renamed from: l */
    public InterfaceC4223a f23189l;

    /* renamed from: m */
    public long f23190m;

    /* renamed from: n */
    public long f23191n;

    /* renamed from: o */
    public long f23192o;

    /* renamed from: p */
    public C38696e f23193p;

    /* renamed from: q */
    public boolean f23194q;

    /* renamed from: r */
    public boolean f23195r;

    /* renamed from: s */
    public long f23196s;

    /* renamed from: t */
    public long f23197t;

    /* compiled from: CacheDataSource.java */
    /* renamed from: androidx.media3.datasource.cache.a$b */
    public interface b {
    }

    /* compiled from: CacheDataSource.java */
    /* renamed from: androidx.media3.datasource.cache.a$c */
    public static final class c implements InterfaceC4223a.a {

        /* renamed from: a */
        public Cache f23198a;

        /* renamed from: c */
        public InterfaceC36134c.a f23200c;

        /* renamed from: e */
        public boolean f23202e;

        /* renamed from: f */
        public InterfaceC4223a.a f23203f;

        /* renamed from: g */
        public PriorityTaskManager f23204g;

        /* renamed from: h */
        public int f23205h;

        /* renamed from: i */
        public int f23206i;

        /* renamed from: b */
        public InterfaceC4223a.a f23199b = new FileDataSource.C4221b();

        /* renamed from: d */
        public InterfaceC38695d f23201d = InterfaceC38695d.f149630a;

        @Override // androidx.media3.datasource.InterfaceC4223a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4228a mo19446a() {
            InterfaceC4223a.a aVar = this.f23203f;
            return m19509c(aVar != null ? aVar.mo19446a() : null, this.f23206i, this.f23205h);
        }

        /* renamed from: c */
        public final C4228a m19509c(InterfaceC4223a interfaceC4223a, int i14, int i15) {
            InterfaceC36134c interfaceC36134cMo19494a;
            Cache cache = (Cache) C4176a.m19074e(this.f23198a);
            if (this.f23202e || interfaceC4223a == null) {
                interfaceC36134cMo19494a = null;
            } else {
                InterfaceC36134c.a aVar = this.f23200c;
                interfaceC36134cMo19494a = aVar != null ? aVar.mo19494a() : new CacheDataSink.C4227a().m19495b(cache).mo19494a();
            }
            return new C4228a(cache, interfaceC4223a, this.f23199b.mo19446a(), interfaceC36134cMo19494a, this.f23201d, i14, this.f23204g, i15, null);
        }

        /* renamed from: d */
        public c m19510d(Cache cache) {
            this.f23198a = cache;
            return this;
        }

        /* renamed from: e */
        public c m19511e(int i14) {
            this.f23206i = i14;
            return this;
        }

        /* renamed from: f */
        public c m19512f(InterfaceC4223a.a aVar) {
            this.f23203f = aVar;
            return this;
        }
    }

    /* renamed from: p */
    public static Uri m19496p(Cache cache, String str, Uri uri) {
        Uri uriM115738b = InterfaceC38699h.m115738b(cache.mo19480a(str));
        return uriM115738b != null ? uriM115738b : uri;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        try {
            String strMo115679b = this.f23182e.mo115679b(c36137f);
            C36137f c36137fM108191a = c36137f.m108186a().m108196f(strMo115679b).m108191a();
            this.f23187j = c36137fM108191a;
            this.f23186i = m19496p(this.f23178a, strMo115679b, c36137fM108191a.f138663a);
            this.f23191n = c36137f.f138669g;
            int iM19507z = m19507z(c36137f);
            boolean z14 = iM19507z != -1;
            this.f23195r = z14;
            if (z14) {
                m19504w(iM19507z);
            }
            if (this.f23195r) {
                this.f23192o = -1L;
            } else {
                long jM115739c = InterfaceC38699h.m115739c(this.f23178a.mo19480a(strMo115679b));
                this.f23192o = jM115739c;
                if (jM115739c != -1) {
                    long j14 = jM115739c - c36137f.f138669g;
                    this.f23192o = j14;
                    if (j14 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = c36137f.f138670h;
            if (jMin != -1) {
                long j15 = this.f23192o;
                if (j15 != -1) {
                    jMin = Math.min(j15, jMin);
                }
                this.f23192o = jMin;
            }
            long j16 = this.f23192o;
            if (j16 > 0 || j16 == -1) {
                m19505x(c36137fM108191a, false);
            }
            long j17 = c36137f.f138670h;
            return j17 != -1 ? j17 : this.f23192o;
        } catch (Throwable th4) {
            m19498q(th4);
            throw th4;
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        return m19501t() ? this.f23181d.mo19451c() : Collections.EMPTY_MAP;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        this.f23187j = null;
        this.f23186i = null;
        this.f23191n = 0L;
        m19503v();
        try {
            m19497o();
        } catch (Throwable th4) {
            m19498q(th4);
            throw th4;
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f23179b.mo19452d(interfaceC36146o);
        this.f23181d.mo19452d(interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f23186i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final void m19497o() throws IOException {
        InterfaceC4223a interfaceC4223a = this.f23189l;
        if (interfaceC4223a == null) {
            return;
        }
        try {
            interfaceC4223a.close();
        } finally {
            this.f23188k = null;
            this.f23189l = null;
            C38696e c38696e = this.f23193p;
            if (c38696e != null) {
                this.f23178a.mo19481b(c38696e);
                this.f23193p = null;
            }
        }
    }

    /* renamed from: q */
    public final void m19498q(Throwable th4) {
        if (m19500s() || (th4 instanceof Cache.CacheException)) {
            this.f23194q = true;
        }
    }

    /* renamed from: r */
    public final boolean m19499r() {
        return this.f23189l == this.f23181d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r17.f23190m < r13) goto L29;
     */
    @Override // p200e5.InterfaceC24014k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(byte[] r18, int r19, int r20) throws java.io.IOException {
        /*
            r17 = this;
            r1 = r17
            r0 = r20
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            long r3 = r1.f23192o
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = -1
            if (r3 != 0) goto L12
            return r4
        L12:
            j5.f r3 = r1.f23187j
            java.lang.Object r3 = androidx.media3.common.util.C4176a.m19074e(r3)
            j5.f r3 = (p336j5.C36137f) r3
            j5.f r7 = r1.f23188k
            java.lang.Object r7 = androidx.media3.common.util.C4176a.m19074e(r7)
            j5.f r7 = (p336j5.C36137f) r7
            long r8 = r1.f23191n     // Catch: java.lang.Throwable -> L2f
            long r10 = r1.f23197t     // Catch: java.lang.Throwable -> L2f
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L31
            r8 = 1
            r1.m19505x(r3, r8)     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r0 = move-exception
            goto L9d
        L31:
            androidx.media3.datasource.a r8 = r1.f23189l     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = androidx.media3.common.util.C4176a.m19074e(r8)     // Catch: java.lang.Throwable -> L2f
            androidx.media3.datasource.a r8 = (androidx.media3.datasource.InterfaceC4223a) r8     // Catch: java.lang.Throwable -> L2f
            r9 = r18
            r10 = r19
            int r8 = r8.read(r9, r10, r0)     // Catch: java.lang.Throwable -> L2f
            r11 = -1
            if (r8 == r4) goto L66
            boolean r0 = r1.m19500s()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L51
            long r2 = r1.f23196s     // Catch: java.lang.Throwable -> L2f
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2f
            long r2 = r2 + r4
            r1.f23196s = r2     // Catch: java.lang.Throwable -> L2f
        L51:
            long r2 = r1.f23191n     // Catch: java.lang.Throwable -> L2f
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2f
            long r2 = r2 + r4
            r1.f23191n = r2     // Catch: java.lang.Throwable -> L2f
            long r2 = r1.f23190m     // Catch: java.lang.Throwable -> L2f
            long r2 = r2 + r4
            r1.f23190m = r2     // Catch: java.lang.Throwable -> L2f
            long r2 = r1.f23192o     // Catch: java.lang.Throwable -> L2f
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 == 0) goto L91
            long r2 = r2 - r4
            r1.f23192o = r2     // Catch: java.lang.Throwable -> L2f
            return r8
        L66:
            boolean r4 = r1.m19501t()     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L85
            long r13 = r7.f138670h     // Catch: java.lang.Throwable -> L2f
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 == 0) goto L79
            r15 = r5
            long r5 = r1.f23190m     // Catch: java.lang.Throwable -> L2f
            int r4 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r4 >= 0) goto L86
        L79:
            java.lang.String r0 = r3.f138671i     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r0 = androidx.media3.common.util.C4197k0.m19260i(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2f
            r1.m19506y(r0)     // Catch: java.lang.Throwable -> L2f
            return r8
        L85:
            r15 = r5
        L86:
            long r4 = r1.f23192o     // Catch: java.lang.Throwable -> L2f
            int r6 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r6 > 0) goto L92
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 != 0) goto L91
            goto L92
        L91:
            return r8
        L92:
            r1.m19497o()     // Catch: java.lang.Throwable -> L2f
            r1.m19505x(r3, r2)     // Catch: java.lang.Throwable -> L2f
            int r0 = r17.read(r18, r19, r20)     // Catch: java.lang.Throwable -> L2f
            return r0
        L9d:
            r1.m19498q(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.datasource.cache.C4228a.read(byte[], int, int):int");
    }

    /* renamed from: s */
    public final boolean m19500s() {
        return this.f23189l == this.f23179b;
    }

    /* renamed from: t */
    public final boolean m19501t() {
        return !m19500s();
    }

    /* renamed from: u */
    public final boolean m19502u() {
        return this.f23189l == this.f23180c;
    }

    /* renamed from: x */
    public final void m19505x(C36137f c36137f, boolean z14) throws IOException {
        C38696e c38696eMo19483d;
        long jMin;
        C36137f c36137fM108191a;
        InterfaceC4223a interfaceC4223a;
        String str = (String) C4197k0.m19260i(c36137f.f138671i);
        if (this.f23195r) {
            c38696eMo19483d = null;
        } else if (this.f23183f) {
            try {
                c38696eMo19483d = this.f23178a.mo19483d(str, this.f23191n, this.f23192o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            c38696eMo19483d = this.f23178a.mo19486g(str, this.f23191n, this.f23192o);
        }
        if (c38696eMo19483d == null) {
            interfaceC4223a = this.f23181d;
            c36137fM108191a = c36137f.m108186a().m108198h(this.f23191n).m108197g(this.f23192o).m108191a();
        } else if (c38696eMo19483d.f149634g) {
            Uri uriFromFile = Uri.fromFile((File) C4197k0.m19260i(c38696eMo19483d.f149635h));
            long j14 = c38696eMo19483d.f149632e;
            long j15 = this.f23191n - j14;
            long jMin2 = c38696eMo19483d.f149633f - j15;
            long j16 = this.f23192o;
            if (j16 != -1) {
                jMin2 = Math.min(jMin2, j16);
            }
            c36137fM108191a = c36137f.m108186a().m108199i(uriFromFile).m108201k(j14).m108198h(j15).m108197g(jMin2).m108191a();
            interfaceC4223a = this.f23179b;
        } else {
            if (c38696eMo19483d.m115683i()) {
                jMin = this.f23192o;
            } else {
                jMin = c38696eMo19483d.f149633f;
                long j17 = this.f23192o;
                if (j17 != -1) {
                    jMin = Math.min(jMin, j17);
                }
            }
            c36137fM108191a = c36137f.m108186a().m108198h(this.f23191n).m108197g(jMin).m108191a();
            interfaceC4223a = this.f23180c;
            if (interfaceC4223a == null) {
                interfaceC4223a = this.f23181d;
                this.f23178a.mo19481b(c38696eMo19483d);
                c38696eMo19483d = null;
            }
        }
        this.f23197t = (this.f23195r || interfaceC4223a != this.f23181d) ? Long.MAX_VALUE : this.f23191n + 102400;
        if (z14) {
            C4176a.m19076g(m19499r());
            if (interfaceC4223a == this.f23181d) {
                return;
            }
            try {
                m19497o();
            } catch (Throwable th4) {
                if (((C38696e) C4197k0.m19260i(c38696eMo19483d)).m115682b()) {
                    this.f23178a.mo19481b(c38696eMo19483d);
                }
                throw th4;
            }
        }
        if (c38696eMo19483d != null && c38696eMo19483d.m115682b()) {
            this.f23193p = c38696eMo19483d;
        }
        this.f23189l = interfaceC4223a;
        this.f23188k = c36137fM108191a;
        this.f23190m = 0L;
        long jMo19440a = interfaceC4223a.mo19440a(c36137fM108191a);
        C38700i c38700i = new C38700i();
        if (c36137fM108191a.f138670h == -1 && jMo19440a != -1) {
            this.f23192o = jMo19440a;
            C38700i.m115741g(c38700i, this.f23191n + jMo19440a);
        }
        if (m19501t()) {
            Uri uriMo19441g = interfaceC4223a.mo19441g();
            this.f23186i = uriMo19441g;
            C38700i.m115742h(c38700i, c36137f.f138663a.equals(uriMo19441g) ? null : this.f23186i);
        }
        if (m19502u()) {
            this.f23178a.mo19485f(str, c38700i);
        }
    }

    /* renamed from: y */
    public final void m19506y(String str) throws IOException {
        this.f23192o = 0L;
        if (m19502u()) {
            C38700i c38700i = new C38700i();
            C38700i.m115741g(c38700i, this.f23191n);
            this.f23178a.mo19485f(str, c38700i);
        }
    }

    /* renamed from: z */
    public final int m19507z(C36137f c36137f) {
        if (this.f23184g && this.f23194q) {
            return 0;
        }
        return (this.f23185h && c36137f.f138670h == -1) ? 1 : -1;
    }

    public C4228a(Cache cache, InterfaceC4223a interfaceC4223a, InterfaceC4223a interfaceC4223a2, InterfaceC36134c interfaceC36134c, InterfaceC38695d interfaceC38695d, int i14, PriorityTaskManager priorityTaskManager, int i15, b bVar) {
        this.f23178a = cache;
        this.f23179b = interfaceC4223a2;
        this.f23182e = interfaceC38695d == null ? InterfaceC38695d.f149630a : interfaceC38695d;
        this.f23183f = (i14 & 1) != 0;
        this.f23184g = (i14 & 2) != 0;
        this.f23185h = (i14 & 4) != 0;
        if (interfaceC4223a == null) {
            this.f23181d = C4231d.f23221a;
            this.f23180c = null;
        } else {
            interfaceC4223a = priorityTaskManager != null ? new C36143l(interfaceC4223a, priorityTaskManager, i15) : interfaceC4223a;
            this.f23181d = interfaceC4223a;
            this.f23180c = interfaceC36134c != null ? new C36145n(interfaceC4223a, interfaceC36134c) : null;
        }
    }

    /* renamed from: v */
    public final void m19503v() {
    }

    /* renamed from: w */
    public final void m19504w(int i14) {
    }
}
