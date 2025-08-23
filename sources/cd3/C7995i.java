package cd3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import kotlin.EGDSShadow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: SheetUtils.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcd3/d;", "sheetStyle", "Lcd3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcd3/d;Landroidx/compose/runtime/a;I)Lcd3/g;", "", "modal", "Ll2/h;", "b", "(ZLandroidx/compose/runtime/a;II)F", "Landroidx/compose/ui/graphics/Color;", "d", "(ZLandroidx/compose/runtime/a;II)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd3.i */
/* loaded from: classes7.dex */
public final class C7995i {
    /* renamed from: a */
    public static final long m32982a(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM47200Rn;
        interfaceC3048a.mo12271u(979865374);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(979865374, i14, -1, "com.expediagroup.egds.components.core.model.sheet.sheetBackground (SheetUtils.kt:30)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1149785100);
            jM47200Rn = C18516a.f60310a.m47148Pn(interfaceC3048a, C18516a.f60311b);
        } else {
            interfaceC3048a.mo12271u(-1149783753);
            jM47200Rn = C18516a.f60310a.m47200Rn(interfaceC3048a, C18516a.f60311b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47200Rn;
    }

    /* renamed from: b */
    public static final float m32983b(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EGDSShadow eGDSShadowM48614g;
        interfaceC3048a.mo12271u(668586926);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(668586926, i14, -1, "com.expediagroup.egds.components.core.model.sheet.sheetElevation (SheetUtils.kt:22)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1584578777);
            eGDSShadowM48614g = C18526k.f60332a.m48613f(interfaceC3048a, C18526k.f60333b);
        } else {
            interfaceC3048a.mo12271u(1584580281);
            eGDSShadowM48614g = C18526k.f60332a.m48614g(interfaceC3048a, C18526k.f60333b);
        }
        float elevation = eGDSShadowM48614g.getElevation();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return elevation;
    }

    @NotNull
    /* renamed from: c */
    public static final SheetPadding m32984c(@NotNull AbstractC7990d sheetStyle, InterfaceC3048a interfaceC3048a, int i14) {
        SheetPadding sheetPadding;
        float fM48348e4;
        float fM48356f4;
        Intrinsics.checkNotNullParameter(sheetStyle, "sheetStyle");
        interfaceC3048a.mo12271u(-1458314841);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1458314841, i14, -1, "com.expediagroup.egds.components.core.model.sheet.sheetPadding (SheetUtils.kt:11)");
        }
        if (sheetStyle.getPadded()) {
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48340d4 = c18518c.m48340d4(interfaceC3048a, i15);
            if (sheetStyle instanceof AbstractC7990d.b) {
                interfaceC3048a.mo12271u(-911718483);
                fM48348e4 = c18518c.m48308Z3(interfaceC3048a, i15);
            } else {
                interfaceC3048a.mo12271u(-911716648);
                fM48348e4 = c18518c.m48348e4(interfaceC3048a, i15);
            }
            interfaceC3048a.mo12262r();
            if (sheetStyle instanceof AbstractC7990d.a) {
                interfaceC3048a.mo12271u(-911713133);
                fM48356f4 = c18518c.m48301Y3(interfaceC3048a, i15);
            } else {
                interfaceC3048a.mo12271u(-911711107);
                fM48356f4 = c18518c.m48356f4(interfaceC3048a, i15);
            }
            interfaceC3048a.mo12262r();
            sheetPadding = new SheetPadding(fM48340d4, fM48348e4, fM48356f4, c18518c.m48332c4(interfaceC3048a, i15), null);
        } else {
            float f14 = 0;
            sheetPadding = new SheetPadding(C42759h.m134762p(f14), C42759h.m134762p(f14), C42759h.m134762p(f14), C42759h.m134762p(f14), null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sheetPadding;
    }

    /* renamed from: d */
    public static final long m32985d(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1079109329);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1079109329, i14, -1, "com.expediagroup.egds.components.core.model.sheet.sheetScrimColor (SheetUtils.kt:26)");
        }
        long jM46966In = z14 ? C18516a.f60310a.m46966In(interfaceC3048a, C18516a.f60311b) : Color.INSTANCE.m13137g();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46966In;
    }
}
