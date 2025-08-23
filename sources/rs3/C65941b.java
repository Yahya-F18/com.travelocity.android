package rs3;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37964d;
import kotlin.C76896e1;
import ks3.C41705a;
import ks3.InterfaceC41706b;
import ns3.C56004d;
import ns3.EnumC56003c;

/* compiled from: ComputationScheduler.java */
/* renamed from: rs3.b */
/* loaded from: classes11.dex */
public final class C65941b extends AbstractC37964d {

    /* renamed from: d */
    public static final b f264876d;

    /* renamed from: e */
    public static final ThreadFactoryC65945f f264877e;

    /* renamed from: f */
    public static final int f264878f = m206970d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* renamed from: g */
    public static final c f264879g;

    /* renamed from: b */
    public final ThreadFactory f264880b;

    /* renamed from: c */
    public final AtomicReference<b> f264881c;

    /* compiled from: ComputationScheduler.java */
    /* renamed from: rs3.b$a */
    public static final class a extends AbstractC37964d.b {

        /* renamed from: d */
        public final C56004d f264882d;

        /* renamed from: e */
        public final C41705a f264883e;

        /* renamed from: f */
        public final C56004d f264884f;

        /* renamed from: g */
        public final c f264885g;

        /* renamed from: h */
        public volatile boolean f264886h;

        public a(c cVar) {
            this.f264885g = cVar;
            C56004d c56004d = new C56004d();
            this.f264882d = c56004d;
            C41705a c41705a = new C41705a();
            this.f264883e = c41705a;
            C56004d c56004d2 = new C56004d();
            this.f264884f = c56004d2;
            c56004d2.mo131450c(c56004d);
            c56004d2.mo131450c(c41705a);
        }

        @Override // js3.AbstractC37964d.b
        /* renamed from: b */
        public InterfaceC41706b mo113799b(Runnable runnable, long j14, TimeUnit timeUnit) {
            return this.f264886h ? EnumC56003c.INSTANCE : this.f264885g.m206982c(runnable, j14, timeUnit, this.f264883e);
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            if (this.f264886h) {
                return;
            }
            this.f264886h = true;
            this.f264884f.dispose();
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return this.f264886h;
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: rs3.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f264887a;

        /* renamed from: b */
        public final c[] f264888b;

        /* renamed from: c */
        public long f264889c;

        public b(int i14, ThreadFactory threadFactory) {
            this.f264887a = i14;
            this.f264888b = new c[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                this.f264888b[i15] = new c(threadFactory);
            }
        }

        /* renamed from: a */
        public c m206972a() {
            int i14 = this.f264887a;
            if (i14 == 0) {
                return C65941b.f264879g;
            }
            c[] cVarArr = this.f264888b;
            long j14 = this.f264889c;
            this.f264889c = 1 + j14;
            return cVarArr[(int) (j14 % i14)];
        }

        /* renamed from: b */
        public void m206973b() {
            for (c cVar : this.f264888b) {
                cVar.dispose();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: rs3.b$c */
    public static final class c extends C65944e {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new ThreadFactoryC65945f("RxComputationShutdown"));
        f264879g = cVar;
        cVar.dispose();
        ThreadFactoryC65945f threadFactoryC65945f = new ThreadFactoryC65945f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f264877e = threadFactoryC65945f;
        b bVar = new b(0, threadFactoryC65945f);
        f264876d = bVar;
        bVar.m206973b();
    }

    public C65941b() {
        this(f264877e);
    }

    /* renamed from: d */
    public static int m206970d(int i14, int i15) {
        return (i15 <= 0 || i15 > i14) ? i14 : i15;
    }

    @Override // js3.AbstractC37964d
    /* renamed from: a */
    public AbstractC37964d.b mo113795a() {
        return new a(this.f264881c.get().m206972a());
    }

    @Override // js3.AbstractC37964d
    /* renamed from: c */
    public InterfaceC41706b mo113797c(Runnable runnable, long j14, TimeUnit timeUnit) {
        return this.f264881c.get().m206972a().m206983d(runnable, j14, timeUnit);
    }

    /* renamed from: e */
    public void m206971e() {
        b bVar = new b(f264878f, this.f264880b);
        if (C76896e1.m240924a(this.f264881c, f264876d, bVar)) {
            return;
        }
        bVar.m206973b();
    }

    public C65941b(ThreadFactory threadFactory) {
        this.f264880b = threadFactory;
        this.f264881c = new AtomicReference<>(f264876d);
        m206971e();
    }
}
