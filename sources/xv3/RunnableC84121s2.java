package xv3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lxv3/s2;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lxv3/k0;", "dispatcher", "Lxv3/n;", "", "continuation", "<init>", "(Lxv3/k0;Lxv3/n;)V", "run", "()V", "d", "Lxv3/k0;", "e", "Lxv3/n;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.s2 */
/* loaded from: classes11.dex */
public final class RunnableC84121s2 implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84098n<Unit> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC84121s2(@NotNull AbstractC84087k0 abstractC84087k0, @NotNull InterfaceC84098n<? super Unit> interfaceC84098n) {
        this.dispatcher = abstractC84087k0;
        this.continuation = interfaceC84098n;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.continuation.mo106815v(this.dispatcher, Unit.f159932a);
    }
}
