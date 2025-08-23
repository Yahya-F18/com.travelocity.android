package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.SubclassOptInRequired;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Job.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 *2\u00020\u0001:\u0001+J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH¦@¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u001b\u001a\u00020\u001a2'\u0010\u0019\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0018H&¢\u0006\u0004\b\u001b\u0010\u001cJL\u0010\u001f\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00062'\u0010\u0019\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0014j\u0002`\u0018H'¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\bR\u0014\u0010$\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\bR\u0014\u0010%\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\bR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00000&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, m122960d2 = {"Lxv3/b2;", "Lkotlin/coroutines/CoroutineContext$Element;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Z", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "", "d", "(Ljava/util/concurrent/CancellationException;)V", "Lxv3/w;", "child", "Lxv3/u;", "m0", "(Lxv3/w;)Lxv3/u;", "l0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lxv3/g1;", "x", "(Lkotlin/jvm/functions/Function1;)Lxv3/g1;", "onCancelling", "invokeImmediately", "Y", "(ZZLkotlin/jvm/functions/Function1;)Lxv3/g1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isActive", "r", "isCompleted", "isCancelled", "Lkotlin/sequences/Sequence;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/sequences/Sequence;", "children", "s0", "b", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SubclassOptInRequired
/* renamed from: xv3.b2 */
/* loaded from: classes11.dex */
public interface InterfaceC84046b2 extends CoroutineContext.Element {

    /* renamed from: s0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f346706d;

    /* compiled from: Job.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.b2$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m264439a(InterfaceC84046b2 interfaceC84046b2, CancellationException cancellationException, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i14 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC84046b2.mo264434d(cancellationException);
        }

        /* renamed from: b */
        public static <R> R m264440b(@NotNull InterfaceC84046b2 interfaceC84046b2, R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.m123657a(interfaceC84046b2, r14, function2);
        }

        /* renamed from: c */
        public static <E extends CoroutineContext.Element> E m264441c(@NotNull InterfaceC84046b2 interfaceC84046b2, @NotNull CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.m123658b(interfaceC84046b2, key);
        }

        @NotNull
        /* renamed from: d */
        public static CoroutineContext m264442d(@NotNull InterfaceC84046b2 interfaceC84046b2, @NotNull CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.m123659c(interfaceC84046b2, key);
        }

        @NotNull
        /* renamed from: e */
        public static CoroutineContext m264443e(@NotNull InterfaceC84046b2 interfaceC84046b2, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.m123660d(interfaceC84046b2, coroutineContext);
        }
    }

    /* compiled from: Job.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lxv3/b2$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lxv3/b2;", "<init>", "()V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.b2$b, reason: from kotlin metadata */
    public static final class Companion implements CoroutineContext.Key<InterfaceC84046b2> {

        /* renamed from: d */
        public static final /* synthetic */ Companion f346706d = new Companion();
    }

    @NotNull
    /* renamed from: Y */
    InterfaceC84070g1 mo264431Y(boolean onCancelling, boolean invokeImmediately, @NotNull Function1<? super Throwable, Unit> handler);

    @NotNull
    /* renamed from: Z */
    CancellationException mo264432Z();

    /* renamed from: a */
    boolean mo264413a();

    @NotNull
    /* renamed from: c */
    Sequence<InterfaceC84046b2> mo264433c();

    /* renamed from: d */
    void mo264434d(CancellationException cause);

    boolean isCancelled();

    /* renamed from: l0 */
    Object mo264435l0(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    /* renamed from: m0 */
    InterfaceC84126u mo264436m0(@NotNull InterfaceC84134w child);

    /* renamed from: r */
    boolean mo264437r();

    boolean start();

    @NotNull
    /* renamed from: x */
    InterfaceC84070g1 mo264438x(@NotNull Function1<? super Throwable, Unit> handler);
}
