package ee0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8019k;
import com.bumptech.glide.C8782d;
import com.bumptech.glide.EnumC8785g;
import ee0.C24625p;
import ee0.RunnableC24617h;
import ge0.C29711b;
import ge0.InterfaceC29710a;
import ge0.InterfaceC29717h;
import he0.ExecutorServiceC31967a;
import java.util.Map;
import java.util.concurrent.Executor;
import p397l3.InterfaceC42823f;
import te0.InterfaceC72489h;
import xe0.C82583g;
import xe0.C82587k;
import ye0.C85318a;

/* compiled from: Engine.java */
/* renamed from: ee0.k */
/* loaded from: classes17.dex */
public class C24620k implements InterfaceC24622m, InterfaceC29717h.a, C24625p.a {

    /* renamed from: i */
    public static final boolean f87841i = Log.isLoggable("Engine", 2);

    /* renamed from: a */
    public final C24627r f87842a;

    /* renamed from: b */
    public final C24624o f87843b;

    /* renamed from: c */
    public final InterfaceC29717h f87844c;

    /* renamed from: d */
    public final b f87845d;

    /* renamed from: e */
    public final C24633x f87846e;

    /* renamed from: f */
    public final c f87847f;

    /* renamed from: g */
    public final a f87848g;

    /* renamed from: h */
    public final C24610a f87849h;

    /* compiled from: Engine.java */
    /* renamed from: ee0.k$a */
    public static class a {

        /* renamed from: a */
        public final RunnableC24617h.e f87850a;

        /* renamed from: b */
        public final InterfaceC42823f<RunnableC24617h<?>> f87851b = C85318a.m268107d(150, new C89660a());

        /* renamed from: c */
        public int f87852c;

        /* compiled from: Engine.java */
        /* renamed from: ee0.k$a$a, reason: collision with other inner class name */
        public class C89660a implements C85318a.d<RunnableC24617h<?>> {
            public C89660a() {
            }

            @Override // ye0.C85318a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public RunnableC24617h<?> create() {
                a aVar = a.this;
                return new RunnableC24617h<>(aVar.f87850a, aVar.f87851b);
            }
        }

        public a(RunnableC24617h.e eVar) {
            this.f87850a = eVar;
        }

        /* renamed from: a */
        public <R> RunnableC24617h<R> m72803a(C8782d c8782d, Object obj, C24623n c24623n, InterfaceC8013e interfaceC8013e, int i14, int i15, Class<?> cls, Class<R> cls2, EnumC8785g enumC8785g, AbstractC24619j abstractC24619j, Map<Class<?>, InterfaceC8019k<?>> map, boolean z14, boolean z15, boolean z16, C8015g c8015g, RunnableC24617h.b<R> bVar) {
            RunnableC24617h runnableC24617h = (RunnableC24617h) C82587k.m260876d(this.f87851b.mo135051a());
            int i16 = this.f87852c;
            this.f87852c = i16 + 1;
            return runnableC24617h.m72766w(c8782d, obj, c24623n, interfaceC8013e, i14, i15, cls, cls2, enumC8785g, abstractC24619j, map, z14, z15, z16, c8015g, bVar, i16);
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: ee0.k$b */
    public static class b {

        /* renamed from: a */
        public final ExecutorServiceC31967a f87854a;

        /* renamed from: b */
        public final ExecutorServiceC31967a f87855b;

        /* renamed from: c */
        public final ExecutorServiceC31967a f87856c;

        /* renamed from: d */
        public final ExecutorServiceC31967a f87857d;

        /* renamed from: e */
        public final InterfaceC24622m f87858e;

        /* renamed from: f */
        public final C24625p.a f87859f;

        /* renamed from: g */
        public final InterfaceC42823f<C24621l<?>> f87860g = C85318a.m268107d(150, new a());

        /* compiled from: Engine.java */
        /* renamed from: ee0.k$b$a */
        public class a implements C85318a.d<C24621l<?>> {
            public a() {
            }

            @Override // ye0.C85318a.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C24621l<?> create() {
                b bVar = b.this;
                return new C24621l<>(bVar.f87854a, bVar.f87855b, bVar.f87856c, bVar.f87857d, bVar.f87858e, bVar.f87859f, bVar.f87860g);
            }
        }

        public b(ExecutorServiceC31967a executorServiceC31967a, ExecutorServiceC31967a executorServiceC31967a2, ExecutorServiceC31967a executorServiceC31967a3, ExecutorServiceC31967a executorServiceC31967a4, InterfaceC24622m interfaceC24622m, C24625p.a aVar) {
            this.f87854a = executorServiceC31967a;
            this.f87855b = executorServiceC31967a2;
            this.f87856c = executorServiceC31967a3;
            this.f87857d = executorServiceC31967a4;
            this.f87858e = interfaceC24622m;
            this.f87859f = aVar;
        }

        /* renamed from: a */
        public <R> C24621l<R> m72805a(InterfaceC8013e interfaceC8013e, boolean z14, boolean z15, boolean z16, boolean z17) {
            return ((C24621l) C82587k.m260876d(this.f87860g.mo135051a())).m72816l(interfaceC8013e, z14, z15, z16, z17);
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: ee0.k$c */
    public static class c implements RunnableC24617h.e {

        /* renamed from: a */
        public final InterfaceC29710a.a f87862a;

        /* renamed from: b */
        public volatile InterfaceC29710a f87863b;

        public c(InterfaceC29710a.a aVar) {
            this.f87862a = aVar;
        }

        @Override // ee0.RunnableC24617h.e
        /* renamed from: a */
        public InterfaceC29710a mo72778a() {
            if (this.f87863b == null) {
                synchronized (this) {
                    try {
                        if (this.f87863b == null) {
                            this.f87863b = this.f87862a.build();
                        }
                        if (this.f87863b == null) {
                            this.f87863b = new C29711b();
                        }
                    } finally {
                    }
                }
            }
            return this.f87863b;
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: ee0.k$d */
    public class d {

        /* renamed from: a */
        public final C24621l<?> f87864a;

        /* renamed from: b */
        public final InterfaceC72489h f87865b;

        public d(InterfaceC72489h interfaceC72489h, C24621l<?> c24621l) {
            this.f87865b = interfaceC72489h;
            this.f87864a = c24621l;
        }

        /* renamed from: a */
        public void m72807a() {
            synchronized (C24620k.this) {
                this.f87864a.m72821r(this.f87865b);
            }
        }
    }

    public C24620k(InterfaceC29717h interfaceC29717h, InterfaceC29710a.a aVar, ExecutorServiceC31967a executorServiceC31967a, ExecutorServiceC31967a executorServiceC31967a2, ExecutorServiceC31967a executorServiceC31967a3, ExecutorServiceC31967a executorServiceC31967a4, boolean z14) {
        this(interfaceC29717h, aVar, executorServiceC31967a, executorServiceC31967a2, executorServiceC31967a3, executorServiceC31967a4, null, null, null, null, null, null, z14);
    }

    /* renamed from: j */
    public static void m72791j(String str, long j14, InterfaceC8013e interfaceC8013e) {
        Log.v("Engine", str + " in " + C82583g.m260861a(j14) + "ms, key: " + interfaceC8013e);
    }

    @Override // ee0.C24625p.a
    /* renamed from: a */
    public void mo72792a(InterfaceC8013e interfaceC8013e, C24625p<?> c24625p) {
        this.f87849h.m72708d(interfaceC8013e);
        if (c24625p.m72834e()) {
            this.f87844c.mo88602d(interfaceC8013e, c24625p);
        } else {
            this.f87846e.m72849a(c24625p, false);
        }
    }

    @Override // ee0.InterfaceC24622m
    /* renamed from: b */
    public synchronized void mo72793b(C24621l<?> c24621l, InterfaceC8013e interfaceC8013e, C24625p<?> c24625p) {
        if (c24625p != null) {
            try {
                if (c24625p.m72834e()) {
                    this.f87849h.m72705a(interfaceC8013e, c24625p);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f87842a.m72839d(interfaceC8013e, c24621l);
    }

    @Override // ge0.InterfaceC29717h.a
    /* renamed from: c */
    public void mo72794c(@NonNull InterfaceC24630u<?> interfaceC24630u) {
        this.f87846e.m72849a(interfaceC24630u, true);
    }

    @Override // ee0.InterfaceC24622m
    /* renamed from: d */
    public synchronized void mo72795d(C24621l<?> c24621l, InterfaceC8013e interfaceC8013e) {
        this.f87842a.m72839d(interfaceC8013e, c24621l);
    }

    /* renamed from: e */
    public final C24625p<?> m72796e(InterfaceC8013e interfaceC8013e) {
        InterfaceC24630u<?> interfaceC24630uMo88603e = this.f87844c.mo88603e(interfaceC8013e);
        if (interfaceC24630uMo88603e == null) {
            return null;
        }
        return interfaceC24630uMo88603e instanceof C24625p ? (C24625p) interfaceC24630uMo88603e : new C24625p<>(interfaceC24630uMo88603e, true, true, interfaceC8013e, this);
    }

    /* renamed from: f */
    public <R> d m72797f(C8782d c8782d, Object obj, InterfaceC8013e interfaceC8013e, int i14, int i15, Class<?> cls, Class<R> cls2, EnumC8785g enumC8785g, AbstractC24619j abstractC24619j, Map<Class<?>, InterfaceC8019k<?>> map, boolean z14, boolean z15, C8015g c8015g, boolean z16, boolean z17, boolean z18, boolean z19, InterfaceC72489h interfaceC72489h, Executor executor) {
        long jM260862b = f87841i ? C82583g.m260862b() : 0L;
        C24623n c24623nM72829a = this.f87843b.m72829a(obj, interfaceC8013e, i14, i15, map, cls, cls2, c8015g);
        synchronized (this) {
            try {
                C24625p<?> c24625pM72800i = m72800i(c24623nM72829a, z16, jM260862b);
                if (c24625pM72800i == null) {
                    return m72802l(c8782d, obj, interfaceC8013e, i14, i15, cls, cls2, enumC8785g, abstractC24619j, map, z14, z15, c8015g, z16, z17, z18, z19, interfaceC72489h, executor, c24623nM72829a, jM260862b);
                }
                interfaceC72489h.mo35456d(c24625pM72800i, EnumC8009a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final C24625p<?> m72798g(InterfaceC8013e interfaceC8013e) {
        C24625p<?> c24625pM72709e = this.f87849h.m72709e(interfaceC8013e);
        if (c24625pM72709e != null) {
            c24625pM72709e.m72832c();
        }
        return c24625pM72709e;
    }

    /* renamed from: h */
    public final C24625p<?> m72799h(InterfaceC8013e interfaceC8013e) {
        C24625p<?> c24625pM72796e = m72796e(interfaceC8013e);
        if (c24625pM72796e != null) {
            c24625pM72796e.m72832c();
            this.f87849h.m72705a(interfaceC8013e, c24625pM72796e);
        }
        return c24625pM72796e;
    }

    /* renamed from: i */
    public final C24625p<?> m72800i(C24623n c24623n, boolean z14, long j14) {
        if (!z14) {
            return null;
        }
        C24625p<?> c24625pM72798g = m72798g(c24623n);
        if (c24625pM72798g != null) {
            if (f87841i) {
                m72791j("Loaded resource from active resources", j14, c24623n);
            }
            return c24625pM72798g;
        }
        C24625p<?> c24625pM72799h = m72799h(c24623n);
        if (c24625pM72799h == null) {
            return null;
        }
        if (f87841i) {
            m72791j("Loaded resource from cache", j14, c24623n);
        }
        return c24625pM72799h;
    }

    /* renamed from: k */
    public void m72801k(InterfaceC24630u<?> interfaceC24630u) {
        if (!(interfaceC24630u instanceof C24625p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C24625p) interfaceC24630u).m72835f();
    }

    /* renamed from: l */
    public final <R> d m72802l(C8782d c8782d, Object obj, InterfaceC8013e interfaceC8013e, int i14, int i15, Class<?> cls, Class<R> cls2, EnumC8785g enumC8785g, AbstractC24619j abstractC24619j, Map<Class<?>, InterfaceC8019k<?>> map, boolean z14, boolean z15, C8015g c8015g, boolean z16, boolean z17, boolean z18, boolean z19, InterfaceC72489h interfaceC72489h, Executor executor, C24623n c24623n, long j14) {
        C24621l<?> c24621lM72836a = this.f87842a.m72836a(c24623n, z19);
        if (c24621lM72836a != null) {
            c24621lM72836a.m72809a(interfaceC72489h, executor);
            if (f87841i) {
                m72791j("Added to existing load", j14, c24623n);
            }
            return new d(interfaceC72489h, c24621lM72836a);
        }
        C24621l<R> c24621lM72805a = this.f87845d.m72805a(c24623n, z16, z17, z18, z19);
        RunnableC24617h<R> runnableC24617hM72803a = this.f87848g.m72803a(c8782d, obj, c24623n, interfaceC8013e, i14, i15, cls, cls2, enumC8785g, abstractC24619j, map, z14, z15, z19, c8015g, c24621lM72805a);
        this.f87842a.m72838c(c24623n, c24621lM72805a);
        c24621lM72805a.m72809a(interfaceC72489h, executor);
        c24621lM72805a.m72822s(runnableC24617hM72803a);
        if (f87841i) {
            m72791j("Started new load", j14, c24623n);
        }
        return new d(interfaceC72489h, c24621lM72805a);
    }

    public C24620k(InterfaceC29717h interfaceC29717h, InterfaceC29710a.a aVar, ExecutorServiceC31967a executorServiceC31967a, ExecutorServiceC31967a executorServiceC31967a2, ExecutorServiceC31967a executorServiceC31967a3, ExecutorServiceC31967a executorServiceC31967a4, C24627r c24627r, C24624o c24624o, C24610a c24610a, b bVar, a aVar2, C24633x c24633x, boolean z14) {
        this.f87844c = interfaceC29717h;
        c cVar = new c(aVar);
        this.f87847f = cVar;
        C24610a c24610a2 = c24610a == null ? new C24610a(z14) : c24610a;
        this.f87849h = c24610a2;
        c24610a2.m72710f(this);
        this.f87843b = c24624o == null ? new C24624o() : c24624o;
        this.f87842a = c24627r == null ? new C24627r() : c24627r;
        this.f87845d = bVar == null ? new b(executorServiceC31967a, executorServiceC31967a2, executorServiceC31967a3, executorServiceC31967a4, this, this) : bVar;
        this.f87848g = aVar2 == null ? new a(cVar) : aVar2;
        this.f87846e = c24633x == null ? new C24633x() : c24633x;
        interfaceC29717h.mo88601c(this);
    }
}
