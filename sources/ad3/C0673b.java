package ad3;

import androidx.compose.material.C2783n2;
import androidx.compose.material.InterfaceC2778m2;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSRadioButtonColors.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0018\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u001a\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, m122960d2 = {"Lad3/b;", "", "<init>", "()V", "", "focused", "selected", "Landroidx/compose/ui/graphics/Color;", "radioColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZJLandroidx/compose/runtime/a;I)J", "Landroidx/compose/material/m2;", "i", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/m2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "defaultBorderColor", "g", "selectedBorderColor", "e", "errorColor", "d", "descriptionColor", "h", "suffixColor", PhoneLaunchActivity.TAG, "labelColor", "b", "backgroundColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ad3.b */
/* loaded from: classes7.dex */
public final class C0673b {

    /* renamed from: a */
    @NotNull
    public static final C0673b f3229a = new C0673b();

    /* renamed from: a */
    public final long m2100a(boolean z14, boolean z15, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(-1203389595);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1203389595, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.borderColor (EGDSRadioButtonColors.kt:16)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14 && z15) {
            interfaceC3048a.mo12271u(1090895596);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            j14 = colorM13116j == null ? C18516a.f60310a.m48067ym(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(1090987914);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            j14 = colorM13116j == null ? C18516a.f60310a.m46757Am(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1697764027);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return j14;
    }

    @JvmName
    /* renamed from: b */
    public final long m2101b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-248139274);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-248139274, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-backgroundColor> (EGDSRadioButtonColors.kt:66)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        long jM47885rm = colorM13116j == null ? C18516a.f60310a.m47885rm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47885rm;
    }

    @JvmName
    /* renamed from: c */
    public final long m2102c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-807099400);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-807099400, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-defaultBorderColor> (EGDSRadioButtonColors.kt:36)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
        long jM48093zm = colorM13116j == null ? C18516a.f60310a.m48093zm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM48093zm;
    }

    @JvmName
    /* renamed from: d */
    public final long m2103d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1067233176);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1067233176, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-descriptionColor> (EGDSRadioButtonColors.kt:51)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47911sm = colorM13116j == null ? C18516a.f60310a.m47911sm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47911sm;
    }

    @JvmName
    /* renamed from: e */
    public final long m2104e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1774510808);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1774510808, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-errorColor> (EGDSRadioButtonColors.kt:46)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
        long jM47937tm = colorM13116j == null ? C18516a.f60310a.m47937tm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47937tm;
    }

    @JvmName
    /* renamed from: f */
    public final long m2105f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1835517528);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1835517528, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-labelColor> (EGDSRadioButtonColors.kt:61)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47963um = colorM13116j == null ? C18516a.f60310a.m47963um(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47963um;
    }

    @JvmName
    /* renamed from: g */
    public final long m2106g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1038453308);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1038453308, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-selectedBorderColor> (EGDSRadioButtonColors.kt:41)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM48015wm = colorM13116j == null ? C18516a.f60310a.m48015wm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM48015wm;
    }

    @JvmName
    /* renamed from: h */
    public final long m2107h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(798340848);
        if (C3049b.m12463J()) {
            C3049b.m12472S(798340848, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.<get-suffixColor> (EGDSRadioButtonColors.kt:56)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47989vm = colorM13116j == null ? C18516a.f60310a.m47989vm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47989vm;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC2778m2 m2108i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1921306500);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1921306500, i14, -1, "com.expediagroup.egds.components.core.model.radioButton.EGDSRadioButtonColors.radioButtonColors (EGDSRadioButtonColors.kt:26)");
        }
        int i15 = i14 & 14;
        InterfaceC2778m2 interfaceC2778m2M11029a = C2783n2.f15121a.m11029a(m2106g(interfaceC3048a, i15), m2102c(interfaceC3048a, i15), m2102c(interfaceC3048a, i15), interfaceC3048a, C2783n2.f15122b << 9, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2778m2M11029a;
    }
}
