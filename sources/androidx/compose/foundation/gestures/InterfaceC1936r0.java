package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TargetedFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J0\u0010\b\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/gestures/r0;", "Landroidx/compose/foundation/gestures/z;", "Landroidx/compose/foundation/gestures/h0;", "", "initialVelocity", "Lkotlin/Function1;", "", "onRemainingDistanceUpdated", "b", "(Landroidx/compose/foundation/gestures/h0;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/h0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.r0 */
/* loaded from: classes.dex */
public interface InterfaceC1936r0 extends InterfaceC1951z {
    /* renamed from: c */
    static /* synthetic */ Object m7072c(InterfaceC1936r0 interfaceC1936r0, InterfaceC1916h0 interfaceC1916h0, float f14, Continuation<? super Float> continuation) {
        return interfaceC1936r0.mo7073b(interfaceC1916h0, f14, C1938s0.f9751a, continuation);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1951z
    /* renamed from: a */
    default Object mo6942a(@NotNull InterfaceC1916h0 interfaceC1916h0, float f14, @NotNull Continuation<? super Float> continuation) {
        return m7072c(this, interfaceC1916h0, f14, continuation);
    }

    /* renamed from: b */
    Object mo7073b(@NotNull InterfaceC1916h0 interfaceC1916h0, float f14, @NotNull Function1<? super Float, Unit> function1, @NotNull Continuation<? super Float> continuation);
}
