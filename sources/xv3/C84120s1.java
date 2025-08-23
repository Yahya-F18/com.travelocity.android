package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J5\u0010'\u001a\b\u0012\u0002\b\u0003\u0018\u00010&*\u00020%2\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lxv3/s1;", "Lxv3/r1;", "Lxv3/x0;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "", "timeMillis", "Lxv3/n;", "continuation", "e", "(JLxv3/n;)V", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "close", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledFuture;", "K0", "(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;J)Ljava/util/concurrent/ScheduledFuture;", "Ljava/util/concurrent/RejectedExecutionException;", "exception", "E0", "(Lkotlin/coroutines/CoroutineContext;Ljava/util/concurrent/RejectedExecutionException;)V", PhoneLaunchActivity.TAG, "Ljava/util/concurrent/Executor;", "J0", "()Ljava/util/concurrent/Executor;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.s1 */
/* loaded from: classes11.dex */
public final class C84120s1 extends AbstractC84116r1 implements InterfaceC84139x0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Executor executor;

    public C84120s1(@NotNull Executor executor) {
        this.executor = executor;
        if (getExecutor() instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) getExecutor()).setRemoveOnCancelPolicy(true);
        }
    }

    /* renamed from: E0 */
    public final void m264736E0(CoroutineContext context, RejectedExecutionException exception) {
        C84056d2.m264466c(context, C84108p1.m264722a("The task was rejected", exception));
    }

    @NotNull
    /* renamed from: J0, reason: from getter */
    public Executor getExecutor() {
        return this.executor;
    }

    /* renamed from: K0 */
    public final ScheduledFuture<?> m264738K0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j14) {
        try {
            return scheduledExecutorService.schedule(runnable, j14, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e14) {
            this.m264736E0(coroutineContext, e14);
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = getExecutor();
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // xv3.InterfaceC84139x0
    /* renamed from: e */
    public void mo61087e(long timeMillis, @NotNull InterfaceC84098n<? super Unit> continuation) {
        long j14;
        Executor executor = getExecutor();
        ScheduledFuture<?> scheduledFutureM264738K0 = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j14 = timeMillis;
            scheduledFutureM264738K0 = m264738K0(scheduledExecutorService, new RunnableC84121s2(this, continuation), continuation.getContext(), j14);
        } else {
            j14 = timeMillis;
        }
        if (scheduledFutureM264738K0 != null) {
            C84114r.m264728c(continuation, new C84090l(scheduledFutureM264738K0));
        } else {
            RunnableC84123t0.f346818k.mo61087e(j14, continuation);
        }
    }

    public boolean equals(Object other) {
        return (other instanceof C84120s1) && ((C84120s1) other).getExecutor() == getExecutor();
    }

    public int hashCode() {
        return System.identityHashCode(getExecutor());
    }

    @Override // xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        long j14;
        Runnable runnable;
        CoroutineContext coroutineContext;
        Executor executor = getExecutor();
        ScheduledFuture<?> scheduledFutureM264738K0 = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            j14 = timeMillis;
            runnable = block;
            coroutineContext = context;
            scheduledFutureM264738K0 = m264738K0(scheduledExecutorService, runnable, coroutineContext, j14);
        } else {
            j14 = timeMillis;
            runnable = block;
            coroutineContext = context;
        }
        return scheduledFutureM264738K0 != null ? new C84065f1(scheduledFutureM264738K0) : RunnableC84123t0.f346818k.mo61088i0(j14, runnable, coroutineContext);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        try {
            Executor executor = getExecutor();
            C84048c.m264449a();
            executor.execute(block);
        } catch (RejectedExecutionException e14) {
            C84048c.m264449a();
            m264736E0(context, e14);
            C84060e1.m264495b().mo15152q0(context, block);
        }
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return getExecutor().toString();
    }
}
