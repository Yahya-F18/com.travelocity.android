package zo3;

import android.annotation.SuppressLint;
import bp3.C6851n;
import bp3.EnumC6848k;
import com.google.firebase.perf.util.Timer;
import cp3.C20429b;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import uo3.C76121a;

/* compiled from: MemoryGaugeCollector.java */
/* renamed from: zo3.l */
/* loaded from: classes10.dex */
public class C88110l {

    /* renamed from: f */
    public static final C76121a f364542f = C76121a.m238306e();

    /* renamed from: a */
    public final ScheduledExecutorService f364543a;

    /* renamed from: b */
    public final ConcurrentLinkedQueue<C20429b> f364544b;

    /* renamed from: c */
    public final Runtime f364545c;

    /* renamed from: d */
    public ScheduledFuture f364546d;

    /* renamed from: e */
    public long f364547e;

    @SuppressLint({"ThreadPoolCreation"})
    public C88110l() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    /* renamed from: a */
    public static /* synthetic */ void m277261a(C88110l c88110l, Timer timer) {
        C20429b c20429bM277270j = c88110l.m277270j(timer);
        if (c20429bM277270j != null) {
            c88110l.f364544b.add(c20429bM277270j);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m277262b(C88110l c88110l, Timer timer) {
        C20429b c20429bM277270j = c88110l.m277270j(timer);
        if (c20429bM277270j != null) {
            c88110l.f364544b.add(c20429bM277270j);
        }
    }

    /* renamed from: e */
    public static boolean m277263e(long j14) {
        return j14 <= 0;
    }

    /* renamed from: c */
    public void m277264c(Timer timer) {
        m277266f(timer);
    }

    /* renamed from: d */
    public final int m277265d() {
        return C6851n.m29496c(EnumC6848k.f35767i.m29491b(this.f364545c.totalMemory() - this.f364545c.freeMemory()));
    }

    /* renamed from: f */
    public final synchronized void m277266f(final Timer timer) {
        try {
            this.f364543a.schedule(new Runnable() { // from class: zo3.k
                @Override // java.lang.Runnable
                public final void run() {
                    C88110l.m277262b(this.f364540d, timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e14) {
            f364542f.m238315j("Unable to collect Memory Metric: " + e14.getMessage());
        }
    }

    /* renamed from: g */
    public final synchronized void m277267g(long j14, final Timer timer) {
        this.f364547e = j14;
        try {
            this.f364546d = this.f364543a.scheduleAtFixedRate(new Runnable() { // from class: zo3.j
                @Override // java.lang.Runnable
                public final void run() {
                    C88110l.m277261a(this.f364538d, timer);
                }
            }, 0L, j14, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e14) {
            f364542f.m238315j("Unable to start collecting Memory Metrics: " + e14.getMessage());
        }
    }

    /* renamed from: h */
    public void m277268h(long j14, Timer timer) {
        if (m277263e(j14)) {
            return;
        }
        if (this.f364546d == null) {
            m277267g(j14, timer);
        } else if (this.f364547e != j14) {
            m277269i();
            m277267g(j14, timer);
        }
    }

    /* renamed from: i */
    public void m277269i() {
        ScheduledFuture scheduledFuture = this.f364546d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f364546d = null;
        this.f364547e = -1L;
    }

    /* renamed from: j */
    public final C20429b m277270j(Timer timer) {
        if (timer == null) {
            return null;
        }
        return C20429b.m59411j().m59414h(timer.m53717b()).m59415i(m277265d()).build();
    }

    public C88110l(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.f364546d = null;
        this.f364547e = -1L;
        this.f364543a = scheduledExecutorService;
        this.f364544b = new ConcurrentLinkedQueue<>();
        this.f364545c = runtime;
    }
}
