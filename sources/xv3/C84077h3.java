package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20882g;
import cw3.C20884h;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: Yield.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.h3 */
/* loaded from: classes11.dex */
public final class C84077h3 {
    /* renamed from: a */
    public static final Object m264599a(@NotNull Continuation<? super Unit> continuation) {
        Object objM68194g;
        CoroutineContext f160152d = continuation.getContext();
        C84056d2.m264474k(f160152d);
        Continuation continuationM123666d = IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation);
        C20882g c20882g = continuationM123666d instanceof C20882g ? (C20882g) continuationM123666d : null;
        if (c20882g == null) {
            objM68194g = Unit.f159932a;
        } else {
            if (c20882g.dispatcher.mo61167w0(f160152d)) {
                c20882g.m61070k(f160152d, Unit.f159932a);
            } else {
                C84072g3 c84072g3 = new C84072g3();
                CoroutineContext coroutineContextPlus = f160152d.plus(c84072g3);
                Unit unit = Unit.f159932a;
                c20882g.m61070k(coroutineContextPlus, unit);
                objM68194g = (!c84072g3.dispatcherWasUnconfined || C20884h.m61078c(c20882g)) ? C23268a.m68194g() : unit;
            }
            objM68194g = C23268a.m68194g();
        }
        if (objM68194g == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM68194g == C23268a.m68194g() ? objM68194g : Unit.f159932a;
    }
}
