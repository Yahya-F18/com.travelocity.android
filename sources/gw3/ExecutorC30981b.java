package gw3;

import cw3.C20877d0;
import cw3.C20881f0;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.AbstractC84116r1;

/* compiled from: Dispatcher.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lgw3/b;", "Lxv3/r1;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "command", "", "execute", "(Ljava/lang/Runnable;)V", "", "parallelism", "", "name", "Lxv3/k0;", "z0", "(ILjava/lang/String;)Lxv3/k0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/Runnable;", "block", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "t0", "close", "toString", "()Ljava/lang/String;", "g", "Lxv3/k0;", "default", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw3.b */
/* loaded from: classes11.dex */
public final class ExecutorC30981b extends AbstractC84116r1 implements Executor {

    /* renamed from: f */
    @NotNull
    public static final ExecutorC30981b f115934f = new ExecutorC30981b();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC84087k0 default = AbstractC84087k0.m264627C0(C30990k.f115952e, C20881f0.m61063e("kotlinx.coroutines.io.parallelism", C41123b.m123969g(64, C20877d0.m61046a()), 0, 0, 12, null), null, 2, null);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        mo15152q0(EmptyCoroutineContext.f160155d, command);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        default.mo15152q0(context, block);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: t0 */
    public void mo61089t0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        default.mo61089t0(context, block);
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return "Dispatchers.IO";
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        return C30990k.f115952e.mo61090z0(parallelism, name);
    }
}
