package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20882g;
import cw3.C20888j;
import cw3.C20890k;
import kotlin.Deprecated;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: CoroutineDispatcher.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\u0004\b\u0000\u0010\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00152\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!¨\u0006$"}, m122960d2 = {"Lxv3/k0;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/ContinuationInterceptor;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "w0", "(Lkotlin/coroutines/CoroutineContext;)Z", "", "parallelism", "", "name", "z0", "(ILjava/lang/String;)Lxv3/k0;", "y0", "(I)Lxv3/k0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "t0", "T", "Lkotlin/coroutines/Continuation;", "continuation", "Q", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/Continuation;)V", "toString", "()Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.k0 */
/* loaded from: classes11.dex */
public abstract class AbstractC84087k0 extends AbstractCoroutineContextElement implements ContinuationInterceptor {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CoroutineDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lxv3/k0$a;", "Lkotlin/coroutines/AbstractCoroutineContextKey;", "Lkotlin/coroutines/ContinuationInterceptor;", "Lxv3/k0;", "<init>", "()V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @ExperimentalStdlibApi
    /* renamed from: xv3.k0$a, reason: from kotlin metadata */
    public static final class Companion extends AbstractCoroutineContextKey<ContinuationInterceptor, AbstractC84087k0> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final AbstractC84087k0 m264630d(CoroutineContext.Element element) {
            if (element instanceof AbstractC84087k0) {
                return (AbstractC84087k0) element;
            }
            return null;
        }

        public Companion() {
            super(ContinuationInterceptor.INSTANCE, new Function1() { // from class: xv3.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC84087k0.Companion.m264630d((CoroutineContext.Element) obj);
                }
            });
        }
    }

    public AbstractC84087k0() {
        super(ContinuationInterceptor.INSTANCE);
    }

    /* renamed from: C0 */
    public static /* synthetic */ AbstractC84087k0 m264627C0(AbstractC84087k0 abstractC84087k0, int i14, String str, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i15 & 2) != 0) {
            str = null;
        }
        return abstractC84087k0.mo61090z0(i14, str);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    @NotNull
    /* renamed from: Q */
    public final <T> Continuation<T> mo123649Q(@NotNull Continuation<? super T> continuation) {
        return new C20882g(this, continuation);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    /* renamed from: f */
    public final void mo123650f(@NotNull Continuation<?> continuation) {
        Intrinsics.m123813h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C20882g) continuation).m61074p();
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) ContinuationInterceptor.DefaultImpls.m123651a(this, key);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return ContinuationInterceptor.DefaultImpls.m123652b(this, key);
    }

    /* renamed from: q0 */
    public abstract void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block);

    /* renamed from: t0 */
    public void mo61089t0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        mo15152q0(context, block);
    }

    @NotNull
    public String toString() {
        return C84119s0.m264733a(this) + '@' + C84119s0.m264734b(this);
    }

    /* renamed from: w0 */
    public boolean mo61167w0(@NotNull CoroutineContext context) {
        return true;
    }

    @Deprecated
    /* renamed from: y0 */
    public /* synthetic */ AbstractC84087k0 m264628y0(int parallelism) {
        return mo61090z0(parallelism, null);
    }

    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        C20890k.m61100a(parallelism);
        return new C20888j(this, parallelism, name);
    }
}
