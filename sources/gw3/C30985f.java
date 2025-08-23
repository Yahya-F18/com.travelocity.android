package gw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84116r1;

/* compiled from: Dispatcher.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J/\u0010\u0017\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\n\u0010\f\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lgw3/f;", "Lxv3/r1;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "t0", "", "Lkotlinx/coroutines/scheduling/TaskContext;", "tailDispatch", "J0", "(Ljava/lang/Runnable;ZZ)V", "Lgw3/a;", "E0", "()Lgw3/a;", PhoneLaunchActivity.TAG, "I", "g", "h", "J", "i", "Ljava/lang/String;", "j", "Lgw3/a;", "coroutineScheduler", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw3.f */
/* loaded from: classes11.dex */
public class C30985f extends AbstractC84116r1 {

    /* renamed from: f, reason: from kotlin metadata */
    public final int corePoolSize;

    /* renamed from: g, reason: from kotlin metadata */
    public final int maxPoolSize;

    /* renamed from: h, reason: from kotlin metadata */
    public final long idleWorkerKeepAliveNs;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String schedulerName;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public ExecutorC30980a coroutineScheduler = m92378E0();

    public C30985f(int i14, int i15, long j14, @NotNull String str) {
        this.corePoolSize = i14;
        this.maxPoolSize = i15;
        this.idleWorkerKeepAliveNs = j14;
        this.schedulerName = str;
    }

    /* renamed from: E0 */
    public final ExecutorC30980a m92378E0() {
        return new ExecutorC30980a(this.corePoolSize, this.maxPoolSize, this.idleWorkerKeepAliveNs, this.schedulerName);
    }

    /* renamed from: J0 */
    public final void m92379J0(@NotNull Runnable block, boolean context, boolean tailDispatch) {
        this.coroutineScheduler.m92349f(block, context, tailDispatch);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        ExecutorC30980a.m92336g(this.coroutineScheduler, block, false, false, 6, null);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: t0 */
    public void mo61089t0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        ExecutorC30980a.m92336g(this.coroutineScheduler, block, false, true, 2, null);
    }
}
