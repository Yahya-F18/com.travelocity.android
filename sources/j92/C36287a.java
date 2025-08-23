package j92;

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

/* compiled from: InsurtechEGDSRadioButtonColors.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001d"}, m122960d2 = {"Lj92/a;", "", "<init>", "()V", "", "focused", "selected", "Landroidx/compose/ui/graphics/Color;", "radioColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZJLandroidx/compose/runtime/a;I)J", "Landroidx/compose/material/m2;", "i", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/m2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "defaultBorderColor", "g", "selectedBorderColor", "e", "errorColor", "d", "descriptionColor", "h", "suffixColor", PhoneLaunchActivity.TAG, "labelColor", "b", "backgroundColor", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j92.a */
/* loaded from: classes19.dex */
public final class C36287a {

    /* renamed from: a */
    @NotNull
    public static final C36287a f139257a = new C36287a();

    /* renamed from: a */
    public final long m108507a(boolean z14, boolean z15, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        interfaceC3048a.mo12271u(-1790588633);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1790588633, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.borderColor (InsurtechEGDSRadioButtonColors.kt:15)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14 && z15) {
            interfaceC3048a.mo12271u(-897237819);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            j14 = colorM13116j == null ? C18516a.f60310a.m48067ym(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-897129133);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            j14 = colorM13116j == null ? C18516a.f60310a.m46757Am(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(525252562);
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
    public final long m108508b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-71270984);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-71270984, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-backgroundColor> (InsurtechEGDSRadioButtonColors.kt:67)");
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
    public final long m108509c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-207672390);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-207672390, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-defaultBorderColor> (InsurtechEGDSRadioButtonColors.kt:37)");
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
    public final long m108510d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1442056358);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1442056358, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-descriptionColor> (InsurtechEGDSRadioButtonColors.kt:52)");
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
    public final long m108511e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2048546150);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2048546150, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-errorColor> (InsurtechEGDSRadioButtonColors.kt:47)");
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
    public final long m108512f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-95318502);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-95318502, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-labelColor> (InsurtechEGDSRadioButtonColors.kt:62)");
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
    public final long m108513g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-781195898);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-781195898, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-selectedBorderColor> (InsurtechEGDSRadioButtonColors.kt:42)");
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
    public final long m108514h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-411349326);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-411349326, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.<get-suffixColor> (InsurtechEGDSRadioButtonColors.kt:57)");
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
    public final InterfaceC2778m2 m108515i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1110716478);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1110716478, i14, -1, "com.eg.shareduicomponents.insurtech.common.radiogroup.InsurtechEGDSRadioButtonColors.radioButtonColors (InsurtechEGDSRadioButtonColors.kt:27)");
        }
        int i15 = i14 & 14;
        InterfaceC2778m2 interfaceC2778m2M11029a = C2783n2.f15121a.m11029a(m108513g(interfaceC3048a, i15), m108509c(interfaceC3048a, i15), m108509c(interfaceC3048a, i15), interfaceC3048a, C2783n2.f15122b << 9, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2778m2M11029a;
    }
}
