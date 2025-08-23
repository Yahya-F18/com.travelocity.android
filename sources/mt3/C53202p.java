package mt3;

import at3.EnumC5404d;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import tt3.C74134a;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;

/* compiled from: TrampolineScheduler.java */
/* renamed from: mt3.p */
/* loaded from: classes11.dex */
public final class C53202p extends AbstractC80857y {

    /* renamed from: c */
    public static final C53202p f213357c = new C53202p();

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: mt3.p$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final Runnable f213358d;

        /* renamed from: e */
        public final c f213359e;

        /* renamed from: f */
        public final long f213360f;

        public a(Runnable runnable, c cVar, long j14) {
            this.f213358d = runnable;
            this.f213359e = cVar;
            this.f213360f = j14;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            if (this.f213359e.f213368g) {
                return;
            }
            long jM255830a = this.f213359e.m255830a(TimeUnit.MILLISECONDS);
            long j14 = this.f213360f;
            if (j14 > jM255830a) {
                try {
                    Thread.sleep(j14 - jM255830a);
                } catch (InterruptedException e14) {
                    Thread.currentThread().interrupt();
                    C74134a.m233755t(e14);
                    return;
                }
            }
            if (this.f213359e.f213368g) {
                return;
            }
            this.f213358d.run();
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: mt3.p$b */
    public static final class b implements Comparable<b> {

        /* renamed from: d */
        public final Runnable f213361d;

        /* renamed from: e */
        public final long f213362e;

        /* renamed from: f */
        public final int f213363f;

        /* renamed from: g */
        public volatile boolean f213364g;

        public b(Runnable runnable, Long l14, int i14) {
            this.f213361d = runnable;
            this.f213362e = l14.longValue();
            this.f213363f = i14;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompare = Long.compare(this.f213362e, bVar.f213362e);
            return iCompare == 0 ? Integer.compare(this.f213363f, bVar.f213363f) : iCompare;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: mt3.p$c */
    public static final class c extends AbstractC80857y.c {

        /* renamed from: d */
        public final PriorityBlockingQueue<b> f213365d = new PriorityBlockingQueue<>();

        /* renamed from: e */
        public final AtomicInteger f213366e = new AtomicInteger();

        /* renamed from: f */
        public final AtomicInteger f213367f = new AtomicInteger();

        /* renamed from: g */
        public volatile boolean f213368g;

        /* compiled from: TrampolineScheduler.java */
        /* renamed from: mt3.p$c$a */
        public final class a implements Runnable {

            /* renamed from: d */
            public final b f213369d;

            public a(b bVar) {
                this.f213369d = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f213369d.f213364g = true;
                c.this.f213365d.remove(this.f213369d);
            }
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: b */
        public InterfaceC83962c mo166886b(Runnable runnable) {
            return m166916e(runnable, m255830a(TimeUnit.MILLISECONDS));
        }

        @Override // ws3.AbstractC80857y.c
        /* renamed from: c */
        public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
            long jM255830a = m255830a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j14);
            return m166916e(new a(runnable, this, jM255830a), jM255830a);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f213368g = true;
        }

        /* renamed from: e */
        public InterfaceC83962c m166916e(Runnable runnable, long j14) {
            if (this.f213368g) {
                return EnumC5404d.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j14), this.f213367f.incrementAndGet());
            this.f213365d.add(bVar);
            if (this.f213366e.getAndIncrement() != 0) {
                return InterfaceC83962c.m264287m(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f213368g) {
                b bVarPoll = this.f213365d.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f213366e.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EnumC5404d.INSTANCE;
                    }
                } else if (!bVarPoll.f213364g) {
                    bVarPoll.f213361d.run();
                }
            }
            this.f213365d.clear();
            return EnumC5404d.INSTANCE;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f213368g;
        }
    }

    /* renamed from: h */
    public static C53202p m166914h() {
        return f213357c;
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new c();
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: e */
    public InterfaceC83962c mo166889e(Runnable runnable) {
        C74134a.m233757v(runnable).run();
        return EnumC5404d.INSTANCE;
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: f */
    public InterfaceC83962c mo84789f(Runnable runnable, long j14, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j14);
            C74134a.m233757v(runnable).run();
        } catch (InterruptedException e14) {
            Thread.currentThread().interrupt();
            C74134a.m233755t(e14);
        }
        return EnumC5404d.INSTANCE;
    }
}
