package ya3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSeatMapButtonColors.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00068AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"Lya3/a;", "", "<init>", "()V", "", "confirmed", "Landroidx/compose/ui/graphics/Color;", "d", "(ZLandroidx/compose/runtime/a;I)J", "checked", "b", "(ZZLandroidx/compose/runtime/a;II)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "seatIconColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ya3.a */
/* loaded from: classes7.dex */
public final class C85173a {

    /* renamed from: a */
    @NotNull
    public static final C85173a f350593a = new C85173a();

    /* renamed from: a */
    public final long m267768a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47018Kn;
        interfaceC3048a.mo12271u(1971838135);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1971838135, i14, -1, "com.expediagroup.egds.components.core.composables.seatmap.EGDSSeatMapButtonColors.backgroundColor (EGDSSeatMapButtonColors.kt:40)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(497537618);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseSurface()) : null;
            jM47018Kn = colorM13116j == null ? C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(497668438);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM47018Kn = colorM13116j == null ? C18516a.f60310a.m47018Kn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47018Kn;
    }

    /* renamed from: b */
    public final long m267769b(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM47044Ln;
        interfaceC3048a.mo12271u(-1874049707);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1874049707, i14, -1, "com.expediagroup.egds.components.core.composables.seatmap.EGDSSeatMapButtonColors.borderColor (EGDSSeatMapButtonColors.kt:20)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(308417392);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseSurface()) : null;
            jM47044Ln = colorM13116j == null ? C18516a.f60310a.m47070Mn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(308584420);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseSurface()) : null;
            jM47044Ln = colorM13116j == null ? C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(308711768);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
            jM47044Ln = colorM13116j == null ? C18516a.f60310a.m47044Ln(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47044Ln;
    }

    @JvmName
    /* renamed from: c */
    public final long m267770c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-824831075);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-824831075, i14, -1, "com.expediagroup.egds.components.core.composables.seatmap.EGDSSeatMapButtonColors.<get-seatIconColor> (EGDSSeatMapButtonColors.kt:53)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47391Z6 = colorM13116j == null ? C18516a.f60310a.m47391Z6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47391Z6;
    }

    /* renamed from: d */
    public final long m267771d(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46993Jo;
        interfaceC3048a.mo12271u(-13898958);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-13898958, i14, -1, "com.expediagroup.egds.components.core.composables.seatmap.EGDSSeatMapButtonColors.seatLabelColor (EGDSSeatMapButtonColors.kt:10)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(97786370);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46837Do(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(97864552);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46993Jo = colorM13116j == null ? C18516a.f60310a.m46993Jo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46993Jo;
    }
}
