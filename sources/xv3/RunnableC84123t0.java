package xv3;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84092l1;

/* compiled from: DefaultExecutor.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\n2\n\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0005R\u0014\u0010&\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u0005R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u001d8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u001fR\u0014\u00100\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\"R\u0014\u00102\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\"¨\u00063"}, m122960d2 = {"Lxv3/t0;", "Lxv3/l1;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "task", "", "l1", "(Ljava/lang/Runnable;)V", "", "now", "Lxv3/l1$c;", "delayedTask", "g1", "(JLxv3/l1$c;)V", "shutdown", "timeMillis", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "run", "", "toString", "()Ljava/lang/String;", "E1", "Ljava/lang/Thread;", "A1", "()Ljava/lang/Thread;", "", "D1", "()Z", "z1", "l", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "f1", "thread", "B1", "isShutDown", "C1", "isShutdownRequested", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.t0 */
/* loaded from: classes11.dex */
public final class RunnableC84123t0 extends AbstractC84092l1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: k */
    @NotNull
    public static final RunnableC84123t0 f346818k;

    /* renamed from: l, reason: from kotlin metadata */
    public static final long KEEP_ALIVE_NANOS;

    static {
        Long l14;
        RunnableC84123t0 runnableC84123t0 = new RunnableC84123t0();
        f346818k = runnableC84123t0;
        AbstractC84088k1.m264632W0(runnableC84123t0, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l14 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l14 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l14.longValue());
    }

    /* renamed from: A1 */
    public final synchronized Thread m264739A1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f346818k.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* renamed from: B1 */
    public final boolean m264740B1() {
        return debugStatus == 4;
    }

    /* renamed from: C1 */
    public final boolean m264741C1() {
        int i14 = debugStatus;
        return i14 == 2 || i14 == 3;
    }

    /* renamed from: D1 */
    public final synchronized boolean m264742D1() {
        if (m264741C1()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.m123813h(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* renamed from: E1 */
    public final void m264743E1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // xv3.AbstractC84096m1
    @NotNull
    /* renamed from: f1 */
    public Thread getThread() {
        Thread thread = _thread;
        return thread == null ? m264739A1() : thread;
    }

    @Override // xv3.AbstractC84096m1
    /* renamed from: g1 */
    public void mo264672g1(long now, @NotNull AbstractC84092l1.c delayedTask) {
        m264743E1();
    }

    @Override // xv3.AbstractC84092l1, xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return m264664w1(timeMillis, block);
    }

    @Override // xv3.AbstractC84092l1
    /* renamed from: l1 */
    public void mo264656l1(@NotNull Runnable task) {
        if (m264740B1()) {
            m264743E1();
        }
        super.mo264656l1(task);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM264659r1;
        C84145y2.f346831a.m264771d(this);
        C84048c.m264449a();
        try {
            if (!m264742D1()) {
                if (zM264659r1) {
                    return;
                } else {
                    return;
                }
            }
            long j14 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo264640c1 = mo264640c1();
                if (jMo264640c1 == Long.MAX_VALUE) {
                    C84048c.m264449a();
                    long jNanoTime = System.nanoTime();
                    if (j14 == Long.MAX_VALUE) {
                        j14 = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j15 = j14 - jNanoTime;
                    if (j15 <= 0) {
                        _thread = null;
                        m264744z1();
                        C84048c.m264449a();
                        if (m264659r1()) {
                            return;
                        }
                        getThread();
                        return;
                    }
                    jMo264640c1 = C41123b.m123975m(jMo264640c1, j15);
                } else {
                    j14 = Long.MAX_VALUE;
                }
                if (jMo264640c1 > 0) {
                    if (m264741C1()) {
                        _thread = null;
                        m264744z1();
                        C84048c.m264449a();
                        if (m264659r1()) {
                            return;
                        }
                        getThread();
                        return;
                    }
                    C84048c.m264449a();
                    LockSupport.parkNanos(this, jMo264640c1);
                }
            }
        } finally {
            _thread = null;
            m264744z1();
            C84048c.m264449a();
            if (!m264659r1()) {
                getThread();
            }
        }
    }

    @Override // xv3.AbstractC84092l1, xv3.AbstractC84088k1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return "DefaultExecutor";
    }

    /* renamed from: z1 */
    public final synchronized void m264744z1() {
        if (m264741C1()) {
            debugStatus = 3;
            m264661t1();
            Intrinsics.m123813h(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }
}
