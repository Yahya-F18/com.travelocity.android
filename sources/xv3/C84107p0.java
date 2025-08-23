package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20908y;
import cw3.CoroutineScope;
import du3.C23268a;
import dw3.C23606b;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineScope.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aL\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b¢\u0006\u0002\b\u000bH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u00020\u0014*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001b\u0010\u001d\u001a\u00020\u0019*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/coroutines/CoroutineContext;", "context", "h", "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;)Lxv3/o0;", "b", "()Lxv3/o0;", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/CoroutineContext;)Lxv3/o0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/o0;Ljava/util/concurrent/CancellationException;)V", PhoneLaunchActivity.TAG, "(Lxv3/o0;)V", "", "g", "(Lxv3/o0;)Z", "isActive$annotations", "isActive", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.p0 */
/* loaded from: classes11.dex */
public final class C84107p0 {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC84103o0 m264714a(@NotNull CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC84046b2.INSTANCE) == null) {
            coroutineContext = coroutineContext.plus(C84061e2.m264499b(null, 1, null));
        }
        return new CoroutineScope(coroutineContext);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC84103o0 m264715b() {
        return new CoroutineScope(C84137w2.m264752b(null, 1, null).plus(C84060e1.m264496c()));
    }

    /* renamed from: c */
    public static final void m264716c(@NotNull InterfaceC84103o0 interfaceC84103o0, CancellationException cancellationException) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 != null) {
            interfaceC84046b2.mo264434d(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC84103o0).toString());
    }

    /* renamed from: d */
    public static /* synthetic */ void m264717d(InterfaceC84103o0 interfaceC84103o0, CancellationException cancellationException, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cancellationException = null;
        }
        m264716c(interfaceC84103o0, cancellationException);
    }

    /* renamed from: e */
    public static final <R> Object m264718e(@NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        C20908y c20908y = new C20908y(continuation.getF160152d(), continuation);
        Object objM69408b = C23606b.m69408b(c20908y, c20908y, function2);
        if (objM69408b == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM69408b;
    }

    /* renamed from: f */
    public static final void m264719f(@NotNull InterfaceC84103o0 interfaceC84103o0) {
        C84056d2.m264474k(interfaceC84103o0.getCoroutineContext());
    }

    /* renamed from: g */
    public static final boolean m264720g(@NotNull InterfaceC84103o0 interfaceC84103o0) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 != null) {
            return interfaceC84046b2.mo264413a();
        }
        return true;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC84103o0 m264721h(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext) {
        return new CoroutineScope(interfaceC84103o0.getCoroutineContext().plus(coroutineContext));
    }
}
