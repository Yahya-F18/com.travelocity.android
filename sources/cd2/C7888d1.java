package cd2;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import rz2.C66903q;

/* compiled from: LodgingSRPPaddingProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\n\u0010\u0002\u001a\u000f\u0010\u000b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\u0002\u001a\u000f\u0010\f\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\b\u001a\u000f\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\b\u001a\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0018\u0010\u0002\u001a\u000f\u0010\u0019\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0019\u0010\u0002\u001a\u000f\u0010\u001a\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u001a\u0010\u0002\u001a\u001b\u0010\u001c\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0012*\u00020\u0012H\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/layout/f1;", "o", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Lkotlin/Pair;", "Ll2/h;", "n", "(Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "p", "(Landroidx/compose/runtime/a;I)F", "k", "m", "l", "j", "i", "", "isAppShellSRPCard", "h", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Landroidx/compose/ui/Modifier;", "w", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "x", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "g", PhoneLaunchActivity.TAG, "e", "horizontal", "q", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "t", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.d1 */
/* loaded from: classes19.dex */
public final class C7888d1 {
    @NotNull
    /* renamed from: e */
    public static final InterfaceC2006f1 m32369e(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(-1460234245);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1460234245, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.calculateCheckIconPaddingForAppShell (LodgingSRPPaddingProvider.kt:241)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-1962497717);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            interfaceC2006f1M7338a = C1998d1.m7342e(c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 4, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1045077590);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC2006f1 m32370f(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(-172915914);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-172915914, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.calculateSaveIconPaddingForAppShell (LodgingSRPPaddingProvider.kt:229)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-127098930);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            interfaceC2006f1M7338a = C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 1, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1658473269);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC2006f1 m32371g(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(157602513);
        if (C3049b.m12463J()) {
            C3049b.m12472S(157602513, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getAppShellPadding (LodgingSRPPaddingProvider.kt:218)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-888831354);
            C7876b c7876b = C7876b.f40408a;
            interfaceC2006f1M7338a = C1998d1.m7339b(c7876b.m32354a(interfaceC3048a, 6), c7876b.m32355b(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-859950816);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC2006f1 m32372h(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(1144942675);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1144942675, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getCarouselCardContentPadding (LodgingSRPPaddingProvider.kt:187)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1701261833);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
            interfaceC2006f1M7338a = C1998d1.m7341d(c18518c.m48461s5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48461s5(interfaceC3048a, i15), fM48461s5);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-914945360);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* renamed from: i */
    public static final float m32373i(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48120B5;
        interfaceC3048a.mo12271u(-1541412332);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1541412332, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getCarouselHeaderSpacing (LodgingSRPPaddingProvider.kt:181)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-280193982);
            fM48120B5 = C7876b.f40408a.m32355b(interfaceC3048a, 6);
        } else {
            interfaceC3048a.mo12271u(-280192902);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48120B5;
    }

    /* renamed from: j */
    public static final float m32374j(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48120B5;
        interfaceC3048a.mo12271u(-1826739837);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1826739837, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getCarouselTabsSpacing (LodgingSRPPaddingProvider.kt:175)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-235881871);
            fM48120B5 = C7876b.f40408a.m32355b(interfaceC3048a, 6);
        } else {
            interfaceC3048a.mo12271u(-235880791);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48120B5;
    }

    /* renamed from: k */
    public static final float m32375k(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48461s5;
        interfaceC3048a.mo12271u(-588955285);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-588955285, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getHorizontalPadding (LodgingSRPPaddingProvider.kt:115)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(581204571);
            fM48461s5 = C7876b.f40408a.m32354a(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(581206065);
            fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48461s5;
    }

    @NotNull
    /* renamed from: l */
    public static final InterfaceC2006f1 m32376l(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7341d;
        interfaceC3048a.mo12271u(404396359);
        if (C3049b.m12463J()) {
            C3049b.m12472S(404396359, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getLodgingCarouselContainerPadding (LodgingSRPPaddingProvider.kt:155)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-636253434);
            C7876b c7876b = C7876b.f40408a;
            interfaceC2006f1M7341d = C1998d1.m7341d(c7876b.m32354a(interfaceC3048a, 6), c7876b.m32355b(interfaceC3048a, 6), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), c7876b.m32355b(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-636005713);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7341d;
    }

    @NotNull
    /* renamed from: m */
    public static final InterfaceC2006f1 m32377m(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7341d;
        interfaceC3048a.mo12271u(862083196);
        if (C3049b.m12463J()) {
            C3049b.m12472S(862083196, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getNestedCarouselContainerPadding (LodgingSRPPaddingProvider.kt:137)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(375289431);
            C7876b c7876b = C7876b.f40408a;
            interfaceC2006f1M7341d = C1998d1.m7339b(c7876b.m32354a(interfaceC3048a, 6), c7876b.m32355b(interfaceC3048a, 6));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(375454506);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7341d;
    }

    @NotNull
    /* renamed from: n */
    public static final Pair<C42759h, C42759h> m32378n(InterfaceC3048a interfaceC3048a, int i14) {
        Pair<C42759h, C42759h> pair;
        interfaceC3048a.mo12271u(88097178);
        if (C3049b.m12463J()) {
            C3049b.m12472S(88097178, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getPaddingForLodgingCompactCardAppShell (LodgingSRPPaddingProvider.kt:97)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209717P())).booleanValue()) {
            interfaceC3048a.mo12271u(1167011956);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            pair = new Pair<>(C42759h.m134760k(c18518c.m48493w5(interfaceC3048a, i15)), C42759h.m134760k(c18518c.m48144E5(interfaceC3048a, i15)));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1167014067);
            C18518c c18518c2 = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            pair = new Pair<>(C42759h.m134760k(c18518c2.m48144E5(interfaceC3048a, i16)), C42759h.m134760k(c18518c2.m48128C5(interfaceC3048a, i16)));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    @NotNull
    /* renamed from: o */
    public static final InterfaceC2006f1 m32379o(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        interfaceC3048a.mo12271u(-1651678616);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1651678616, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getPaddingForMessagingCardAppShell (LodgingSRPPaddingProvider.kt:86)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(-1395367145);
            interfaceC2006f1M7338a = C1998d1.m7339b(m32375k(interfaceC3048a, 0), m32380p(interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1707575479);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    /* renamed from: p */
    public static final float m32380p(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48461s5;
        interfaceC3048a.mo12271u(835779289);
        if (C3049b.m12463J()) {
            C3049b.m12472S(835779289, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getVerticalPadding (LodgingSRPPaddingProvider.kt:106)");
        }
        if (((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            interfaceC3048a.mo12271u(67170311);
            fM48461s5 = C7876b.f40408a.m32355b(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(67171743);
            fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48461s5;
    }

    @NotNull
    /* renamed from: q */
    public static final Modifier m32381q(@NotNull Modifier ignoreHorizontalParentPadding, final float f14) {
        Intrinsics.checkNotNullParameter(ignoreHorizontalParentPadding, "$this$ignoreHorizontalParentPadding");
        return C3303e0.m14041a(ignoreHorizontalParentPadding, new Function3() { // from class: cd2.z0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C7888d1.m32382r(f14, (InterfaceC3327m0) obj, (InterfaceC3318j0) obj2, (C42753b) obj3);
            }
        });
    }

    /* renamed from: r */
    public static final InterfaceC3324l0 m32382r(float f14, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(c42753b.getValue(), 0, C42753b.m134727l(c42753b.getValue()) + (layout.mo6757S0(f14) * 2), 0, 0, 13, null));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: cd2.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7888d1.m32383s(abstractC3298c1Mo14089Y0, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: s */
    public static final Unit m32383s(AbstractC3298c1 abstractC3298c1, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: t */
    public static final Modifier m32384t(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(267539866);
        if (C3049b.m12463J()) {
            C3049b.m12472S(267539866, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.setScreenWideIgnoringPaddings (LodgingSRPPaddingProvider.kt:263)");
        }
        final float fMo6765w1 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp));
        interfaceC3048a.mo12271u(203845764);
        boolean zMo12277w = interfaceC3048a.mo12277w(fMo6765w1);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function3() { // from class: cd2.b1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C7888d1.m32385u(fMo6765w1, (InterfaceC3327m0) obj, (InterfaceC3318j0) obj2, (C42753b) obj3);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM14041a = C3303e0.m14041a(modifier, (Function3) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM14041a;
    }

    /* renamed from: u */
    public static final InterfaceC3324l0 m32385u(float f14, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(c42753b.getValue(), 0, (int) f14, 0, 0, 13, null));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: cd2.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7888d1.m32386v(abstractC3298c1Mo14089Y0, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: v */
    public static final Unit m32386v(AbstractC3298c1 abstractC3298c1, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: w */
    public static final Modifier m32387w(@NotNull Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(-1443551169);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1443551169, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.withConditionalPadding (LodgingSRPPaddingProvider.kt:199)");
        }
        if (!z14) {
            modifier = m32381q(modifier, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    @NotNull
    /* renamed from: x */
    public static final Modifier m32388x(@NotNull Modifier withConditionalPadding, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(withConditionalPadding, "$this$withConditionalPadding");
        interfaceC3048a.mo12271u(-845420097);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-845420097, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.withConditionalPadding (LodgingSRPPaddingProvider.kt:208)");
        }
        if (!((Boolean) interfaceC3048a.mo12231e(C66903q.m209716O())).booleanValue()) {
            withConditionalPadding = m32381q(withConditionalPadding, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return withConditionalPadding;
    }
}
