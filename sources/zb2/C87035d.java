package zb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import jc2.C36490a;
import kotlin.C20502s;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.AbstractC74583o;

/* compiled from: PricingCoachMarkConfig.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "splitViewEnabled", "coachMarkArrowIsBelow", "isCoachMarkAnimationsEnabled", "", "b", "(ZZZLandroidx/compose/runtime/a;I)I", "Lzb2/i0;", "tnlFields", "isSRP", "Lzb2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzb2/i0;ZLandroidx/compose/runtime/a;I)Lzb2/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zb2.d */
/* loaded from: classes19.dex */
public final class C87035d {
    @NotNull
    /* renamed from: a */
    public static final EnumC87033c m273126a(PricingCoachMarkTnlFields pricingCoachMarkTnlFields, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1250849887);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1250849887, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.getCoachMarkArrowLocation (PricingCoachMarkConfig.kt:54)");
        }
        EnumC87033c arrowLocation = (pricingCoachMarkTnlFields != null ? pricingCoachMarkTnlFields.getArrowLocation() : null) != null ? pricingCoachMarkTnlFields.getArrowLocation() : z14 ? EnumC87033c.f359816e : (z14 || !C36490a.m109015l((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()))) ? EnumC87033c.f359817f : EnumC87033c.f359818g;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrowLocation;
    }

    /* renamed from: b */
    public static final int m273127b(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-290286395);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-290286395, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.getSrpCoachMarkTopPaddingOffset (PricingCoachMarkConfig.kt:43)");
        }
        int iM59797d = 0;
        if (z14) {
            interfaceC3048a.mo12271u(792137888);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(995386182);
            iM59797d = (int) C20502s.m59797d(C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(995388614);
            iM59797d = (int) C20502s.m59797d(C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b), null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(995390278);
            iM59797d = (int) C20502s.m59797d(C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b), null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iM59797d;
    }
}
