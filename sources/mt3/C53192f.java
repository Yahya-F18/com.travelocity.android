package mt3;

import at3.EnumC5404d;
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
import kotlin.C76896e1;
import ws3.AbstractC80857y;
import xs3.C83961b;
import xs3.InterfaceC83962c;

/* compiled from: IoScheduler.java */
/* renamed from: mt3.f */
/* loaded from: classes11.dex */
public final class C53192f extends AbstractC80857y {

    /* renamed from: e */
    public static final ThreadFactoryC53196j f213317e;

    /* renamed from: f */
    public static final ThreadFactoryC53196j f213318f;

    /* renamed from: i */
    public static final c f213321i;

    /* renamed from: j */
    public static boolean f213322j;

    /* renamed from: k */
    public static final a f213323k;

    /* renamed from: c */
    public final ThreadFactory f213324c;

    /* renamed from: d */
    public final AtomicReference<a> f213325d;

    /* renamed from: h */
    public static final TimeUnit f213320h = TimeUnit.SECONDS;

    /* renamed from: g */
    public static final long f213319g = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* compiled from: IoScheduler.java */
    /* renamed from: mt3.f$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final long f213326d;

        /* renamed from: e */
        public final ConcurrentLinkedQueue<c> f213327e;

        /* renamed from: f */
        public final C83961b f213328f;

        /* renamed from: g */
        public final ScheduledExecutorService f213329g;

        /* renamed from: h */
        public final Future<?> f213330h;

        /* renamed from: i */
        public final ThreadFactory f213331i;

        public a(long j14, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j14) : 0L;
            this.f213326d = nanos;
            this.f213327e = new ConcurrentLinkedQueue<>();
            this.f213328f = new C83961b();
            this.f213331i = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, C53192f.f213318f);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.f213329g = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.f213330h = scheduledFutureScheduleWithFixedDelay;
        }

        /* renamed from: a */
        public static void m166897a(ConcurrentLinkedQueue<c> concurrentLinkedQueue, C83961b c83961b) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jM166898c = m166898c();
            Iterator<c> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.m166902j() > jM166898c) {
                    return;
                }
                if (concurrentLinkedQueue.remove(next)) {
                    c83961b.mo25119b(next);
                }
            }
        }

        /* renamed from: c */
        public static long m166898c() {
            return System.nanoTime();
        }

        /* renamed from: b */
        public c m166899b() {
            if (this.f213328f.isDisposed()) {
                return C53192f.f213321i;
            }
            while (!this.f213327e.isEmpty()) {
                c cVarPoll = this.f213327e.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f213331i);
            this.f213328f.mo25118a(cVar);
            return cVar;
        }

        /* renamed from: d */
        public void m166900d(c cVar) {
            cVar.m166903k(m166898c() + this.f213326d);
            this.f213327e.offer(cVar);
        }

        /* renamed from: e */
        public void m166901e() {
            this.f213328f.dispose();
            Future<?> future = this.f213330h;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f213329g;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m166897a(this.f213327e, this.f213328f);
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: mt3.f$b */
    public static final class b extends AbstractC80857y.c implements Runnable {

        /* renamed from: e */
        public final a f213333e;

        /* renamed from: f */
        public final c f213334f;

        /* renamed from: g */
        public final AtomicBoolean f213335g = new AtomicBoolean();

        /* renamed from: d */
        public final C83961b f213332d = new C83961b();

        public b(a aVar) {
            this.f213333e = aVar;
            this.f213334f = aVar.m166899b();
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: c */
        public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
            return this.f213332d.isDisposed() ? EnumC5404d.INSTANCE : this.f213334f.m166904e(runnable, j14, timeUnit, this.f213332d);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f213335g.compareAndSet(false, true)) {
                this.f213332d.dispose();
                if (C53192f.f213322j) {
                    this.f213334f.m166904e(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f213333e.m166900d(this.f213334f);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f213335g.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f213333e.m166900d(this.f213334f);
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: mt3.f$c */
    public static final class c extends C53194h {

        /* renamed from: f */
        public long f213336f;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f213336f = 0L;
        }

        /* renamed from: j */
        public long m166902j() {
            return this.f213336f;
        }

        /* renamed from: k */
        public void m166903k(long j14) {
            this.f213336f = j14;
        }
    }

    static {
        c cVar = new c(new ThreadFactoryC53196j("RxCachedThreadSchedulerShutdown"));
        f213321i = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        ThreadFactoryC53196j threadFactoryC53196j = new ThreadFactoryC53196j("RxCachedThreadScheduler", iMax);
        f213317e = threadFactoryC53196j;
        f213318f = new ThreadFactoryC53196j("RxCachedWorkerPoolEvictor", iMax);
        f213322j = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, threadFactoryC53196j);
        f213323k = aVar;
        aVar.m166901e();
    }

    public C53192f() {
        this(f213317e);
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new b(this.f213325d.get());
    }

    /* renamed from: h */
    public void m166896h() {
        a aVar = new a(f213319g, f213320h, this.f213324c);
        if (C76896e1.m240924a(this.f213325d, f213323k, aVar)) {
            return;
        }
        aVar.m166901e();
    }

    public C53192f(ThreadFactory threadFactory) {
        this.f213324c = threadFactory;
        this.f213325d = new AtomicReference<>(f213323k);
        m166896h();
    }
}
