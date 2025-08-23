package rs3;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37964d;
import ks3.C41705a;
import ks3.InterfaceC41706b;
import ns3.EnumC56003c;
import ts3.C74126a;

/* compiled from: SingleScheduler.java */
/* renamed from: rs3.j */
/* loaded from: classes11.dex */
public final class C65949j extends AbstractC37964d {

    /* renamed from: d */
    public static final ThreadFactoryC65945f f264927d;

    /* renamed from: e */
    public static final ScheduledExecutorService f264928e;

    /* renamed from: b */
    public final ThreadFactory f264929b;

    /* renamed from: c */
    public final AtomicReference<ScheduledExecutorService> f264930c;

    /* compiled from: SingleScheduler.java */
    /* renamed from: rs3.j$a */
    public static final class a extends AbstractC37964d.b {

        /* renamed from: d */
        public final ScheduledExecutorService f264931d;

        /* renamed from: e */
        public final C41705a f264932e = new C41705a();

        /* renamed from: f */
        public volatile boolean f264933f;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f264931d = scheduledExecutorService;
        }

        @Override // js3.AbstractC37964d.b
        /* renamed from: b */
        public InterfaceC41706b mo113799b(Runnable runnable, long j14, TimeUnit timeUnit) {
            if (this.f264933f) {
                return EnumC56003c.INSTANCE;
            }
            RunnableC65947h runnableC65947h = new RunnableC65947h(C74126a.m233716m(runnable), this.f264932e);
            this.f264932e.mo131450c(runnableC65947h);
            try {
                runnableC65947h.m206986a(j14 <= 0 ? this.f264931d.submit((Callable) runnableC65947h) : this.f264931d.schedule((Callable) runnableC65947h, j14, timeUnit));
                return runnableC65947h;
            } catch (RejectedExecutionException e14) {
                dispose();
                C74126a.m233714k(e14);
                return EnumC56003c.INSTANCE;
            }
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            if (this.f264933f) {
                return;
            }
            this.f264933f = true;
            this.f264932e.dispose();
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return this.f264933f;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f264928e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f264927d = new ThreadFactoryC65945f("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public C65949j() {
        this(f264927d);
    }

    /* renamed from: d */
    public static ScheduledExecutorService m206992d(ThreadFactory threadFactory) {
        return C65948i.m206987a(threadFactory);
    }

    @Override // js3.AbstractC37964d
    /* renamed from: a */
    public AbstractC37964d.b mo113795a() {
        return new a(this.f264930c.get());
    }

    @Override // js3.AbstractC37964d
    /* renamed from: c */
    public InterfaceC41706b mo113797c(Runnable runnable, long j14, TimeUnit timeUnit) {
        CallableC65946g callableC65946g = new CallableC65946g(C74126a.m233716m(runnable));
        try {
            callableC65946g.m206969a(j14 <= 0 ? this.f264930c.get().submit(callableC65946g) : this.f264930c.get().schedule(callableC65946g, j14, timeUnit));
            return callableC65946g;
        } catch (RejectedExecutionException e14) {
            C74126a.m233714k(e14);
            return EnumC56003c.INSTANCE;
        }
    }

    public C65949j(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f264930c = atomicReference;
        this.f264929b = threadFactory;
        atomicReference.lazySet(m206992d(threadFactory));
    }
}
