package fw3;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84139x0;

/* compiled from: RxScheduler.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lfw3/p;", "Lxv3/k0;", "Lxv3/x0;", "Lws3/y;", "scheduler", "<init>", "(Lws3/y;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "", "timeMillis", "Lxv3/n;", "continuation", "e", "(JLxv3/n;)V", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lws3/y;", "getScheduler", "()Lws3/y;", "kotlinx-coroutines-rx3"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw3.p */
/* loaded from: classes11.dex */
public final class C28475p extends AbstractC84087k0 implements InterfaceC84139x0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC80857y scheduler;

    public C28475p(@NotNull AbstractC80857y abstractC80857y) {
        this.scheduler = abstractC80857y;
    }

    /* renamed from: K0 */
    public static final void m84818K0(InterfaceC83962c interfaceC83962c) {
        interfaceC83962c.dispose();
    }

    /* renamed from: L0 */
    public static final void m84819L0(InterfaceC84098n interfaceC84098n, C28475p c28475p) {
        interfaceC84098n.mo106815v(c28475p, Unit.f159932a);
    }

    @Override // xv3.InterfaceC84139x0
    /* renamed from: e */
    public void mo61087e(long timeMillis, @NotNull final InterfaceC84098n<? super Unit> continuation) {
        C28464e.m84796c(continuation, this.scheduler.mo84789f(new Runnable() { // from class: fw3.n
            @Override // java.lang.Runnable
            public final void run() {
                C28475p.m84819L0(continuation, this);
            }
        }, timeMillis, TimeUnit.MILLISECONDS));
    }

    public boolean equals(Object other) {
        return (other instanceof C28475p) && ((C28475p) other).scheduler == this.scheduler;
    }

    public int hashCode() {
        return System.identityHashCode(this.scheduler);
    }

    @Override // xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        final InterfaceC83962c interfaceC83962cMo84789f = this.scheduler.mo84789f(block, timeMillis, TimeUnit.MILLISECONDS);
        return new InterfaceC84070g1() { // from class: fw3.o
            @Override // xv3.InterfaceC84070g1
            public final void dispose() {
                C28475p.m84818K0(interfaceC83962cMo84789f);
            }
        };
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.scheduler.mo166889e(block);
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return this.scheduler.toString();
    }
}
