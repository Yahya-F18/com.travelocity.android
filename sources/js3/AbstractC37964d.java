package js3;

import java.util.concurrent.TimeUnit;
import ks3.InterfaceC41706b;
import rs3.C65944e;
import ts3.C74126a;

/* compiled from: Scheduler.java */
/* renamed from: js3.d */
/* loaded from: classes11.dex */
public abstract class AbstractC37964d {

    /* renamed from: a */
    public static final long f146018a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* compiled from: Scheduler.java */
    /* renamed from: js3.d$a */
    public static final class a implements InterfaceC41706b, Runnable {

        /* renamed from: d */
        public final Runnable f146019d;

        /* renamed from: e */
        public final b f146020e;

        /* renamed from: f */
        public Thread f146021f;

        public a(Runnable runnable, b bVar) {
            this.f146019d = runnable;
            this.f146020e = bVar;
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            if (this.f146021f == Thread.currentThread()) {
                b bVar = this.f146020e;
                if (bVar instanceof C65944e) {
                    ((C65944e) bVar).m206984e();
                    return;
                }
            }
            this.f146020e.dispose();
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return this.f146020e.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f146021f = Thread.currentThread();
            try {
                this.f146019d.run();
            } finally {
                dispose();
                this.f146021f = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* renamed from: js3.d$b */
    public static abstract class b implements InterfaceC41706b {
        /* renamed from: a */
        public long m113798a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        /* renamed from: b */
        public abstract InterfaceC41706b mo113799b(Runnable runnable, long j14, TimeUnit timeUnit);
    }

    /* renamed from: a */
    public abstract b mo113795a();

    /* renamed from: b */
    public InterfaceC41706b mo113796b(Runnable runnable) {
        return mo113797c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: c */
    public InterfaceC41706b mo113797c(Runnable runnable, long j14, TimeUnit timeUnit) {
        b bVarMo113795a = mo113795a();
        a aVar = new a(C74126a.m233716m(runnable), bVarMo113795a);
        bVarMo113795a.mo113799b(aVar, j14, timeUnit);
        return aVar;
    }
}
