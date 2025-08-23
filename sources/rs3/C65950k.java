package rs3;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import js3.AbstractC37964d;
import ks3.C41707c;
import ks3.InterfaceC41706b;
import ns3.EnumC56003c;
import os3.C58328b;
import ts3.C74126a;

/* compiled from: TrampolineScheduler.java */
/* renamed from: rs3.k */
/* loaded from: classes11.dex */
public final class C65950k extends AbstractC37964d {

    /* renamed from: b */
    public static final C65950k f264934b = new C65950k();

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: rs3.k$a */
    public static final class a implements Runnable {

        /* renamed from: d */
        public final Runnable f264935d;

        /* renamed from: e */
        public final c f264936e;

        /* renamed from: f */
        public final long f264937f;

        public a(Runnable runnable, c cVar, long j14) {
            this.f264935d = runnable;
            this.f264936e = cVar;
            this.f264937f = j14;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            if (this.f264936e.f264945g) {
                return;
            }
            long jM113798a = this.f264936e.m113798a(TimeUnit.MILLISECONDS);
            long j14 = this.f264937f;
            if (j14 > jM113798a) {
                try {
                    Thread.sleep(j14 - jM113798a);
                } catch (InterruptedException e14) {
                    Thread.currentThread().interrupt();
                    C74126a.m233714k(e14);
                    return;
                }
            }
            if (this.f264936e.f264945g) {
                return;
            }
            this.f264935d.run();
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: rs3.k$b */
    public static final class b implements Comparable<b> {

        /* renamed from: d */
        public final Runnable f264938d;

        /* renamed from: e */
        public final long f264939e;

        /* renamed from: f */
        public final int f264940f;

        /* renamed from: g */
        public volatile boolean f264941g;

        public b(Runnable runnable, Long l14, int i14) {
            this.f264938d = runnable;
            this.f264939e = l14.longValue();
            this.f264940f = i14;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iM182547b = C58328b.m182547b(this.f264939e, bVar.f264939e);
            return iM182547b == 0 ? C58328b.m182546a(this.f264940f, bVar.f264940f) : iM182547b;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* renamed from: rs3.k$c */
    public static final class c extends AbstractC37964d.b implements InterfaceC41706b {

        /* renamed from: d */
        public final PriorityBlockingQueue<b> f264942d = new PriorityBlockingQueue<>();

        /* renamed from: e */
        public final AtomicInteger f264943e = new AtomicInteger();

        /* renamed from: f */
        public final AtomicInteger f264944f = new AtomicInteger();

        /* renamed from: g */
        public volatile boolean f264945g;

        /* compiled from: TrampolineScheduler.java */
        /* renamed from: rs3.k$c$a */
        public final class a implements Runnable {

            /* renamed from: d */
            public final b f264946d;

            public a(b bVar) {
                this.f264946d = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f264946d.f264941g = true;
                c.this.f264942d.remove(this.f264946d);
            }
        }

        @Override // js3.AbstractC37964d.b
        /* renamed from: b */
        public InterfaceC41706b mo113799b(Runnable runnable, long j14, TimeUnit timeUnit) {
            long jM113798a = m113798a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j14);
            return m206995c(new a(runnable, this, jM113798a), jM113798a);
        }

        /* renamed from: c */
        public InterfaceC41706b m206995c(Runnable runnable, long j14) {
            if (this.f264945g) {
                return EnumC56003c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j14), this.f264944f.incrementAndGet());
            this.f264942d.add(bVar);
            if (this.f264943e.getAndIncrement() != 0) {
                return C41707c.m131453b(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f264945g) {
                b bVarPoll = this.f264942d.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f264943e.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EnumC56003c.INSTANCE;
                    }
                } else if (!bVarPoll.f264941g) {
                    bVarPoll.f264938d.run();
                }
            }
            this.f264942d.clear();
            return EnumC56003c.INSTANCE;
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            this.f264945g = true;
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return this.f264945g;
        }
    }

    /* renamed from: d */
    public static C65950k m206993d() {
        return f264934b;
    }

    @Override // js3.AbstractC37964d
    /* renamed from: a */
    public AbstractC37964d.b mo113795a() {
        return new c();
    }

    @Override // js3.AbstractC37964d
    /* renamed from: b */
    public InterfaceC41706b mo113796b(Runnable runnable) {
        C74126a.m233716m(runnable).run();
        return EnumC56003c.INSTANCE;
    }

    @Override // js3.AbstractC37964d
    /* renamed from: c */
    public InterfaceC41706b mo113797c(Runnable runnable, long j14, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j14);
            C74126a.m233716m(runnable).run();
        } catch (InterruptedException e14) {
            Thread.currentThread().interrupt();
            C74126a.m233714k(e14);
        }
        return EnumC56003c.INSTANCE;
    }
}
