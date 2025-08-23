package kotlin;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: MonotonicFrameClock.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010J9\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00028\u00000\u0003H¦@¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, m122960d2 = {"Ln0/w0;", "Lkotlin/coroutines/CoroutineContext$Element;", "R", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeNanos", "onFrame", "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", Element.JSON_PROPERTY_KEY, "q0", "b", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.w0 */
/* loaded from: classes.dex */
public interface InterfaceC53507w0 extends CoroutineContext.Element {

    /* renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f214293d;

    /* compiled from: MonotonicFrameClock.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n0.w0$a */
    public static final class a {
        /* renamed from: a */
        public static <R> R m167670a(@NotNull InterfaceC53507w0 interfaceC53507w0, R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.m123657a(interfaceC53507w0, r14, function2);
        }

        /* renamed from: b */
        public static <E extends CoroutineContext.Element> E m167671b(@NotNull InterfaceC53507w0 interfaceC53507w0, @NotNull CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.m123658b(interfaceC53507w0, key);
        }

        @NotNull
        /* renamed from: c */
        public static CoroutineContext m167672c(@NotNull InterfaceC53507w0 interfaceC53507w0, @NotNull CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.m123659c(interfaceC53507w0, key);
        }

        @NotNull
        /* renamed from: d */
        public static CoroutineContext m167673d(@NotNull InterfaceC53507w0 interfaceC53507w0, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.m123660d(interfaceC53507w0, coroutineContext);
        }
    }

    /* compiled from: MonotonicFrameClock.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Ln0/w0$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Ln0/w0;", "<init>", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n0.w0$b, reason: from kotlin metadata */
    public static final class Companion implements CoroutineContext.Key<InterfaceC53507w0> {

        /* renamed from: d */
        public static final /* synthetic */ Companion f214293d = new Companion();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    default CoroutineContext.Key<?> getKey() {
        return INSTANCE;
    }

    /* renamed from: m */
    <R> Object mo15177m(@NotNull Function1<? super Long, ? extends R> function1, @NotNull Continuation<? super R> continuation);
}
