package hc3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68177b;

/* compiled from: EGDSCardColors.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0011\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0013\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0012\u0010\f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Lhc3/a;", "", "<init>", "()V", "Lsb3/b;", "", "isThemeBase", "hasGradient", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsb3/b;ZZLandroidx/compose/runtime/a;II)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "headerBackgroundColor", "e", "selectedBorderColor", "b", "defaultBorderColor", "d", "headerTextColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hc3.a */
/* loaded from: classes7.dex */
public final class C31834a {

    /* renamed from: a */
    @NotNull
    public static final C31834a f119640a = new C31834a();

    /* renamed from: a */
    public final long m94471a(@NotNull EnumC68177b color, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM213910b;
        Intrinsics.checkNotNullParameter(color, "$this$color");
        interfaceC3048a.mo12271u(1870130862);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1870130862, i14, -1, "com.expediagroup.egds.components.core.model.card.EGDSCardColors.color (EGDSCardColors.kt:36)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14 || z15) {
            interfaceC3048a.mo12271u(-1785830117);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM213910b = colorM13116j == null ? color.m213910b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC68177b.f272713e) {
            interfaceC3048a.mo12271u(-1785741457);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM213910b = colorM13116j == null ? color.m213910b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC68177b.f272714f) {
            interfaceC3048a.mo12271u(-1785638165);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceContainerVariant()) : null;
            jM213910b = colorM13116j == null ? color.m213910b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC68177b.f272722n) {
            interfaceC3048a.mo12271u(-1785501269);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPrimaryContainerVariant()) : null;
            jM213910b = colorM13116j == null ? color.m213910b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1997256944);
            jM213910b = color.m213910b(interfaceC3048a, i14 & 14);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM213910b;
    }

    @JvmName
    /* renamed from: b */
    public final long m94472b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(456695053);
        if (C3049b.m12463J()) {
            C3049b.m12472S(456695053, i14, -1, "com.expediagroup.egds.components.core.model.card.EGDSCardColors.<get-defaultBorderColor> (EGDSCardColors.kt:23)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM47024L3 = colorM13116j == null ? C18516a.f60310a.m47024L3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47024L3;
    }

    @JvmName
    /* renamed from: c */
    public final long m94473c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-914918487);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-914918487, i14, -1, "com.expediagroup.egds.components.core.model.card.EGDSCardColors.<get-headerBackgroundColor> (EGDSCardColors.kt:12)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPrimary()) : null;
        long jM47050M3 = colorM13116j == null ? C18516a.f60310a.m47050M3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47050M3;
    }

    @JvmName
    /* renamed from: d */
    public final long m94474d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-600569177);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-600569177, i14, -1, "com.expediagroup.egds.components.core.model.card.EGDSCardColors.<get-headerTextColor> (EGDSCardColors.kt:29)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnPrimary()) : null;
        long jM47076N3 = colorM13116j == null ? C18516a.f60310a.m47076N3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47076N3;
    }

    @JvmName
    /* renamed from: e */
    public final long m94475e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1579301951);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1579301951, i14, -1, "com.expediagroup.egds.components.core.model.card.EGDSCardColors.<get-selectedBorderColor> (EGDSCardColors.kt:17)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM47258U3 = colorM13116j == null ? C18516a.f60310a.m47258U3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47258U3;
    }
}
