package mt3;

import at3.C5405e;
import at3.EnumC5404d;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import ws3.AbstractC80857y;
import xs3.C83961b;
import xs3.InterfaceC83962c;

/* compiled from: ComputationScheduler.java */
/* renamed from: mt3.b */
/* loaded from: classes11.dex */
public final class C53188b extends AbstractC80857y {

    /* renamed from: e */
    public static final b f213274e;

    /* renamed from: f */
    public static final ThreadFactoryC53196j f213275f;

    /* renamed from: g */
    public static final int f213276g = m166883h(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());

    /* renamed from: h */
    public static final c f213277h;

    /* renamed from: c */
    public final ThreadFactory f213278c;

    /* renamed from: d */
    public final AtomicReference<b> f213279d;

    /* compiled from: ComputationScheduler.java */
    /* renamed from: mt3.b$a */
    public static final class a extends AbstractC80857y.c {

        /* renamed from: d */
        public final C5405e f213280d;

        /* renamed from: e */
        public final C83961b f213281e;

        /* renamed from: f */
        public final C5405e f213282f;

        /* renamed from: g */
        public final c f213283g;

        /* renamed from: h */
        public volatile boolean f213284h;

        public a(c cVar) {
            this.f213283g = cVar;
            C5405e c5405e = new C5405e();
            this.f213280d = c5405e;
            C83961b c83961b = new C83961b();
            this.f213281e = c83961b;
            C5405e c5405e2 = new C5405e();
            this.f213282f = c5405e2;
            c5405e2.mo25118a(c5405e);
            c5405e2.mo25118a(c83961b);
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: b */
        public InterfaceC83962c mo166886b(Runnable runnable) {
            return this.f213284h ? EnumC5404d.INSTANCE : this.f213283g.m166904e(runnable, 0L, TimeUnit.MILLISECONDS, this.f213280d);
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: c */
        public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
            return this.f213284h ? EnumC5404d.INSTANCE : this.f213283g.m166904e(runnable, j14, timeUnit, this.f213281e);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f213284h) {
                return;
            }
            this.f213284h = true;
            this.f213282f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f213284h;
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: mt3.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f213285a;

        /* renamed from: b */
        public final c[] f213286b;

        /* renamed from: c */
        public long f213287c;

        public b(int i14, ThreadFactory threadFactory) {
            this.f213285a = i14;
            this.f213286b = new c[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                this.f213286b[i15] = new c(threadFactory);
            }
        }

        /* renamed from: a */
        public c m166887a() {
            int i14 = this.f213285a;
            if (i14 == 0) {
                return C53188b.f213277h;
            }
            c[] cVarArr = this.f213286b;
            long j14 = this.f213287c;
            this.f213287c = 1 + j14;
            return cVarArr[(int) (j14 % i14)];
        }

        /* renamed from: b */
        public void m166888b() {
            for (c cVar : this.f213286b) {
                cVar.dispose();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: mt3.b$c */
    public static final class c extends C53194h {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new ThreadFactoryC53196j("RxComputationShutdown"));
        f213277h = cVar;
        cVar.dispose();
        ThreadFactoryC53196j threadFactoryC53196j = new ThreadFactoryC53196j("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f213275f = threadFactoryC53196j;
        b bVar = new b(0, threadFactoryC53196j);
        f213274e = bVar;
        bVar.m166888b();
    }

    public C53188b() {
        this(f213275f);
    }

    /* renamed from: h */
    public static int m166883h(int i14, int i15) {
        return (i15 <= 0 || i15 > i14) ? i14 : i15;
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new a(this.f213279d.get().m166887a());
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: f */
    public InterfaceC83962c mo84789f(Runnable runnable, long j14, TimeUnit timeUnit) {
        return this.f213279d.get().m166887a().m166905f(runnable, j14, timeUnit);
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: g */
    public InterfaceC83962c mo166884g(Runnable runnable, long j14, long j15, TimeUnit timeUnit) {
        return this.f213279d.get().m166887a().m166906g(runnable, j14, j15, timeUnit);
    }

    /* renamed from: i */
    public void m166885i() {
        b bVar = new b(f213276g, this.f213278c);
        if (C76896e1.m240924a(this.f213279d, f213274e, bVar)) {
            return;
        }
        bVar.m166888b();
    }

    public C53188b(ThreadFactory threadFactory) {
        this.f213278c = threadFactory;
        this.f213279d = new AtomicReference<>(f213274e);
        m166885i();
    }
}
