package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.InterfaceC2169k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyListBeyondBoundsModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "state", "", "beyondBoundsItemCount", "Landroidx/compose/foundation/lazy/layout/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/runtime/a;I)Landroidx/compose/foundation/lazy/layout/k;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.g */
/* loaded from: classes.dex */
public final class C2086g {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC2169k m7769a(@NotNull LazyListState lazyListState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1877443446, i15, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:26)");
        }
        boolean z14 = ((((i15 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lazyListState)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i15 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C2131h(lazyListState, i14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2131h c2131h = (C2131h) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2131h;
    }
}
