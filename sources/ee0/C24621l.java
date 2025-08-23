package ee0;

import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import ce0.InterfaceC8013e;
import com.bumptech.glide.load.engine.GlideException;
import ee0.C24625p;
import ee0.RunnableC24617h;
import he0.ExecutorServiceC31967a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p397l3.InterfaceC42823f;
import te0.InterfaceC72489h;
import xe0.C82581e;
import xe0.C82587k;
import ye0.AbstractC85320c;
import ye0.C85318a;

/* compiled from: EngineJob.java */
/* renamed from: ee0.l */
/* loaded from: classes17.dex */
public class C24621l<R> implements RunnableC24617h.b<R>, C85318a.f {

    /* renamed from: C */
    public static final c f87867C = new c();

    /* renamed from: A */
    public volatile boolean f87868A;

    /* renamed from: B */
    public boolean f87869B;

    /* renamed from: d */
    public final e f87870d;

    /* renamed from: e */
    public final AbstractC85320c f87871e;

    /* renamed from: f */
    public final C24625p.a f87872f;

    /* renamed from: g */
    public final InterfaceC42823f<C24621l<?>> f87873g;

    /* renamed from: h */
    public final c f87874h;

    /* renamed from: i */
    public final InterfaceC24622m f87875i;

    /* renamed from: j */
    public final ExecutorServiceC31967a f87876j;

    /* renamed from: k */
    public final ExecutorServiceC31967a f87877k;

    /* renamed from: l */
    public final ExecutorServiceC31967a f87878l;

    /* renamed from: m */
    public final ExecutorServiceC31967a f87879m;

    /* renamed from: n */
    public final AtomicInteger f87880n;

    /* renamed from: o */
    public InterfaceC8013e f87881o;

    /* renamed from: p */
    public boolean f87882p;

    /* renamed from: q */
    public boolean f87883q;

    /* renamed from: r */
    public boolean f87884r;

    /* renamed from: s */
    public boolean f87885s;

    /* renamed from: t */
    public InterfaceC24630u<?> f87886t;

    /* renamed from: u */
    public EnumC8009a f87887u;

    /* renamed from: v */
    public boolean f87888v;

    /* renamed from: w */
    public GlideException f87889w;

    /* renamed from: x */
    public boolean f87890x;

    /* renamed from: y */
    public C24625p<?> f87891y;

    /* renamed from: z */
    public RunnableC24617h<R> f87892z;

    /* compiled from: EngineJob.java */
    /* renamed from: ee0.l$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final InterfaceC72489h f87893d;

        public a(InterfaceC72489h interfaceC72489h) {
            this.f87893d = interfaceC72489h;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f87893d.mo35461i()) {
                synchronized (C24621l.this) {
                    try {
                        if (C24621l.this.f87870d.m72826i(this.f87893d)) {
                            C24621l.this.m72810c(this.f87893d);
                        }
                        C24621l.this.m72813h();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: ee0.l$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final InterfaceC72489h f87895d;

        public b(InterfaceC72489h interfaceC72489h) {
            this.f87895d = interfaceC72489h;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f87895d.mo35461i()) {
                synchronized (C24621l.this) {
                    try {
                        if (C24621l.this.f87870d.m72826i(this.f87895d)) {
                            C24621l.this.f87891y.m72832c();
                            C24621l.this.m72811f(this.f87895d);
                            C24621l.this.m72821r(this.f87895d);
                        }
                        C24621l.this.m72813h();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: ee0.l$c */
    public static class c {
        /* renamed from: a */
        public <R> C24625p<R> m72823a(InterfaceC24630u<R> interfaceC24630u, boolean z14, InterfaceC8013e interfaceC8013e, C24625p.a aVar) {
            return new C24625p<>(interfaceC24630u, z14, true, interfaceC8013e, aVar);
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: ee0.l$d */
    public static final class d {

        /* renamed from: a */
        public final InterfaceC72489h f87897a;

        /* renamed from: b */
        public final Executor f87898b;

        public d(InterfaceC72489h interfaceC72489h, Executor executor) {
            this.f87897a = interfaceC72489h;
            this.f87898b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f87897a.equals(((d) obj).f87897a);
            }
            return false;
        }

        public int hashCode() {
            return this.f87897a.hashCode();
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: ee0.l$e */
    public static final class e implements Iterable<d> {

        /* renamed from: d */
        public final List<d> f87899d;

        public e() {
            this(new ArrayList(2));
        }

        /* renamed from: k */
        public static d m72824k(InterfaceC72489h interfaceC72489h) {
            return new d(interfaceC72489h, C82581e.m260858a());
        }

        /* renamed from: b */
        public void m72825b(InterfaceC72489h interfaceC72489h, Executor executor) {
            this.f87899d.add(new d(interfaceC72489h, executor));
        }

        public void clear() {
            this.f87899d.clear();
        }

        /* renamed from: i */
        public boolean m72826i(InterfaceC72489h interfaceC72489h) {
            return this.f87899d.contains(m72824k(interfaceC72489h));
        }

        public boolean isEmpty() {
            return this.f87899d.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f87899d.iterator();
        }

        /* renamed from: j */
        public e m72827j() {
            return new e(new ArrayList(this.f87899d));
        }

        /* renamed from: l */
        public void m72828l(InterfaceC72489h interfaceC72489h) {
            this.f87899d.remove(m72824k(interfaceC72489h));
        }

        public int size() {
            return this.f87899d.size();
        }

        public e(List<d> list) {
            this.f87899d = list;
        }
    }

    public C24621l(ExecutorServiceC31967a executorServiceC31967a, ExecutorServiceC31967a executorServiceC31967a2, ExecutorServiceC31967a executorServiceC31967a3, ExecutorServiceC31967a executorServiceC31967a4, InterfaceC24622m interfaceC24622m, C24625p.a aVar, InterfaceC42823f<C24621l<?>> interfaceC42823f) {
        this(executorServiceC31967a, executorServiceC31967a2, executorServiceC31967a3, executorServiceC31967a4, interfaceC24622m, aVar, interfaceC42823f, f87867C);
    }

    /* renamed from: q */
    private synchronized void m72808q() {
        if (this.f87881o == null) {
            throw new IllegalArgumentException();
        }
        this.f87870d.clear();
        this.f87881o = null;
        this.f87891y = null;
        this.f87886t = null;
        this.f87890x = false;
        this.f87868A = false;
        this.f87888v = false;
        this.f87869B = false;
        this.f87892z.m72748F(false);
        this.f87892z = null;
        this.f87889w = null;
        this.f87887u = null;
        this.f87873g.mo135052b(this);
    }

    /* renamed from: a */
    public synchronized void m72809a(InterfaceC72489h interfaceC72489h, Executor executor) {
        try {
            this.f87871e.mo268120c();
            this.f87870d.m72825b(interfaceC72489h, executor);
            if (this.f87888v) {
                m72815k(1);
                executor.execute(new b(interfaceC72489h));
            } else if (this.f87890x) {
                m72815k(1);
                executor.execute(new a(interfaceC72489h));
            } else {
                C82587k.m260873a(!this.f87868A, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // ee0.RunnableC24617h.b
    /* renamed from: b */
    public void mo72770b(GlideException glideException) {
        synchronized (this) {
            this.f87889w = glideException;
        }
        m72818n();
    }

    /* renamed from: c */
    public void m72810c(InterfaceC72489h interfaceC72489h) {
        try {
            interfaceC72489h.mo35454b(this.f87889w);
        } catch (Throwable th4) {
            throw new C24611b(th4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ee0.RunnableC24617h.b
    /* renamed from: d */
    public void mo72771d(InterfaceC24630u<R> interfaceC24630u, EnumC8009a enumC8009a, boolean z14) {
        synchronized (this) {
            this.f87886t = interfaceC24630u;
            this.f87887u = enumC8009a;
            this.f87869B = z14;
        }
        m72819o();
    }

    @Override // ee0.RunnableC24617h.b
    /* renamed from: e */
    public void mo72772e(RunnableC24617h<?> runnableC24617h) {
        m72814j().execute(runnableC24617h);
    }

    /* renamed from: f */
    public void m72811f(InterfaceC72489h interfaceC72489h) {
        try {
            interfaceC72489h.mo35456d(this.f87891y, this.f87887u, this.f87869B);
        } catch (Throwable th4) {
            throw new C24611b(th4);
        }
    }

    /* renamed from: g */
    public void m72812g() {
        if (m72817m()) {
            return;
        }
        this.f87868A = true;
        this.f87892z.m72757l();
        this.f87875i.mo72795d(this, this.f87881o);
    }

    /* renamed from: h */
    public void m72813h() {
        C24625p<?> c24625p;
        synchronized (this) {
            try {
                this.f87871e.mo268120c();
                C82587k.m260873a(m72817m(), "Not yet complete!");
                int iDecrementAndGet = this.f87880n.decrementAndGet();
                C82587k.m260873a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c24625p = this.f87891y;
                    m72808q();
                } else {
                    c24625p = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (c24625p != null) {
            c24625p.m72835f();
        }
    }

    @Override // ye0.C85318a.f
    @NonNull
    /* renamed from: i */
    public AbstractC85320c mo72756i() {
        return this.f87871e;
    }

    /* renamed from: j */
    public final ExecutorServiceC31967a m72814j() {
        return this.f87883q ? this.f87878l : this.f87884r ? this.f87879m : this.f87877k;
    }

    /* renamed from: k */
    public synchronized void m72815k(int i14) {
        C24625p<?> c24625p;
        C82587k.m260873a(m72817m(), "Not yet complete!");
        if (this.f87880n.getAndAdd(i14) == 0 && (c24625p = this.f87891y) != null) {
            c24625p.m72832c();
        }
    }

    /* renamed from: l */
    public synchronized C24621l<R> m72816l(InterfaceC8013e interfaceC8013e, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.f87881o = interfaceC8013e;
        this.f87882p = z14;
        this.f87883q = z15;
        this.f87884r = z16;
        this.f87885s = z17;
        return this;
    }

    /* renamed from: m */
    public final boolean m72817m() {
        return this.f87890x || this.f87888v || this.f87868A;
    }

    /* renamed from: n */
    public void m72818n() {
        synchronized (this) {
            try {
                this.f87871e.mo268120c();
                if (this.f87868A) {
                    m72808q();
                    return;
                }
                if (this.f87870d.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f87890x) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f87890x = true;
                InterfaceC8013e interfaceC8013e = this.f87881o;
                e eVarM72827j = this.f87870d.m72827j();
                m72815k(eVarM72827j.size() + 1);
                this.f87875i.mo72793b(this, interfaceC8013e, null);
                Iterator<d> it = eVarM72827j.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f87898b.execute(new a(next.f87897a));
                }
                m72813h();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: o */
    public void m72819o() {
        synchronized (this) {
            try {
                this.f87871e.mo268120c();
                if (this.f87868A) {
                    this.f87886t.mo72830a();
                    m72808q();
                    return;
                }
                if (this.f87870d.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f87888v) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f87891y = this.f87874h.m72823a(this.f87886t, this.f87882p, this.f87881o, this.f87872f);
                this.f87888v = true;
                e eVarM72827j = this.f87870d.m72827j();
                m72815k(eVarM72827j.size() + 1);
                this.f87875i.mo72793b(this, this.f87881o, this.f87891y);
                Iterator<d> it = eVarM72827j.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f87898b.execute(new b(next.f87897a));
                }
                m72813h();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: p */
    public boolean m72820p() {
        return this.f87885s;
    }

    /* renamed from: r */
    public synchronized void m72821r(InterfaceC72489h interfaceC72489h) {
        try {
            this.f87871e.mo268120c();
            this.f87870d.m72828l(interfaceC72489h);
            if (this.f87870d.isEmpty()) {
                m72812g();
                if (this.f87888v || this.f87890x) {
                    if (this.f87880n.get() == 0) {
                        m72808q();
                    }
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: s */
    public synchronized void m72822s(RunnableC24617h<R> runnableC24617h) {
        try {
            this.f87892z = runnableC24617h;
            (runnableC24617h.m72755M() ? this.f87876j : m72814j()).execute(runnableC24617h);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public C24621l(ExecutorServiceC31967a executorServiceC31967a, ExecutorServiceC31967a executorServiceC31967a2, ExecutorServiceC31967a executorServiceC31967a3, ExecutorServiceC31967a executorServiceC31967a4, InterfaceC24622m interfaceC24622m, C24625p.a aVar, InterfaceC42823f<C24621l<?>> interfaceC42823f, c cVar) {
        this.f87870d = new e();
        this.f87871e = AbstractC85320c.m268118a();
        this.f87880n = new AtomicInteger();
        this.f87876j = executorServiceC31967a;
        this.f87877k = executorServiceC31967a2;
        this.f87878l = executorServiceC31967a3;
        this.f87879m = executorServiceC31967a4;
        this.f87875i = interfaceC24622m;
        this.f87872f = aVar;
        this.f87873g = interfaceC42823f;
        this.f87874h = cVar;
    }
}
