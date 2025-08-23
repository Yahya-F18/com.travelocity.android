package er3;

import cr3.EnumC20577t;
import dr3.AbstractC23045d;
import dr3.AbstractRunnableC23047f;
import dr3.C23051j;
import er3.InterfaceC25556b;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* compiled from: FramedConnection.java */
/* renamed from: er3.d */
/* loaded from: classes11.dex */
public final class C25558d implements Closeable {

    /* renamed from: A */
    public static final ExecutorService f92230A = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C23051j.m67564s("OkHttp FramedConnection", true));

    /* renamed from: d */
    public final EnumC20577t f92231d;

    /* renamed from: e */
    public final boolean f92232e;

    /* renamed from: f */
    public final i f92233f;

    /* renamed from: g */
    public final Map<Integer, C25559e> f92234g;

    /* renamed from: h */
    public final String f92235h;

    /* renamed from: i */
    public int f92236i;

    /* renamed from: j */
    public int f92237j;

    /* renamed from: k */
    public boolean f92238k;

    /* renamed from: l */
    public long f92239l;

    /* renamed from: m */
    public final ExecutorService f92240m;

    /* renamed from: n */
    public Map<Integer, C25566l> f92241n;

    /* renamed from: o */
    public final InterfaceC25567m f92242o;

    /* renamed from: p */
    public int f92243p;

    /* renamed from: q */
    public long f92244q;

    /* renamed from: r */
    public long f92245r;

    /* renamed from: s */
    public C25568n f92246s;

    /* renamed from: t */
    public final C25568n f92247t;

    /* renamed from: u */
    public boolean f92248u;

    /* renamed from: v */
    public final InterfaceC25570p f92249v;

    /* renamed from: w */
    public final Socket f92250w;

    /* renamed from: x */
    public final InterfaceC25557c f92251x;

    /* renamed from: y */
    public final j f92252y;

    /* renamed from: z */
    public final Set<Integer> f92253z;

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$a */
    public class a extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ int f92254e;

        /* renamed from: f */
        public final /* synthetic */ EnumC25555a f92255f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, int i14, EnumC25555a enumC25555a) {
            super(str, objArr);
            this.f92254e = i14;
            this.f92255f = enumC25555a;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            try {
                C25558d.this.m75876W0(this.f92254e, this.f92255f);
            } catch (IOException unused) {
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$b */
    public class b extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ int f92257e;

        /* renamed from: f */
        public final /* synthetic */ long f92258f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, int i14, long j14) {
            super(str, objArr);
            this.f92257e = i14;
            this.f92258f = j14;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            try {
                C25558d.this.f92251x.windowUpdate(this.f92257e, this.f92258f);
            } catch (IOException unused) {
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$c */
    public class c extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ boolean f92260e;

        /* renamed from: f */
        public final /* synthetic */ int f92261f;

        /* renamed from: g */
        public final /* synthetic */ int f92262g;

        /* renamed from: h */
        public final /* synthetic */ C25566l f92263h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, boolean z14, int i14, int i15, C25566l c25566l) {
            super(str, objArr);
            this.f92260e = z14;
            this.f92261f = i14;
            this.f92262g = i15;
            this.f92263h = c25566l;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            try {
                C25558d.this.m75874N0(this.f92260e, this.f92261f, this.f92262g, this.f92263h);
            } catch (IOException unused) {
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$d */
    public class d extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ int f92265e;

        /* renamed from: f */
        public final /* synthetic */ List f92266f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, int i14, List list) {
            super(str, objArr);
            this.f92265e = i14;
            this.f92266f = list;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            if (C25558d.this.f92242o.onRequest(this.f92265e, this.f92266f)) {
                try {
                    C25558d.this.f92251x.mo75845j(this.f92265e, EnumC25555a.CANCEL);
                    synchronized (C25558d.this) {
                        C25558d.this.f92253z.remove(Integer.valueOf(this.f92265e));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$e */
    public class e extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ int f92268e;

        /* renamed from: f */
        public final /* synthetic */ List f92269f;

        /* renamed from: g */
        public final /* synthetic */ boolean f92270g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, int i14, List list, boolean z14) {
            super(str, objArr);
            this.f92268e = i14;
            this.f92269f = list;
            this.f92270g = z14;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            boolean zOnHeaders = C25558d.this.f92242o.onHeaders(this.f92268e, this.f92269f, this.f92270g);
            if (zOnHeaders) {
                try {
                    C25558d.this.f92251x.mo75845j(this.f92268e, EnumC25555a.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zOnHeaders || this.f92270g) {
                synchronized (C25558d.this) {
                    C25558d.this.f92253z.remove(Integer.valueOf(this.f92268e));
                }
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$f */
    public class f extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ int f92272e;

        /* renamed from: f */
        public final /* synthetic */ Buffer f92273f;

        /* renamed from: g */
        public final /* synthetic */ int f92274g;

        /* renamed from: h */
        public final /* synthetic */ boolean f92275h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, int i14, Buffer buffer, int i15, boolean z14) {
            super(str, objArr);
            this.f92272e = i14;
            this.f92273f = buffer;
            this.f92274g = i15;
            this.f92275h = z14;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            try {
                boolean zOnData = C25558d.this.f92242o.onData(this.f92272e, this.f92273f, this.f92274g, this.f92275h);
                if (zOnData) {
                    C25558d.this.f92251x.mo75845j(this.f92272e, EnumC25555a.CANCEL);
                }
                if (zOnData || this.f92275h) {
                    synchronized (C25558d.this) {
                        C25558d.this.f92253z.remove(Integer.valueOf(this.f92272e));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$g */
    public class g extends AbstractRunnableC23047f {

        /* renamed from: e */
        public final /* synthetic */ int f92277e;

        /* renamed from: f */
        public final /* synthetic */ EnumC25555a f92278f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Object[] objArr, int i14, EnumC25555a enumC25555a) {
            super(str, objArr);
            this.f92277e = i14;
            this.f92278f = enumC25555a;
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() {
            C25558d.this.f92242o.mo76021a(this.f92277e, this.f92278f);
            synchronized (C25558d.this) {
                C25558d.this.f92253z.remove(Integer.valueOf(this.f92277e));
            }
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$h */
    public static class h {

        /* renamed from: a */
        public Socket f92280a;

        /* renamed from: b */
        public String f92281b;

        /* renamed from: c */
        public BufferedSource f92282c;

        /* renamed from: d */
        public BufferedSink f92283d;

        /* renamed from: e */
        public i f92284e = i.f92288a;

        /* renamed from: f */
        public EnumC20577t f92285f = EnumC20577t.SPDY_3;

        /* renamed from: g */
        public InterfaceC25567m f92286g = InterfaceC25567m.f92380a;

        /* renamed from: h */
        public boolean f92287h;

        public h(boolean z14) throws IOException {
            this.f92287h = z14;
        }

        /* renamed from: i */
        public C25558d m75900i() throws IOException {
            return new C25558d(this, null);
        }

        /* renamed from: j */
        public h m75901j(EnumC20577t enumC20577t) {
            this.f92285f = enumC20577t;
            return this;
        }

        /* renamed from: k */
        public h m75902k(Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink) {
            this.f92280a = socket;
            this.f92281b = str;
            this.f92282c = bufferedSource;
            this.f92283d = bufferedSink;
            return this;
        }
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$j */
    public class j extends AbstractRunnableC23047f implements InterfaceC25556b.a {

        /* renamed from: e */
        public final InterfaceC25556b f92289e;

        /* compiled from: FramedConnection.java */
        /* renamed from: er3.d$j$a */
        public class a extends AbstractRunnableC23047f {

            /* renamed from: e */
            public final /* synthetic */ C25559e f92291e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object[] objArr, C25559e c25559e) {
                super(str, objArr);
                this.f92291e = c25559e;
            }

            @Override // dr3.AbstractRunnableC23047f
            /* renamed from: a */
            public void mo67524a() {
                try {
                    C25558d.this.f92233f.mo75904b(this.f92291e);
                } catch (IOException e14) {
                    AbstractC23045d.f79885a.log(Level.INFO, "FramedConnection.Listener failure for " + C25558d.this.f92235h, (Throwable) e14);
                    try {
                        this.f92291e.m75918l(EnumC25555a.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* compiled from: FramedConnection.java */
        /* renamed from: er3.d$j$b */
        public class b extends AbstractRunnableC23047f {
            public b(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // dr3.AbstractRunnableC23047f
            /* renamed from: a */
            public void mo67524a() {
                C25558d.this.f92233f.m75903a(C25558d.this);
            }
        }

        /* compiled from: FramedConnection.java */
        /* renamed from: er3.d$j$c */
        public class c extends AbstractRunnableC23047f {

            /* renamed from: e */
            public final /* synthetic */ C25568n f92294e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, Object[] objArr, C25568n c25568n) {
                super(str, objArr);
                this.f92294e = c25568n;
            }

            @Override // dr3.AbstractRunnableC23047f
            /* renamed from: a */
            public void mo67524a() {
                try {
                    C25558d.this.f92251x.mo75843R0(this.f92294e);
                } catch (IOException unused) {
                }
            }
        }

        public /* synthetic */ j(C25558d c25558d, InterfaceC25556b interfaceC25556b, a aVar) {
            this(interfaceC25556b);
        }

        @Override // dr3.AbstractRunnableC23047f
        /* renamed from: a */
        public void mo67524a() throws Throwable {
            EnumC25555a enumC25555a;
            EnumC25555a enumC25555a2;
            EnumC25555a enumC25555a3 = EnumC25555a.INTERNAL_ERROR;
            try {
                try {
                    if (!C25558d.this.f92232e) {
                        this.f92289e.mo75836w();
                    }
                    while (this.f92289e.mo75837x0(this)) {
                    }
                    enumC25555a2 = EnumC25555a.NO_ERROR;
                    try {
                        try {
                            C25558d.this.m75880c0(enumC25555a2, EnumC25555a.CANCEL);
                        } catch (IOException unused) {
                            EnumC25555a enumC25555a4 = EnumC25555a.PROTOCOL_ERROR;
                            C25558d.this.m75880c0(enumC25555a4, enumC25555a4);
                            C23051j.m67548c(this.f92289e);
                        }
                    } catch (Throwable th4) {
                        enumC25555a = enumC25555a2;
                        th = th4;
                        try {
                            C25558d.this.m75880c0(enumC25555a, enumC25555a3);
                        } catch (IOException unused2) {
                        }
                        C23051j.m67548c(this.f92289e);
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
                enumC25555a2 = enumC25555a3;
            } catch (Throwable th5) {
                th = th5;
                enumC25555a = enumC25555a3;
                C25558d.this.m75880c0(enumC25555a, enumC25555a3);
                C23051j.m67548c(this.f92289e);
                throw th;
            }
            C23051j.m67548c(this.f92289e);
        }

        /* renamed from: b */
        public final void m75905b(C25568n c25568n) {
            C25558d.f92230A.execute(new c("OkHttp %s ACK Settings", new Object[]{C25558d.this.f92235h}, c25568n));
        }

        @Override // er3.InterfaceC25556b.a
        public void data(boolean z14, int i14, BufferedSource bufferedSource, int i15) throws IOException {
            if (C25558d.this.m75890y0(i14)) {
                C25558d.this.m75886o0(i14, bufferedSource, i15, z14);
                return;
            }
            C25559e c25559eM75882k0 = C25558d.this.m75882k0(i14);
            if (c25559eM75882k0 == null) {
                C25558d.this.m75878Z0(i14, EnumC25555a.INVALID_STREAM);
                bufferedSource.skip(i15);
            } else {
                c25559eM75882k0.m75928v(bufferedSource, i15);
                if (z14) {
                    c25559eM75882k0.m75929w();
                }
            }
        }

        @Override // er3.InterfaceC25556b.a
        /* renamed from: j */
        public void mo75838j(int i14, EnumC25555a enumC25555a) {
            if (C25558d.this.m75890y0(i14)) {
                C25558d.this.m75889w0(i14, enumC25555a);
                return;
            }
            C25559e c25559eM75869C0 = C25558d.this.m75869C0(i14);
            if (c25559eM75869C0 != null) {
                c25559eM75869C0.m75931y(enumC25555a);
            }
        }

        @Override // er3.InterfaceC25556b.a
        /* renamed from: k */
        public void mo75839k(boolean z14, boolean z15, int i14, int i15, List<C25560f> list, EnumC25561g enumC25561g) {
            if (C25558d.this.m75890y0(i14)) {
                C25558d.this.m75887q0(i14, list, z15);
                return;
            }
            synchronized (C25558d.this) {
                try {
                    if (C25558d.this.f92238k) {
                        return;
                    }
                    C25559e c25559eM75882k0 = C25558d.this.m75882k0(i14);
                    if (c25559eM75882k0 != null) {
                        if (enumC25561g.m75946l()) {
                            c25559eM75882k0.m75920n(EnumC25555a.PROTOCOL_ERROR);
                            C25558d.this.m75869C0(i14);
                            return;
                        } else {
                            c25559eM75882k0.m75930x(list, enumC25561g);
                            if (z15) {
                                c25559eM75882k0.m75929w();
                                return;
                            }
                            return;
                        }
                    }
                    if (enumC25561g.m75945i()) {
                        C25558d.this.m75878Z0(i14, EnumC25555a.INVALID_STREAM);
                        return;
                    }
                    if (i14 <= C25558d.this.f92236i) {
                        return;
                    }
                    if (i14 % 2 == C25558d.this.f92237j % 2) {
                        return;
                    }
                    C25559e c25559e = new C25559e(i14, C25558d.this, z14, z15, list);
                    C25558d.this.f92236i = i14;
                    C25558d.this.f92234g.put(Integer.valueOf(i14), c25559e);
                    C25558d.f92230A.execute(new a("OkHttp %s stream %d", new Object[]{C25558d.this.f92235h, Integer.valueOf(i14)}, c25559e));
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // er3.InterfaceC25556b.a
        /* renamed from: l */
        public void mo75840l(int i14, EnumC25555a enumC25555a, ByteString byteString) {
            C25559e[] c25559eArr;
            byteString.size();
            synchronized (C25558d.this) {
                c25559eArr = (C25559e[]) C25558d.this.f92234g.values().toArray(new C25559e[C25558d.this.f92234g.size()]);
                C25558d.this.f92238k = true;
            }
            for (C25559e c25559e : c25559eArr) {
                if (c25559e.m75921o() > i14 && c25559e.m75925s()) {
                    c25559e.m75931y(EnumC25555a.REFUSED_STREAM);
                    C25558d.this.m75869C0(c25559e.m75921o());
                }
            }
        }

        @Override // er3.InterfaceC25556b.a
        /* renamed from: m */
        public void mo75841m(boolean z14, C25568n c25568n) {
            C25559e[] c25559eArr;
            long j14;
            synchronized (C25558d.this) {
                try {
                    int iM76026e = C25558d.this.f92247t.m76026e(65536);
                    if (z14) {
                        C25558d.this.f92247t.m76022a();
                    }
                    C25558d.this.f92247t.m76031j(c25568n);
                    if (C25558d.this.m75881i0() == EnumC20577t.HTTP_2) {
                        m75905b(c25568n);
                    }
                    int iM76026e2 = C25558d.this.f92247t.m76026e(65536);
                    c25559eArr = null;
                    if (iM76026e2 == -1 || iM76026e2 == iM76026e) {
                        j14 = 0;
                    } else {
                        j14 = iM76026e2 - iM76026e;
                        if (!C25558d.this.f92248u) {
                            C25558d.this.m75877Z(j14);
                            C25558d.this.f92248u = true;
                        }
                        if (!C25558d.this.f92234g.isEmpty()) {
                            c25559eArr = (C25559e[]) C25558d.this.f92234g.values().toArray(new C25559e[C25558d.this.f92234g.size()]);
                        }
                    }
                    C25558d.f92230A.execute(new b("OkHttp %s settings", C25558d.this.f92235h));
                } finally {
                }
            }
            if (c25559eArr == null || j14 == 0) {
                return;
            }
            for (C25559e c25559e : c25559eArr) {
                synchronized (c25559e) {
                    c25559e.m75915i(j14);
                }
            }
        }

        @Override // er3.InterfaceC25556b.a
        public void ping(boolean z14, int i14, int i15) {
            if (!z14) {
                C25558d.this.m75875V0(true, i14, i15, null);
                return;
            }
            C25566l c25566lM75891z0 = C25558d.this.m75891z0(i14);
            if (c25566lM75891z0 != null) {
                c25566lM75891z0.m76019b();
            }
        }

        @Override // er3.InterfaceC25556b.a
        public void pushPromise(int i14, int i15, List<C25560f> list) throws Throwable {
            C25558d.this.m75888t0(i15, list);
        }

        @Override // er3.InterfaceC25556b.a
        public void windowUpdate(int i14, long j14) {
            if (i14 == 0) {
                synchronized (C25558d.this) {
                    C25558d c25558d = C25558d.this;
                    c25558d.f92245r += j14;
                    c25558d.notifyAll();
                }
                return;
            }
            C25559e c25559eM75882k0 = C25558d.this.m75882k0(i14);
            if (c25559eM75882k0 != null) {
                synchronized (c25559eM75882k0) {
                    c25559eM75882k0.m75915i(j14);
                }
            }
        }

        public j(InterfaceC25556b interfaceC25556b) {
            super("OkHttp %s", C25558d.this.f92235h);
            this.f92289e = interfaceC25556b;
        }

        @Override // er3.InterfaceC25556b.a
        public void ackSettings() {
        }

        @Override // er3.InterfaceC25556b.a
        public void priority(int i14, int i15, int i16, boolean z14) {
        }
    }

    public /* synthetic */ C25558d(h hVar, a aVar) throws IOException {
        this(hVar);
    }

    /* renamed from: C0 */
    public synchronized C25559e m75869C0(int i14) {
        C25559e c25559eRemove;
        try {
            c25559eRemove = this.f92234g.remove(Integer.valueOf(i14));
            if (c25559eRemove != null && this.f92234g.isEmpty()) {
                m75871J0(true);
            }
            notifyAll();
        } catch (Throwable th4) {
            throw th4;
        }
        return c25559eRemove;
    }

    /* renamed from: E0 */
    public void m75870E0() throws IOException {
        this.f92251x.connectionPreface();
        this.f92251x.mo75842P0(this.f92246s);
        if (this.f92246s.m76026e(65536) != 65536) {
            this.f92251x.windowUpdate(0, r0 - 65536);
        }
    }

    /* renamed from: J0 */
    public final synchronized void m75871J0(boolean z14) {
        long jNanoTime;
        if (z14) {
            try {
                jNanoTime = System.nanoTime();
            } catch (Throwable th4) {
                throw th4;
            }
        } else {
            jNanoTime = Long.MAX_VALUE;
        }
        this.f92239l = jNanoTime;
    }

    /* renamed from: K0 */
    public void m75872K0(EnumC25555a enumC25555a) throws IOException {
        synchronized (this.f92251x) {
            synchronized (this) {
                if (this.f92238k) {
                    return;
                }
                this.f92238k = true;
                this.f92251x.mo75846p0(this.f92236i, enumC25555a, C23051j.f79907a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f92251x.maxDataLength());
        r6 = r2;
        r8.f92245r -= r6;
     */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m75873L0(int r9, boolean r10, okio.Buffer r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            er3.c r8 = r8.f92251x
            r8.data(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L60
            monitor-enter(r8)
        L12:
            long r4 = r8.f92245r     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L32
            java.util.Map<java.lang.Integer, er3.e> r2 = r8.f92234g     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            if (r2 == 0) goto L2a
            r8.wait()     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            goto L12
        L28:
            r9 = move-exception
            goto L5e
        L2a:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
        L32:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L28
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L28
            er3.c r4 = r8.f92251x     // Catch: java.lang.Throwable -> L28
            int r4 = r4.maxDataLength()     // Catch: java.lang.Throwable -> L28
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L28
            long r4 = r8.f92245r     // Catch: java.lang.Throwable -> L28
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r4 = r4 - r6
            r8.f92245r = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            long r12 = r12 - r6
            er3.c r4 = r8.f92251x
            if (r10 == 0) goto L53
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L53
            r5 = 1
            goto L54
        L53:
            r5 = r3
        L54:
            r4.data(r5, r9, r11, r2)
            goto Ld
        L58:
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            throw r9     // Catch: java.lang.Throwable -> L28
        L5e:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            throw r9
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: er3.C25558d.m75873L0(int, boolean, okio.Buffer, long):void");
    }

    /* renamed from: N0 */
    public final void m75874N0(boolean z14, int i14, int i15, C25566l c25566l) throws IOException {
        synchronized (this.f92251x) {
            if (c25566l != null) {
                try {
                    c25566l.m76020c();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            this.f92251x.ping(z14, i14, i15);
        }
    }

    /* renamed from: V0 */
    public final void m75875V0(boolean z14, int i14, int i15, C25566l c25566l) {
        f92230A.execute(new c("OkHttp %s ping %08x%08x", new Object[]{this.f92235h, Integer.valueOf(i14), Integer.valueOf(i15)}, z14, i14, i15, c25566l));
    }

    /* renamed from: W0 */
    public void m75876W0(int i14, EnumC25555a enumC25555a) throws IOException {
        this.f92251x.mo75845j(i14, enumC25555a);
    }

    /* renamed from: Z */
    public void m75877Z(long j14) {
        this.f92245r += j14;
        if (j14 > 0) {
            notifyAll();
        }
    }

    /* renamed from: Z0 */
    public void m75878Z0(int i14, EnumC25555a enumC25555a) {
        f92230A.submit(new a("OkHttp %s stream %d", new Object[]{this.f92235h, Integer.valueOf(i14)}, i14, enumC25555a));
    }

    /* renamed from: b1 */
    public void m75879b1(int i14, long j14) {
        f92230A.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f92235h, Integer.valueOf(i14)}, i14, j14));
    }

    /* renamed from: c0 */
    public final void m75880c0(EnumC25555a enumC25555a, EnumC25555a enumC25555a2) throws IOException {
        int i14;
        C25559e[] c25559eArr;
        C25566l[] c25566lArr = null;
        try {
            m75872K0(enumC25555a);
            e = null;
        } catch (IOException e14) {
            e = e14;
        }
        synchronized (this) {
            try {
                if (this.f92234g.isEmpty()) {
                    c25559eArr = null;
                } else {
                    c25559eArr = (C25559e[]) this.f92234g.values().toArray(new C25559e[this.f92234g.size()]);
                    this.f92234g.clear();
                    m75871J0(false);
                }
                Map<Integer, C25566l> map = this.f92241n;
                if (map != null) {
                    C25566l[] c25566lArr2 = (C25566l[]) map.values().toArray(new C25566l[this.f92241n.size()]);
                    this.f92241n = null;
                    c25566lArr = c25566lArr2;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (c25559eArr != null) {
            for (C25559e c25559e : c25559eArr) {
                try {
                    c25559e.m75918l(enumC25555a2);
                } catch (IOException e15) {
                    if (e != null) {
                        e = e15;
                    }
                }
            }
        }
        if (c25566lArr != null) {
            for (C25566l c25566l : c25566lArr) {
                c25566l.m76018a();
            }
        }
        try {
            this.f92251x.close();
        } catch (IOException e16) {
            if (e == null) {
                e = e16;
            }
        }
        try {
            this.f92250w.close();
        } catch (IOException e17) {
            e = e17;
        }
        if (e != null) {
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m75880c0(EnumC25555a.NO_ERROR, EnumC25555a.CANCEL);
    }

    public void flush() throws IOException {
        this.f92251x.flush();
    }

    /* renamed from: i0 */
    public EnumC20577t m75881i0() {
        return this.f92231d;
    }

    /* renamed from: k0 */
    public synchronized C25559e m75882k0(int i14) {
        return this.f92234g.get(Integer.valueOf(i14));
    }

    /* renamed from: l0 */
    public synchronized int m75883l0() {
        return this.f92247t.m76027f(Integer.MAX_VALUE);
    }

    /* renamed from: m0 */
    public final C25559e m75884m0(int i14, List<C25560f> list, boolean z14, boolean z15) throws IOException {
        int i15;
        C25559e c25559e;
        boolean z16 = !z14;
        boolean z17 = !z15;
        synchronized (this.f92251x) {
            try {
                synchronized (this) {
                    try {
                        if (this.f92238k) {
                            throw new IOException("shutdown");
                        }
                        i15 = this.f92237j;
                        this.f92237j = i15 + 2;
                        try {
                            c25559e = new C25559e(i15, this, z16, z17, list);
                            if (c25559e.m75926t()) {
                                this.f92234g.put(Integer.valueOf(i15), c25559e);
                                m75871J0(false);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            this = this;
                            Throwable th5 = th;
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                if (i14 == 0) {
                    this.f92251x.mo75844a1(z16, z17, i15, i14, list);
                } else {
                    if (this.f92232e) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.f92251x.pushPromise(i14, i15, list);
                }
            } finally {
            }
        }
        if (!z14) {
            this.f92251x.flush();
        }
        return c25559e;
    }

    /* renamed from: n0 */
    public C25559e m75885n0(List<C25560f> list, boolean z14, boolean z15) throws IOException {
        return m75884m0(0, list, z14, z15);
    }

    /* renamed from: o0 */
    public final void m75886o0(int i14, BufferedSource bufferedSource, int i15, boolean z14) throws IOException {
        Buffer buffer = new Buffer();
        long j14 = i15;
        bufferedSource.require(j14);
        bufferedSource.read(buffer, j14);
        if (buffer.size() == j14) {
            this.f92240m.execute(new f("OkHttp %s Push Data[%s]", new Object[]{this.f92235h, Integer.valueOf(i14)}, i14, buffer, i15, z14));
            return;
        }
        throw new IOException(buffer.size() + " != " + i15);
    }

    /* renamed from: q0 */
    public final void m75887q0(int i14, List<C25560f> list, boolean z14) {
        this.f92240m.execute(new e("OkHttp %s Push Headers[%s]", new Object[]{this.f92235h, Integer.valueOf(i14)}, i14, list, z14));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:19:0x0041
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* renamed from: t0 */
    public final void m75888t0(int r8, java.util.List<er3.C25560f> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.Set<java.lang.Integer> r0 = r7.f92253z     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L18
            er3.a r9 = er3.EnumC25555a.PROTOCOL_ERROR     // Catch: java.lang.Throwable -> L14
            r7.m75878Z0(r8, r9)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            r0 = move-exception
            r8 = r0
            r2 = r7
            goto L3f
        L18:
            java.util.Set<java.lang.Integer> r0 = r7.f92253z     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L3c
            r0.add(r1)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.ExecutorService r0 = r7.f92240m
            er3.d$d r1 = new er3.d$d
            java.lang.String r3 = "OkHttp %s Push Request[%s]"
            java.lang.String r2 = r7.f92235h
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r4}
            r2 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r3, r4, r5, r6)
            r0.execute(r1)
            return
        L3c:
            r0 = move-exception
            r2 = r7
        L3e:
            r8 = r0
        L3f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L41
            throw r8
        L41:
            r0 = move-exception
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: er3.C25558d.m75888t0(int, java.util.List):void");
    }

    /* renamed from: w0 */
    public final void m75889w0(int i14, EnumC25555a enumC25555a) {
        this.f92240m.execute(new g("OkHttp %s Push Reset[%s]", new Object[]{this.f92235h, Integer.valueOf(i14)}, i14, enumC25555a));
    }

    /* renamed from: y0 */
    public final boolean m75890y0(int i14) {
        return this.f92231d == EnumC20577t.HTTP_2 && i14 != 0 && (i14 & 1) == 0;
    }

    /* renamed from: z0 */
    public final synchronized C25566l m75891z0(int i14) {
        Map<Integer, C25566l> map;
        map = this.f92241n;
        return map != null ? map.remove(Integer.valueOf(i14)) : null;
    }

    public C25558d(h hVar) throws IOException {
        this.f92234g = new HashMap();
        this.f92239l = System.nanoTime();
        this.f92244q = 0L;
        this.f92246s = new C25568n();
        C25568n c25568n = new C25568n();
        this.f92247t = c25568n;
        this.f92248u = false;
        this.f92253z = new LinkedHashSet();
        EnumC20577t enumC20577t = hVar.f92285f;
        this.f92231d = enumC20577t;
        this.f92242o = hVar.f92286g;
        boolean z14 = hVar.f92287h;
        this.f92232e = z14;
        this.f92233f = hVar.f92284e;
        this.f92237j = hVar.f92287h ? 1 : 2;
        if (hVar.f92287h && enumC20577t == EnumC20577t.HTTP_2) {
            this.f92237j += 2;
        }
        this.f92243p = hVar.f92287h ? 1 : 2;
        if (hVar.f92287h) {
            this.f92246s.m76033l(7, 0, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        }
        String str = hVar.f92281b;
        this.f92235h = str;
        a aVar = null;
        if (enumC20577t == EnumC20577t.HTTP_2) {
            this.f92249v = new C25563i();
            this.f92240m = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C23051j.m67564s(String.format("OkHttp %s Push Observer", str), true));
            c25568n.m76033l(7, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            c25568n.m76033l(5, 0, Http2.INITIAL_MAX_FRAME_SIZE);
        } else {
            if (enumC20577t != EnumC20577t.SPDY_3) {
                throw new AssertionError(enumC20577t);
            }
            this.f92249v = new C25569o();
            this.f92240m = null;
        }
        this.f92245r = c25568n.m76026e(65536);
        this.f92250w = hVar.f92280a;
        this.f92251x = this.f92249v.mo75986b(hVar.f92283d, z14);
        j jVar = new j(this, this.f92249v.mo75985a(hVar.f92282c, z14), aVar);
        this.f92252y = jVar;
        new Thread(jVar).start();
    }

    /* compiled from: FramedConnection.java */
    /* renamed from: er3.d$i */
    public static abstract class i {

        /* renamed from: a */
        public static final i f92288a = new a();

        /* compiled from: FramedConnection.java */
        /* renamed from: er3.d$i$a */
        public static class a extends i {
            @Override // er3.C25558d.i
            /* renamed from: b */
            public void mo75904b(C25559e c25559e) throws IOException {
                c25559e.m75918l(EnumC25555a.REFUSED_STREAM);
            }
        }

        /* renamed from: b */
        public abstract void mo75904b(C25559e c25559e) throws IOException;

        /* renamed from: a */
        public void m75903a(C25558d c25558d) {
        }
    }
}
