package kotlin;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProduceState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0096\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u00028\u00008\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ln0/t1;", "T", "Ln0/s1;", "Ln0/i1;", "state", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Ln0/i1;Lkotlin/coroutines/CoroutineContext;)V", "component1", "()Ljava/lang/Object;", "Lkotlin/Function1;", "", "component2", "()Lkotlin/jvm/functions/Function1;", "d", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getValue", "setValue", "(Ljava/lang/Object;)V", "value", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.t1 */
/* loaded from: classes.dex */
public final class C53496t1<T> implements InterfaceC53492s1<T>, InterfaceC53449i1<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext coroutineContext;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC53449i1<T> f214241e;

    public C53496t1(@NotNull InterfaceC53449i1<T> interfaceC53449i1, @NotNull CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
        this.f214241e = interfaceC53449i1;
    }

    @Override // kotlin.InterfaceC53449i1
    public T component1() {
        return this.f214241e.component1();
    }

    @Override // kotlin.InterfaceC53449i1
    @NotNull
    public Function1<T, Unit> component2() {
        return this.f214241e.component2();
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // kotlin.InterfaceC53449i1, kotlin.InterfaceC53426d3
    public T getValue() {
        return this.f214241e.getValue();
    }

    @Override // kotlin.InterfaceC53449i1
    public void setValue(T t14) {
        this.f214241e.setValue(t14);
    }
}
