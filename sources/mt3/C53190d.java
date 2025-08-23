package mt3;

import at3.C5406f;
import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import lt3.C45310a;
import tt3.C74134a;
import ut3.C76443a;
import ws3.AbstractC80857y;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xs3.InterfaceC83963d;

/* compiled from: ExecutorScheduler.java */
/* renamed from: mt3.d */
/* loaded from: classes11.dex */
public final class C53190d extends AbstractC80857y {

    /* renamed from: c */
    public final boolean f213289c;

    /* renamed from: d */
    public final boolean f213290d;

    /* renamed from: e */
    public final Executor f213291e;

    /* compiled from: ExecutorScheduler.java */
    /* renamed from: mt3.d$a */
    public final class a implements Runnable {

        /* renamed from: d */
        public final b f213292d;

        public a(b bVar) {
            this.f213292d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f213292d;
            bVar.f213295e.m25122a(C53190d.this.mo166889e(bVar));
        }
    }

    /* compiled from: ExecutorScheduler.java */
    /* renamed from: mt3.d$b */
    public static final class b extends AtomicReference<Runnable> implements Runnable, InterfaceC83962c {
        private static final long serialVersionUID = -4101336210206799084L;

        /* renamed from: d */
        public final C5406f f213294d;

        /* renamed from: e */
        public final C5406f f213295e;

        public b(Runnable runnable) {
            super(runnable);
            this.f213294d = new C5406f();
            this.f213295e = new C5406f();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (getAndSet(null) != null) {
                this.f213294d.dispose();
                this.f213295e.dispose();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        C5406f c5406f = this.f213294d;
                        EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
                        c5406f.lazySet(enumC5403c);
                        this.f213295e.lazySet(enumC5403c);
                    } catch (Throwable th4) {
                        lazySet(null);
                        this.f213294d.lazySet(EnumC5403c.DISPOSED);
                        this.f213295e.lazySet(EnumC5403c.DISPOSED);
                        throw th4;
                    }
                } catch (Throwable th5) {
                    C74134a.m233755t(th5);
                    throw th5;
                }
            }
        }
    }

    /* compiled from: ExecutorScheduler.java */
    /* renamed from: mt3.d$c */
    public static final class c extends AbstractC80857y.c implements Runnable {

        /* renamed from: d */
        public final boolean f213296d;

        /* renamed from: e */
        public final boolean f213297e;

        /* renamed from: f */
        public final Executor f213298f;

        /* renamed from: h */
        public volatile boolean f213300h;

        /* renamed from: i */
        public final AtomicInteger f213301i = new AtomicInteger();

        /* renamed from: j */
        public final C83961b f213302j = new C83961b();

        /* renamed from: g */
        public final C45310a<Runnable> f213299g = new C45310a<>();

        /* compiled from: ExecutorScheduler.java */
        /* renamed from: mt3.d$c$a */
        public static final class a extends AtomicBoolean implements Runnable, InterfaceC83962c {
            private static final long serialVersionUID = -2421395018820541164L;

            /* renamed from: d */
            public final Runnable f213303d;

            public a(Runnable runnable) {
                this.f213303d = runnable;
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                lazySet(true);
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f213303d.run();
                } finally {
                }
            }
        }

        /* compiled from: ExecutorScheduler.java */
        /* renamed from: mt3.d$c$b */
        public static final class b extends AtomicInteger implements Runnable, InterfaceC83962c {
            private static final long serialVersionUID = -3603436687413320876L;

            /* renamed from: d */
            public final Runnable f213304d;

            /* renamed from: e */
            public final InterfaceC83963d f213305e;

            /* renamed from: f */
            public volatile Thread f213306f;

            public b(Runnable runnable, InterfaceC83963d interfaceC83963d) {
                this.f213304d = runnable;
                this.f213305e = interfaceC83963d;
            }

            /* renamed from: a */
            public void m166892a() {
                InterfaceC83963d interfaceC83963d = this.f213305e;
                if (interfaceC83963d != null) {
                    interfaceC83963d.mo25120c(this);
                }
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                while (true) {
                    int i14 = get();
                    if (i14 >= 2) {
                        return;
                    }
                    if (i14 == 0) {
                        if (compareAndSet(0, 4)) {
                            m166892a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.f213306f;
                        if (thread != null) {
                            thread.interrupt();
                            this.f213306f = null;
                        }
                        set(4);
                        m166892a();
                        return;
                    }
                }
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.f213306f = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.f213306f = null;
                        return;
                    }
                    try {
                        this.f213304d.run();
                        this.f213306f = null;
                        if (compareAndSet(1, 2)) {
                            m166892a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th4) {
                        try {
                            C74134a.m233755t(th4);
                            throw th4;
                        } catch (Throwable th5) {
                            this.f213306f = null;
                            if (compareAndSet(1, 2)) {
                                m166892a();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th5;
                        }
                    }
                }
            }
        }

        /* compiled from: ExecutorScheduler.java */
        /* renamed from: mt3.d$c$c, reason: collision with other inner class name */
        public final class RunnableC89983c implements Runnable {

            /* renamed from: d */
            public final C5406f f213307d;

            /* renamed from: e */
            public final Runnable f213308e;

            public RunnableC89983c(C5406f c5406f, Runnable runnable) {
                this.f213307d = c5406f;
                this.f213308e = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f213307d.m25122a(c.this.mo166886b(this.f213308e));
            }
        }

        public c(Executor executor, boolean z14, boolean z15) {
            this.f213298f = executor;
            this.f213296d = z14;
            this.f213297e = z15;
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: b */
        public InterfaceC83962c mo166886b(Runnable runnable) {
            InterfaceC83962c aVar;
            if (this.f213300h) {
                return EnumC5404d.INSTANCE;
            }
            Runnable runnableM233757v = C74134a.m233757v(runnable);
            if (this.f213296d) {
                aVar = new b(runnableM233757v, this.f213302j);
                this.f213302j.mo25118a(aVar);
            } else {
                aVar = new a(runnableM233757v);
            }
            this.f213299g.offer(aVar);
            if (this.f213301i.getAndIncrement() != 0) {
                return aVar;
            }
            try {
                this.f213298f.execute(this);
                return aVar;
            } catch (RejectedExecutionException e14) {
                this.f213300h = true;
                this.f213299g.clear();
                C74134a.m233755t(e14);
                return EnumC5404d.INSTANCE;
            }
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: c */
        public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
            if (j14 <= 0) {
                return mo166886b(runnable);
            }
            if (this.f213300h) {
                return EnumC5404d.INSTANCE;
            }
            C5406f c5406f = new C5406f();
            C5406f c5406f2 = new C5406f(c5406f);
            RunnableC53199m runnableC53199m = new RunnableC53199m(new RunnableC89983c(c5406f2, C74134a.m233757v(runnable)), this.f213302j);
            this.f213302j.mo25118a(runnableC53199m);
            Executor executor = this.f213298f;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    runnableC53199m.m166909a(((ScheduledExecutorService) executor).schedule((Callable) runnableC53199m, j14, timeUnit));
                } catch (RejectedExecutionException e14) {
                    this.f213300h = true;
                    C74134a.m233755t(e14);
                    return EnumC5404d.INSTANCE;
                }
            } else {
                runnableC53199m.m166909a(new FutureC53189c(d.f213310a.mo84789f(runnableC53199m, j14, timeUnit)));
            }
            c5406f.m25122a(runnableC53199m);
            return c5406f2;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f213300h) {
                return;
            }
            this.f213300h = true;
            this.f213302j.dispose();
            if (this.f213301i.getAndIncrement() == 0) {
                this.f213299g.clear();
            }
        }

        /* renamed from: e */
        public void m166890e() {
            C45310a<Runnable> c45310a = this.f213299g;
            int iAddAndGet = 1;
            while (!this.f213300h) {
                do {
                    Runnable runnablePoll = c45310a.poll();
                    if (runnablePoll != null) {
                        runnablePoll.run();
                    } else if (this.f213300h) {
                        c45310a.clear();
                        return;
                    } else {
                        iAddAndGet = this.f213301i.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.f213300h);
                c45310a.clear();
                return;
            }
            c45310a.clear();
        }

        /* renamed from: f */
        public void m166891f() {
            C45310a<Runnable> c45310a = this.f213299g;
            if (this.f213300h) {
                c45310a.clear();
                return;
            }
            c45310a.poll().run();
            if (this.f213300h) {
                c45310a.clear();
            } else if (this.f213301i.decrementAndGet() != 0) {
                this.f213298f.execute(this);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f213300h;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f213297e) {
                m166891f();
            } else {
                m166890e();
            }
        }
    }

    /* compiled from: ExecutorScheduler.java */
    /* renamed from: mt3.d$d */
    public static final class d {

        /* renamed from: a */
        public static final AbstractC80857y f213310a = C76443a.m239501e();
    }

    public C53190d(Executor executor, boolean z14, boolean z15) {
        this.f213291e = executor;
        this.f213289c = z14;
        this.f213290d = z15;
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new c(this.f213291e, this.f213289c, this.f213290d);
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: e */
    public InterfaceC83962c mo166889e(Runnable runnable) {
        Runnable runnableM233757v = C74134a.m233757v(runnable);
        try {
            if (this.f213291e instanceof ExecutorService) {
                CallableC53198l callableC53198l = new CallableC53198l(runnableM233757v, this.f213289c);
                callableC53198l.m166882b(((ExecutorService) this.f213291e).submit(callableC53198l));
                return callableC53198l;
            }
            if (this.f213289c) {
                c.b bVar = new c.b(runnableM233757v, null);
                this.f213291e.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableM233757v);
            this.f213291e.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e14) {
            C74134a.m233755t(e14);
            return EnumC5404d.INSTANCE;
        }
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: f */
    public InterfaceC83962c mo84789f(Runnable runnable, long j14, TimeUnit timeUnit) {
        Runnable runnableM233757v = C74134a.m233757v(runnable);
        if (!(this.f213291e instanceof ScheduledExecutorService)) {
            b bVar = new b(runnableM233757v);
            bVar.f213294d.m25122a(d.f213310a.mo84789f(new a(bVar), j14, timeUnit));
            return bVar;
        }
        try {
            CallableC53198l callableC53198l = new CallableC53198l(runnableM233757v, this.f213289c);
            callableC53198l.m166882b(((ScheduledExecutorService) this.f213291e).schedule(callableC53198l, j14, timeUnit));
            return callableC53198l;
        } catch (RejectedExecutionException e14) {
            C74134a.m233755t(e14);
            return EnumC5404d.INSTANCE;
        }
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: g */
    public InterfaceC83962c mo166884g(Runnable runnable, long j14, long j15, TimeUnit timeUnit) {
        if (!(this.f213291e instanceof ScheduledExecutorService)) {
            return super.mo166884g(runnable, j14, j15, timeUnit);
        }
        try {
            RunnableC53197k runnableC53197k = new RunnableC53197k(C74134a.m233757v(runnable), this.f213289c);
            runnableC53197k.m166882b(((ScheduledExecutorService) this.f213291e).scheduleAtFixedRate(runnableC53197k, j14, j15, timeUnit));
            return runnableC53197k;
        } catch (RejectedExecutionException e14) {
            C74134a.m233755t(e14);
            return EnumC5404d.INSTANCE;
        }
    }
}
