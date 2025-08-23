package xv3;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lxv3/l0;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "r0", "b", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.l0 */
/* loaded from: classes11.dex */
public interface InterfaceC84091l0 extends CoroutineContext.Element {

    /* renamed from: r0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f346779d;

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.l0$a */
    public static final class a {
        /* renamed from: a */
        public static <R> R m264645a(@NotNull InterfaceC84091l0 interfaceC84091l0, R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.m123657a(interfaceC84091l0, r14, function2);
        }

        /* renamed from: b */
        public static <E extends CoroutineContext.Element> E m264646b(@NotNull InterfaceC84091l0 interfaceC84091l0, @NotNull CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.m123658b(interfaceC84091l0, key);
        }

        @NotNull
        /* renamed from: c */
        public static CoroutineContext m264647c(@NotNull InterfaceC84091l0 interfaceC84091l0, @NotNull CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.m123659c(interfaceC84091l0, key);
        }

        @NotNull
        /* renamed from: d */
        public static CoroutineContext m264648d(@NotNull InterfaceC84091l0 interfaceC84091l0, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.m123660d(interfaceC84091l0, coroutineContext);
        }
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lxv3/l0$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lxv3/l0;", "<init>", "()V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.l0$b, reason: from kotlin metadata */
    public static final class Companion implements CoroutineContext.Key<InterfaceC84091l0> {

        /* renamed from: d */
        public static final /* synthetic */ Companion f346779d = new Companion();
    }

    void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception);
}
