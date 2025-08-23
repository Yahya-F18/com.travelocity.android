package mt3;

import at3.EnumC5404d;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import tt3.C74134a;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;
import xs3.InterfaceC83963d;

/* compiled from: NewThreadWorker.java */
/* renamed from: mt3.h */
/* loaded from: classes11.dex */
public class C53194h extends AbstractC80857y.c {

    /* renamed from: d */
    public final ScheduledExecutorService f213339d;

    /* renamed from: e */
    public volatile boolean f213340e;

    public C53194h(ThreadFactory threadFactory) {
        this.f213339d = C53200n.m166910a(threadFactory);
    }

    @Override // ws3.AbstractC80857y.c
    /* renamed from: b */
    public InterfaceC83962c mo166886b(Runnable runnable) {
        return mo84793c(runnable, 0L, null);
    }

    @Override // ws3.AbstractC80857y.c
    /* renamed from: c */
    public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
        return this.f213340e ? EnumC5404d.INSTANCE : m166904e(runnable, j14, timeUnit, null);
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        if (this.f213340e) {
            return;
        }
        this.f213340e = true;
        this.f213339d.shutdownNow();
    }

    /* renamed from: e */
    public RunnableC53199m m166904e(Runnable runnable, long j14, TimeUnit timeUnit, InterfaceC83963d interfaceC83963d) {
        RunnableC53199m runnableC53199m = new RunnableC53199m(C74134a.m233757v(runnable), interfaceC83963d);
        if (interfaceC83963d != null && !interfaceC83963d.mo25118a(runnableC53199m)) {
            return runnableC53199m;
        }
        try {
            runnableC53199m.m166909a(j14 <= 0 ? this.f213339d.submit((Callable) runnableC53199m) : this.f213339d.schedule((Callable) runnableC53199m, j14, timeUnit));
            return runnableC53199m;
        } catch (RejectedExecutionException e14) {
            if (interfaceC83963d != null) {
                interfaceC83963d.mo25119b(runnableC53199m);
            }
            C74134a.m233755t(e14);
            return runnableC53199m;
        }
    }

    /* renamed from: f */
    public InterfaceC83962c m166905f(Runnable runnable, long j14, TimeUnit timeUnit) {
        CallableC53198l callableC53198l = new CallableC53198l(C74134a.m233757v(runnable), true);
        try {
            callableC53198l.m166882b(j14 <= 0 ? this.f213339d.submit(callableC53198l) : this.f213339d.schedule(callableC53198l, j14, timeUnit));
            return callableC53198l;
        } catch (RejectedExecutionException e14) {
            C74134a.m233755t(e14);
            return EnumC5404d.INSTANCE;
        }
    }

    /* renamed from: g */
    public InterfaceC83962c m166906g(Runnable runnable, long j14, long j15, TimeUnit timeUnit) {
        Runnable runnableM233757v = C74134a.m233757v(runnable);
        if (j15 <= 0) {
            CallableC53191e callableC53191e = new CallableC53191e(runnableM233757v, this.f213339d);
            try {
                callableC53191e.m166894b(j14 <= 0 ? this.f213339d.submit(callableC53191e) : this.f213339d.schedule(callableC53191e, j14, timeUnit));
                return callableC53191e;
            } catch (RejectedExecutionException e14) {
                C74134a.m233755t(e14);
                return EnumC5404d.INSTANCE;
            }
        }
        RunnableC53197k runnableC53197k = new RunnableC53197k(runnableM233757v, true);
        try {
            runnableC53197k.m166882b(this.f213339d.scheduleAtFixedRate(runnableC53197k, j14, j15, timeUnit));
            return runnableC53197k;
        } catch (RejectedExecutionException e15) {
            C74134a.m233755t(e15);
            return EnumC5404d.INSTANCE;
        }
    }

    /* renamed from: h */
    public void m166907h() {
        if (this.f213340e) {
            return;
        }
        this.f213340e = true;
        this.f213339d.shutdown();
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f213340e;
    }
}
