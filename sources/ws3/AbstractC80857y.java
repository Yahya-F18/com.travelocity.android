package ws3;

import at3.C5406f;
import at3.EnumC5404d;
import com.expedia.creditcard.utils.CreditCardTimerFormatter;
import java.util.concurrent.TimeUnit;
import mt3.C53194h;
import tt3.C74134a;
import xs3.InterfaceC83962c;

/* compiled from: Scheduler.java */
/* renamed from: ws3.y */
/* loaded from: classes11.dex */
public abstract class AbstractC80857y {

    /* renamed from: a */
    public static boolean f334019a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* renamed from: b */
    public static final long f334020b = m255827a(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", CreditCardTimerFormatter.MINUTES_KEY));

    /* compiled from: Scheduler.java */
    /* renamed from: ws3.y$a */
    public static final class a implements InterfaceC83962c, Runnable {

        /* renamed from: d */
        public final Runnable f334021d;

        /* renamed from: e */
        public final c f334022e;

        /* renamed from: f */
        public Thread f334023f;

        public a(Runnable runnable, c cVar) {
            this.f334021d = runnable;
            this.f334022e = cVar;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f334023f == Thread.currentThread()) {
                c cVar = this.f334022e;
                if (cVar instanceof C53194h) {
                    ((C53194h) cVar).m166907h();
                    return;
                }
            }
            this.f334022e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f334022e.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f334023f = Thread.currentThread();
            try {
                this.f334021d.run();
            } finally {
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* renamed from: ws3.y$b */
    public static final class b implements InterfaceC83962c, Runnable {

        /* renamed from: d */
        public final Runnable f334024d;

        /* renamed from: e */
        public final c f334025e;

        /* renamed from: f */
        public volatile boolean f334026f;

        public b(Runnable runnable, c cVar) {
            this.f334024d = runnable;
            this.f334025e = cVar;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f334026f = true;
            this.f334025e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f334026f;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f334026f) {
                return;
            }
            try {
                this.f334024d.run();
            } catch (Throwable th4) {
                dispose();
                C74134a.m233755t(th4);
                throw th4;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* renamed from: ws3.y$c */
    public static abstract class c implements InterfaceC83962c {

        /* compiled from: Scheduler.java */
        /* renamed from: ws3.y$c$a */
        public final class a implements Runnable {

            /* renamed from: d */
            public final Runnable f334027d;

            /* renamed from: e */
            public final C5406f f334028e;

            /* renamed from: f */
            public final long f334029f;

            /* renamed from: g */
            public long f334030g;

            /* renamed from: h */
            public long f334031h;

            /* renamed from: i */
            public long f334032i;

            public a(long j14, Runnable runnable, long j15, C5406f c5406f, long j16) {
                this.f334027d = runnable;
                this.f334028e = c5406f;
                this.f334029f = j16;
                this.f334031h = j15;
                this.f334032i = j14;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r12 = this;
                    java.lang.Runnable r0 = r12.f334027d
                    r0.run()
                    at3.f r0 = r12.f334028e
                    boolean r0 = r0.isDisposed()
                    if (r0 != 0) goto L51
                    ws3.y$c r0 = ws3.AbstractC80857y.c.this
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    long r2 = r0.m255830a(r1)
                    long r4 = ws3.AbstractC80857y.f334020b
                    long r6 = r2 + r4
                    long r8 = r12.f334031h
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    r6 = 1
                    if (r0 < 0) goto L34
                    long r10 = r12.f334029f
                    long r8 = r8 + r10
                    long r8 = r8 + r4
                    int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                    if (r0 < 0) goto L2a
                    goto L34
                L2a:
                    long r4 = r12.f334032i
                    long r8 = r12.f334030g
                    long r8 = r8 + r6
                    r12.f334030g = r8
                    long r8 = r8 * r10
                    long r4 = r4 + r8
                    goto L43
                L34:
                    long r4 = r12.f334029f
                    long r8 = r2 + r4
                    long r10 = r12.f334030g
                    long r10 = r10 + r6
                    r12.f334030g = r10
                    long r4 = r4 * r10
                    long r4 = r8 - r4
                    r12.f334032i = r4
                    r4 = r8
                L43:
                    r12.f334031h = r2
                    long r4 = r4 - r2
                    at3.f r0 = r12.f334028e
                    ws3.y$c r2 = ws3.AbstractC80857y.c.this
                    xs3.c r12 = r2.mo84793c(r12, r4, r1)
                    r0.m25122a(r12)
                L51:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: ws3.AbstractC80857y.c.a.run():void");
            }
        }

        /* renamed from: a */
        public long m255830a(TimeUnit timeUnit) {
            return AbstractC80857y.m255828b(timeUnit);
        }

        /* renamed from: b */
        public InterfaceC83962c mo166886b(Runnable runnable) {
            return mo84793c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* renamed from: c */
        public abstract InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit);

        /* renamed from: d */
        public InterfaceC83962c m255831d(Runnable runnable, long j14, long j15, TimeUnit timeUnit) {
            C5406f c5406f = new C5406f();
            C5406f c5406f2 = new C5406f(c5406f);
            Runnable runnableM233757v = C74134a.m233757v(runnable);
            long nanos = timeUnit.toNanos(j15);
            long jM255830a = m255830a(TimeUnit.NANOSECONDS);
            InterfaceC83962c interfaceC83962cMo84793c = mo84793c(new a(jM255830a + timeUnit.toNanos(j14), runnableM233757v, jM255830a, c5406f2, nanos), j14, timeUnit);
            if (interfaceC83962cMo84793c == EnumC5404d.INSTANCE) {
                return interfaceC83962cMo84793c;
            }
            c5406f.m25122a(interfaceC83962cMo84793c);
            return c5406f2;
        }
    }

    /* renamed from: a */
    public static long m255827a(long j14, String str) {
        return CreditCardTimerFormatter.SECONDS_KEY.equalsIgnoreCase(str) ? TimeUnit.SECONDS.toNanos(j14) : "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j14) : TimeUnit.MINUTES.toNanos(j14);
    }

    /* renamed from: b */
    public static long m255828b(TimeUnit timeUnit) {
        return !f334019a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    /* renamed from: c */
    public abstract c mo84788c();

    /* renamed from: d */
    public long m255829d(TimeUnit timeUnit) {
        return m255828b(timeUnit);
    }

    /* renamed from: e */
    public InterfaceC83962c mo166889e(Runnable runnable) {
        return mo84789f(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: f */
    public InterfaceC83962c mo84789f(Runnable runnable, long j14, TimeUnit timeUnit) {
        c cVarMo84788c = mo84788c();
        a aVar = new a(C74134a.m233757v(runnable), cVarMo84788c);
        cVarMo84788c.mo84793c(aVar, j14, timeUnit);
        return aVar;
    }

    /* renamed from: g */
    public InterfaceC83962c mo166884g(Runnable runnable, long j14, long j15, TimeUnit timeUnit) {
        c cVarMo84788c = mo84788c();
        b bVar = new b(C74134a.m233757v(runnable), cVarMo84788c);
        InterfaceC83962c interfaceC83962cM255831d = cVarMo84788c.m255831d(bVar, j14, j15, timeUnit);
        return interfaceC83962cM255831d == EnumC5404d.INSTANCE ? interfaceC83962cM255831d : bVar;
    }
}
