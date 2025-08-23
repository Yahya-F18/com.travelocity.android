package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonCancellable.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0017¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u0017\u001a\u00020\u00162'\u0010\u0015\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052'\u0010\u0015\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0014H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u000e\u0010\u0013\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010)\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0004\u001a\u0004\b'\u0010\u0007R\u001a\u0010,\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0004\u001a\u0004\b*\u0010\u0007R\u001a\u0010-\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0004\u001a\u0004\b-\u0010\u0007R \u00103\u001a\b\u0012\u0004\u0012\u00020\u00020/8VX\u0097\u0004¢\u0006\f\u0012\u0004\b2\u0010\u0004\u001a\u0004\b0\u00101¨\u00064"}, m122960d2 = {"Lxv3/m2;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lxv3/b2;", "<init>", "()V", "", "start", "()Z", "", "l0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Z", "()Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lxv3/g1;", "x", "(Lkotlin/jvm/functions/Function1;)Lxv3/g1;", "onCancelling", "invokeImmediately", "Y", "(ZZLkotlin/jvm/functions/Function1;)Lxv3/g1;", "d", "(Ljava/util/concurrent/CancellationException;)V", "Lxv3/w;", "child", "Lxv3/u;", "m0", "(Lxv3/w;)Lxv3/u;", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isActive$annotations", "isActive", "r", "isCompleted$annotations", "isCompleted", "isCancelled", "isCancelled$annotations", "Lkotlin/sequences/Sequence;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/sequences/Sequence;", "getChildren$annotations", "children", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.m2 */
/* loaded from: classes11.dex */
public final class C84097m2 extends AbstractCoroutineContextElement implements InterfaceC84046b2 {

    /* renamed from: d */
    @NotNull
    public static final C84097m2 f346790d = new C84097m2();

    public C84097m2() {
        super(InterfaceC84046b2.INSTANCE);
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    @NotNull
    /* renamed from: Y */
    public InterfaceC84070g1 mo264431Y(boolean onCancelling, boolean invokeImmediately, @NotNull Function1<? super Throwable, Unit> handler) {
        return C84101n2.f346793d;
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    @NotNull
    /* renamed from: Z */
    public CancellationException mo264432Z() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // xv3.InterfaceC84046b2
    /* renamed from: a */
    public boolean mo264413a() {
        return true;
    }

    @Override // xv3.InterfaceC84046b2
    @NotNull
    /* renamed from: c */
    public Sequence<InterfaceC84046b2> mo264433c() {
        return SequencesKt__SequencesKt.m130111e();
    }

    @Override // xv3.InterfaceC84046b2
    public boolean isCancelled() {
        return false;
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    /* renamed from: l0 */
    public Object mo264435l0(@NotNull Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    @NotNull
    /* renamed from: m0 */
    public InterfaceC84126u mo264436m0(@NotNull InterfaceC84134w child) {
        return C84101n2.f346793d;
    }

    @Override // xv3.InterfaceC84046b2
    /* renamed from: r */
    public boolean mo264437r() {
        return false;
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    public boolean start() {
        return false;
    }

    @NotNull
    public String toString() {
        return "NonCancellable";
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    @NotNull
    /* renamed from: x */
    public InterfaceC84070g1 mo264438x(@NotNull Function1<? super Throwable, Unit> handler) {
        return C84101n2.f346793d;
    }

    @Override // xv3.InterfaceC84046b2
    @Deprecated
    /* renamed from: d */
    public void mo264434d(CancellationException cause) {
    }
}
