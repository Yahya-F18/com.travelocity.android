package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C1920j0;
import androidx.compose.foundation.gestures.C1922k0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1915h;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.EnumC42771t;

/* compiled from: ScrollingContainer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/n0;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "reverseScrolling", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "La0/l;", "interactionSource", "Landroidx/compose/foundation/gestures/h;", "bringIntoViewSpec", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/c0;ZZLandroidx/compose/foundation/gestures/z;La0/l;Landroidx/compose/foundation/gestures/h;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.n1 */
/* loaded from: classes.dex */
public final class C2260n1 {
    @NotNull
    /* renamed from: a */
    public static final Modifier m8486a(@NotNull Modifier modifier, @NotNull InterfaceC1928n0 interfaceC1928n0, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, InterfaceC0016l interfaceC0016l, InterfaceC1915h interfaceC1915h, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC1915h interfaceC1915h2 = (i15 & 64) != 0 ? null : interfaceC1915h;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1677817431, i14, -1, "androidx.compose.foundation.scrollingContainer (ScrollingContainer.kt:40)");
        }
        C1920j0 c1920j0 = C1920j0.f9366a;
        InterfaceC1870b1 interfaceC1870b1M6924b = c1920j0.m6924b(interfaceC3048a, 6);
        Modifier modifierM6934f = C1922k0.m6934f(C1873c1.m6739a(C2317s.m8673a(modifier, enumC1906c0), interfaceC1870b1M6924b), interfaceC1928n0, enumC1906c0, interfaceC1870b1M6924b, z14, c1920j0.m6925c((EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m()), enumC1906c0, z15), interfaceC1951z, interfaceC0016l, interfaceC1915h2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return modifierM6934f;
    }
}
