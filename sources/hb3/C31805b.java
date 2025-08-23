package hb3;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.InterfaceC1966l0;
import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.material.C2811s2;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSRipple.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a0\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "color", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/foundation/l0;", "b", "(JZFLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)J", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hb3.b */
/* loaded from: classes7.dex */
public final class C31805b {
    /* renamed from: a */
    public static final long m94379a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1106634639);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1106634639, i14, -1, "com.expediagroup.egds.components.core.composables.util.defaultEGDSRippleColor (EGDSRipple.kt:33)");
        }
        long jM13139i = C2654u.m10476a(interfaceC3048a, 0) ? Color.INSTANCE.m13139i() : Color.INSTANCE.m13131a();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13139i;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC1966l0 m94380b(long j14, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1140508796);
        if ((i15 & 1) != 0) {
            j14 = m94379a(interfaceC3048a, 0);
        }
        if ((i15 & 2) != 0) {
            z14 = true;
        }
        if ((i15 & 4) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1140508796, i14, -1, "com.expediagroup.egds.components.core.composables.util.rememberEGDSRipple (EGDSRipple.kt:21)");
        }
        InterfaceC2265p0 interfaceC2265p0M11178e = C2811s2.m11178e(z14, f14, j14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2265p0M11178e;
    }
}
