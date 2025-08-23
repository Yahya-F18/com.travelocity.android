package rs3;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import js3.AbstractC37964d;
import ks3.InterfaceC41706b;
import ns3.EnumC56003c;
import ns3.InterfaceC56001a;
import ts3.C74126a;

/* compiled from: NewThreadWorker.java */
/* renamed from: rs3.e */
/* loaded from: classes11.dex */
public class C65944e extends AbstractC37964d.b implements InterfaceC41706b {

    /* renamed from: d */
    public final ScheduledExecutorService f264911d;

    /* renamed from: e */
    public volatile boolean f264912e;

    public C65944e(ThreadFactory threadFactory) {
        this.f264911d = C65948i.m206987a(threadFactory);
    }

    @Override // js3.AbstractC37964d.b
    /* renamed from: b */
    public InterfaceC41706b mo113799b(Runnable runnable, long j14, TimeUnit timeUnit) {
        return this.f264912e ? EnumC56003c.INSTANCE : m206982c(runnable, j14, timeUnit, null);
    }

    /* renamed from: c */
    public RunnableC65947h m206982c(Runnable runnable, long j14, TimeUnit timeUnit, InterfaceC56001a interfaceC56001a) {
        RunnableC65947h runnableC65947h = new RunnableC65947h(C74126a.m233716m(runnable), interfaceC56001a);
        if (interfaceC56001a != null && !interfaceC56001a.mo131450c(runnableC65947h)) {
            return runnableC65947h;
        }
        try {
            runnableC65947h.m206986a(j14 <= 0 ? this.f264911d.submit((Callable) runnableC65947h) : this.f264911d.schedule((Callable) runnableC65947h, j14, timeUnit));
            return runnableC65947h;
        } catch (RejectedExecutionException e14) {
            if (interfaceC56001a != null) {
                interfaceC56001a.mo131448a(runnableC65947h);
            }
            C74126a.m233714k(e14);
            return runnableC65947h;
        }
    }

    /* renamed from: d */
    public InterfaceC41706b m206983d(Runnable runnable, long j14, TimeUnit timeUnit) {
        CallableC65946g callableC65946g = new CallableC65946g(C74126a.m233716m(runnable));
        try {
            callableC65946g.m206969a(j14 <= 0 ? this.f264911d.submit(callableC65946g) : this.f264911d.schedule(callableC65946g, j14, timeUnit));
            return callableC65946g;
        } catch (RejectedExecutionException e14) {
            C74126a.m233714k(e14);
            return EnumC56003c.INSTANCE;
        }
    }

    @Override // ks3.InterfaceC41706b
    public void dispose() {
        if (this.f264912e) {
            return;
        }
        this.f264912e = true;
        this.f264911d.shutdownNow();
    }

    /* renamed from: e */
    public void m206984e() {
        if (this.f264912e) {
            return;
        }
        this.f264912e = true;
        this.f264911d.shutdown();
    }

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        return this.f264912e;
    }
}
