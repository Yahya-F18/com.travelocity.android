package rs3;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37964d;
import kotlin.C76896e1;
import ks3.C41705a;
import ks3.InterfaceC41706b;
import ns3.EnumC56003c;

/* compiled from: IoScheduler.java */
/* renamed from: rs3.c */
/* loaded from: classes11.dex */
public final class C65942c extends AbstractC37964d {

    /* renamed from: d */
    public static final ThreadFactoryC65945f f264890d;

    /* renamed from: e */
    public static final ThreadFactoryC65945f f264891e;

    /* renamed from: h */
    public static final c f264894h;

    /* renamed from: i */
    public static final a f264895i;

    /* renamed from: b */
    public final ThreadFactory f264896b;

    /* renamed from: c */
    public final AtomicReference<a> f264897c;

    /* renamed from: g */
    public static final TimeUnit f264893g = TimeUnit.SECONDS;

    /* renamed from: f */
    public static final long f264892f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* compiled from: IoScheduler.java */
    /* renamed from: rs3.c$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final long f264898d;

        /* renamed from: e */
        public final ConcurrentLinkedQueue<c> f264899e;

        /* renamed from: f */
        public final C41705a f264900f;

        /* renamed from: g */
        public final ScheduledExecutorService f264901g;

        /* renamed from: h */
        public final Future<?> f264902h;

        /* renamed from: i */
        public final ThreadFactory f264903i;

        public a(long j14, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j14) : 0L;
            this.f264898d = nanos;
            this.f264899e = new ConcurrentLinkedQueue<>();
            this.f264900f = new C41705a();
            this.f264903i = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, C65942c.f264891e);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.f264901g = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.f264902h = scheduledFutureScheduleWithFixedDelay;
        }

        /* renamed from: a */
        public void m206975a() {
            if (this.f264899e.isEmpty()) {
                return;
            }
            long jM206977c = m206977c();
            Iterator<c> it = this.f264899e.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.m206980f() > jM206977c) {
                    return;
                }
                if (this.f264899e.remove(next)) {
                    this.f264900f.mo131448a(next);
                }
            }
        }

        /* renamed from: b */
        public c m206976b() {
            if (this.f264900f.isDisposed()) {
                return C65942c.f264894h;
            }
            while (!this.f264899e.isEmpty()) {
                c cVarPoll = this.f264899e.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f264903i);
            this.f264900f.mo131450c(cVar);
            return cVar;
        }

        /* renamed from: c */
        public long m206977c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        public void m206978d(c cVar) {
            cVar.m206981g(m206977c() + this.f264898d);
            this.f264899e.offer(cVar);
        }

        /* renamed from: e */
        public void m206979e() {
            this.f264900f.dispose();
            Future<?> future = this.f264902h;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f264901g;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m206975a();
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: rs3.c$b */
    public static final class b extends AbstractC37964d.b {

        /* renamed from: e */
        public final a f264905e;

        /* renamed from: f */
        public final c f264906f;

        /* renamed from: g */
        public final AtomicBoolean f264907g = new AtomicBoolean();

        /* renamed from: d */
        public final C41705a f264904d = new C41705a();

        public b(a aVar) {
            this.f264905e = aVar;
            this.f264906f = aVar.m206976b();
        }

        @Override // js3.AbstractC37964d.b
        /* renamed from: b */
        public InterfaceC41706b mo113799b(Runnable runnable, long j14, TimeUnit timeUnit) {
            return this.f264904d.isDisposed() ? EnumC56003c.INSTANCE : this.f264906f.m206982c(runnable, j14, timeUnit, this.f264904d);
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            if (this.f264907g.compareAndSet(false, true)) {
                this.f264904d.dispose();
                this.f264905e.m206978d(this.f264906f);
            }
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return this.f264907g.get();
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: rs3.c$c */
    public static final class c extends C65944e {

        /* renamed from: f */
        public long f264908f;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f264908f = 0L;
        }

        /* renamed from: f */
        public long m206980f() {
            return this.f264908f;
        }

        /* renamed from: g */
        public void m206981g(long j14) {
            this.f264908f = j14;
        }
    }

    static {
        c cVar = new c(new ThreadFactoryC65945f("RxCachedThreadSchedulerShutdown"));
        f264894h = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        ThreadFactoryC65945f threadFactoryC65945f = new ThreadFactoryC65945f("RxCachedThreadScheduler", iMax);
        f264890d = threadFactoryC65945f;
        f264891e = new ThreadFactoryC65945f("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, threadFactoryC65945f);
        f264895i = aVar;
        aVar.m206979e();
    }

    public C65942c() {
        this(f264890d);
    }

    @Override // js3.AbstractC37964d
    /* renamed from: a */
    public AbstractC37964d.b mo113795a() {
        return new b(this.f264897c.get());
    }

    /* renamed from: d */
    public void m206974d() {
        a aVar = new a(f264892f, f264893g, this.f264896b);
        if (C76896e1.m240924a(this.f264897c, f264895i, aVar)) {
            return;
        }
        aVar.m206979e();
    }

    public C65942c(ThreadFactory threadFactory) {
        this.f264896b = threadFactory;
        this.f264897c = new AtomicReference<>(f264895i);
        m206974d();
    }
}
