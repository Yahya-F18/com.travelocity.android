package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutSemantics.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u001aA\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/s;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/h0;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "userScrollEnabled", "reverseScrolling", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/h0;Landroidx/compose/foundation/gestures/c0;ZZLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "b", "(II)F", "canScrollForward", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIZ)F", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.i0 */
/* loaded from: classes.dex */
public final class C2166i0 {
    /* renamed from: a */
    public static final float m8079a(int i14, int i15, boolean z14) {
        return z14 ? m8080b(i14, i15) + 100 : m8080b(i14, i15);
    }

    /* renamed from: b */
    public static final float m8080b(int i14, int i15) {
        return i15 + (i14 * TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m8081c(@NotNull Modifier modifier, @NotNull Function0<? extends InterfaceC2185s> function0, @NotNull InterfaceC2164h0 interfaceC2164h0, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1070136913, i14, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutSemantics (LazyLayoutSemantics.kt:46)");
        }
        Modifier modifierThen = modifier.then(new LazyLayoutSemanticsModifier(function0, interfaceC2164h0, enumC1906c0, z14, z15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return modifierThen;
    }
}
