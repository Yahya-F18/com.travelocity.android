package mt3;

import at3.EnumC5404d;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.AbstractC80857y;
import xs3.C83961b;
import xs3.InterfaceC83962c;

/* compiled from: SingleScheduler.java */
/* renamed from: mt3.o */
/* loaded from: classes11.dex */
public final class C53201o extends AbstractC80857y {

    /* renamed from: e */
    public static final ThreadFactoryC53196j f213350e;

    /* renamed from: f */
    public static final ScheduledExecutorService f213351f;

    /* renamed from: c */
    public final ThreadFactory f213352c;

    /* renamed from: d */
    public final AtomicReference<ScheduledExecutorService> f213353d;

    /* compiled from: SingleScheduler.java */
    /* renamed from: mt3.o$a */
    public static final class a extends AbstractC80857y.c {

        /* renamed from: d */
        public final ScheduledExecutorService f213354d;

        /* renamed from: e */
        public final C83961b f213355e = new C83961b();

        /* renamed from: f */
        public volatile boolean f213356f;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f213354d = scheduledExecutorService;
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: c */
        public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
            if (this.f213356f) {
                return EnumC5404d.INSTANCE;
            }
            RunnableC53199m runnableC53199m = new RunnableC53199m(C74134a.m233757v(runnable), this.f213355e);
            this.f213355e.mo25118a(runnableC53199m);
            try {
                runnableC53199m.m166909a(j14 <= 0 ? this.f213354d.submit((Callable) runnableC53199m) : this.f213354d.schedule((Callable) runnableC53199m, j14, timeUnit));
                return runnableC53199m;
            } catch (RejectedExecutionException e14) {
                dispose();
                C74134a.m233755t(e14);
                return EnumC5404d.INSTANCE;
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f213356f) {
                return;
            }
            this.f213356f = true;
            this.f213355e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f213356f;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f213351f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f213350e = new ThreadFactoryC53196j("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public C53201o() {
        this(f213350e);
    }

    /* renamed from: h */
    public static ScheduledExecutorService m166913h(ThreadFactory threadFactory) {
        return C53200n.m166910a(threadFactory);
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new a(this.f213353d.get());
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: f */
    public InterfaceC83962c mo84789f(Runnable runnable, long j14, TimeUnit timeUnit) {
        CallableC53198l callableC53198l = new CallableC53198l(C74134a.m233757v(runnable), true);
        try {
            callableC53198l.m166882b(j14 <= 0 ? this.f213353d.get().submit(callableC53198l) : this.f213353d.get().schedule(callableC53198l, j14, timeUnit));
            return callableC53198l;
        } catch (RejectedExecutionException e14) {
            C74134a.m233755t(e14);
            return EnumC5404d.INSTANCE;
        }
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: g */
    public InterfaceC83962c mo166884g(Runnable runnable, long j14, long j15, TimeUnit timeUnit) {
        Runnable runnableM233757v = C74134a.m233757v(runnable);
        if (j15 > 0) {
            RunnableC53197k runnableC53197k = new RunnableC53197k(runnableM233757v, true);
            try {
                runnableC53197k.m166882b(this.f213353d.get().scheduleAtFixedRate(runnableC53197k, j14, j15, timeUnit));
                return runnableC53197k;
            } catch (RejectedExecutionException e14) {
                C74134a.m233755t(e14);
                return EnumC5404d.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.f213353d.get();
        CallableC53191e callableC53191e = new CallableC53191e(runnableM233757v, scheduledExecutorService);
        try {
            callableC53191e.m166894b(j14 <= 0 ? scheduledExecutorService.submit(callableC53191e) : scheduledExecutorService.schedule(callableC53191e, j14, timeUnit));
            return callableC53191e;
        } catch (RejectedExecutionException e15) {
            C74134a.m233755t(e15);
            return EnumC5404d.INSTANCE;
        }
    }

    public C53201o(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f213353d = atomicReference;
        this.f213352c = threadFactory;
        atomicReference.lazySet(m166913h(threadFactory));
    }
}
