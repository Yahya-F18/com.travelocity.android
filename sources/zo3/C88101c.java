package zo3;

import android.annotation.SuppressLint;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.util.Timer;
import cp3.C20432e;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import uo3.C76121a;

/* compiled from: CpuGaugeCollector.java */
/* renamed from: zo3.c */
/* loaded from: classes10.dex */
public class C88101c {

    /* renamed from: g */
    public static final C76121a f364519g = C76121a.m238306e();

    /* renamed from: h */
    public static final long f364520h = TimeUnit.SECONDS.toMicros(1);

    /* renamed from: e */
    public ScheduledFuture f364525e = null;

    /* renamed from: f */
    public long f364526f = -1;

    /* renamed from: a */
    public final ConcurrentLinkedQueue<C20432e> f364521a = new ConcurrentLinkedQueue<>();

    /* renamed from: b */
    public final ScheduledExecutorService f364522b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c */
    public final String f364523c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";

    /* renamed from: d */
    public final long f364524d = m277252e();

    @SuppressLint({"ThreadPoolCreation"})
    public C88101c() {
    }

    /* renamed from: a */
    public static /* synthetic */ void m277247a(C88101c c88101c, Timer timer) throws IOException {
        C20432e c20432eM277257k = c88101c.m277257k(timer);
        if (c20432eM277257k != null) {
            c88101c.f364521a.add(c20432eM277257k);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m277248b(C88101c c88101c, Timer timer) throws IOException {
        C20432e c20432eM277257k = c88101c.m277257k(timer);
        if (c20432eM277257k != null) {
            c88101c.f364521a.add(c20432eM277257k);
        }
    }

    /* renamed from: f */
    public static boolean m277249f(long j14) {
        return j14 <= 0;
    }

    /* renamed from: c */
    public void m277250c(Timer timer) {
        m277253g(timer);
    }

    /* renamed from: d */
    public final long m277251d(long j14) {
        return Math.round((j14 / this.f364524d) * f364520h);
    }

    /* renamed from: e */
    public final long m277252e() {
        return Os.sysconf(OsConstants._SC_CLK_TCK);
    }

    /* renamed from: g */
    public final synchronized void m277253g(final Timer timer) {
        try {
            this.f364522b.schedule(new Runnable() { // from class: zo3.b
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    C88101c.m277248b(this.f364517d, timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e14) {
            f364519g.m238315j("Unable to collect Cpu Metric: " + e14.getMessage());
        }
    }

    /* renamed from: h */
    public final synchronized void m277254h(long j14, final Timer timer) {
        this.f364526f = j14;
        try {
            this.f364525e = this.f364522b.scheduleAtFixedRate(new Runnable() { // from class: zo3.a
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    C88101c.m277247a(this.f364515d, timer);
                }
            }, 0L, j14, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e14) {
            f364519g.m238315j("Unable to start collecting Cpu Metrics: " + e14.getMessage());
        }
    }

    /* renamed from: i */
    public void m277255i(long j14, Timer timer) {
        long j15 = this.f364524d;
        if (j15 == -1 || j15 == 0 || m277249f(j14)) {
            return;
        }
        if (this.f364525e == null) {
            m277254h(j14, timer);
        } else if (this.f364526f != j14) {
            m277256j();
            m277254h(j14, timer);
        }
    }

    /* renamed from: j */
    public void m277256j() {
        ScheduledFuture scheduledFuture = this.f364525e;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f364525e = null;
        this.f364526f = -1L;
    }

    /* renamed from: k */
    public final C20432e m277257k(Timer timer) throws IOException {
        if (timer == null) {
            return null;
        }
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f364523c));
                try {
                    long jM53717b = timer.m53717b();
                    String[] strArrSplit = bufferedReader.readLine().split(" ");
                    C20432e c20432eBuild = C20432e.m59449k().m59453h(jM53717b).m59454i(m277251d(Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[16]))).m59455j(m277251d(Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[15]))).build();
                    bufferedReader.close();
                    return c20432eBuild;
                } catch (Throwable th4) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (IOException e14) {
                f364519g.m238315j("Unable to read 'proc/[pid]/stat' file: " + e14.getMessage());
                return null;
            }
        } catch (ArrayIndexOutOfBoundsException | NullPointerException | NumberFormatException e15) {
            f364519g.m238315j("Unexpected '/proc/[pid]/stat' file format encountered: " + e15.getMessage());
            return null;
        }
    }
}
