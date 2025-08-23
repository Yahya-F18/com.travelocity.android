package un3;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kn3.C40948g;
import mk3.AbstractC52411d;
import mk3.EnumC52413f;
import mk3.InterfaceC52416i;
import mk3.InterfaceC52418k;
import nn3.AbstractC55686c0;
import nn3.C55687c1;
import nn3.C55713p0;
import pk3.C60508l;
import qn3.AbstractC62696f0;
import vn3.C78115d;

/* compiled from: ReportQueue.java */
/* renamed from: un3.e */
/* loaded from: classes10.dex */
public final class C76104e {

    /* renamed from: a */
    public final double f308525a;

    /* renamed from: b */
    public final double f308526b;

    /* renamed from: c */
    public final long f308527c;

    /* renamed from: d */
    public final long f308528d;

    /* renamed from: e */
    public final int f308529e;

    /* renamed from: f */
    public final BlockingQueue<Runnable> f308530f;

    /* renamed from: g */
    public final ThreadPoolExecutor f308531g;

    /* renamed from: h */
    public final InterfaceC52416i<AbstractC62696f0> f308532h;

    /* renamed from: i */
    public final C55713p0 f308533i;

    /* renamed from: j */
    public int f308534j;

    /* renamed from: k */
    public long f308535k;

    /* compiled from: ReportQueue.java */
    /* renamed from: un3.e$b */
    public final class b implements Runnable {

        /* renamed from: d */
        public final AbstractC55686c0 f308536d;

        /* renamed from: e */
        public final TaskCompletionSource<AbstractC55686c0> f308537e;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            C76104e.this.m238254n(this.f308536d, this.f308537e);
            C76104e.this.f308533i.m173851c();
            double dM238247g = C76104e.this.m238247g();
            C40948g.m122788f().m122790b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dM238247g / 1000.0d)) + " s for report: " + this.f308536d.mo173654d());
            C76104e.m238246o(dM238247g);
        }

        public b(AbstractC55686c0 abstractC55686c0, TaskCompletionSource<AbstractC55686c0> taskCompletionSource) {
            this.f308536d = abstractC55686c0;
            this.f308537e = taskCompletionSource;
        }
    }

    public C76104e(InterfaceC52416i<AbstractC62696f0> interfaceC52416i, C78115d c78115d, C55713p0 c55713p0) {
        this(c78115d.f320010f, c78115d.f320011g, c78115d.f320012h * 1000, interfaceC52416i, c55713p0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m238240a(C76104e c76104e, TaskCompletionSource taskCompletionSource, boolean z14, AbstractC55686c0 abstractC55686c0, Exception exc) {
        c76104e.getClass();
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z14) {
            c76104e.m238250j();
        }
        taskCompletionSource.trySetResult(abstractC55686c0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m238241b(C76104e c76104e, CountDownLatch countDownLatch) {
        c76104e.getClass();
        try {
            C60508l.m189049a(c76104e.f308532h, EnumC52413f.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* renamed from: o */
    public static void m238246o(double d14) throws InterruptedException {
        try {
            Thread.sleep((long) d14);
        } catch (InterruptedException unused) {
        }
    }

    /* renamed from: g */
    public final double m238247g() {
        return Math.min(3600000.0d, (60000.0d / this.f308525a) * Math.pow(this.f308526b, m238248h()));
    }

    /* renamed from: h */
    public final int m238248h() {
        if (this.f308535k == 0) {
            this.f308535k = m238253m();
        }
        int iM238253m = (int) ((m238253m() - this.f308535k) / this.f308527c);
        int iMin = m238252l() ? Math.min(100, this.f308534j + iM238253m) : Math.max(0, this.f308534j - iM238253m);
        if (this.f308534j != iMin) {
            this.f308534j = iMin;
            this.f308535k = m238253m();
        }
        return iMin;
    }

    /* renamed from: i */
    public TaskCompletionSource<AbstractC55686c0> m238249i(AbstractC55686c0 abstractC55686c0, boolean z14) {
        synchronized (this.f308530f) {
            try {
                TaskCompletionSource<AbstractC55686c0> taskCompletionSource = new TaskCompletionSource<>();
                if (!z14) {
                    m238254n(abstractC55686c0, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.f308533i.m173850b();
                if (!m238251k()) {
                    m238248h();
                    C40948g.m122788f().m122790b("Dropping report due to queue being full: " + abstractC55686c0.mo173654d());
                    this.f308533i.m173849a();
                    taskCompletionSource.trySetResult(abstractC55686c0);
                    return taskCompletionSource;
                }
                C40948g.m122788f().m122790b("Enqueueing report: " + abstractC55686c0.mo173654d());
                C40948g.m122788f().m122790b("Queue size: " + this.f308530f.size());
                this.f308531g.execute(new b(abstractC55686c0, taskCompletionSource));
                C40948g.m122788f().m122790b("Closing task for report: " + abstractC55686c0.mo173654d());
                taskCompletionSource.trySetResult(abstractC55686c0);
                return taskCompletionSource;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @SuppressLint({"DiscouragedApi", "ThreadPoolCreation"})
    /* renamed from: j */
    public void m238250j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: un3.d
            @Override // java.lang.Runnable
            public final void run() {
                C76104e.m238241b(this.f308523d, countDownLatch);
            }
        }).start();
        C55687c1.m173688c(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    /* renamed from: k */
    public final boolean m238251k() {
        return this.f308530f.size() < this.f308529e;
    }

    /* renamed from: l */
    public final boolean m238252l() {
        return this.f308530f.size() == this.f308529e;
    }

    /* renamed from: m */
    public final long m238253m() {
        return System.currentTimeMillis();
    }

    /* renamed from: n */
    public final void m238254n(final AbstractC55686c0 abstractC55686c0, final TaskCompletionSource<AbstractC55686c0> taskCompletionSource) {
        C40948g.m122788f().m122790b("Sending report through Google DataTransport: " + abstractC55686c0.mo173654d());
        final boolean z14 = SystemClock.elapsedRealtime() - this.f308528d < DefaultTileServerConfiguration.timeout;
        this.f308532h.mo164865b(AbstractC52411d.m164862h(abstractC55686c0.mo173652b()), new InterfaceC52418k() { // from class: un3.c
            @Override // mk3.InterfaceC52418k
            /* renamed from: a */
            public final void mo164868a(Exception exc) {
                C76104e.m238240a(this.f308519a, taskCompletionSource, z14, abstractC55686c0, exc);
            }
        });
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C76104e(double d14, double d15, long j14, InterfaceC52416i<AbstractC62696f0> interfaceC52416i, C55713p0 c55713p0) {
        this.f308525a = d14;
        this.f308526b = d15;
        this.f308527c = j14;
        this.f308532h = interfaceC52416i;
        this.f308533i = c55713p0;
        this.f308528d = SystemClock.elapsedRealtime();
        int i14 = (int) d14;
        this.f308529e = i14;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i14);
        this.f308530f = arrayBlockingQueue;
        this.f308531g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f308534j = 0;
        this.f308535k = 0L;
    }
}
