package cd3;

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

/* compiled from: SheetColors.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lcd3/e;", "", "<init>", "()V", "", "modal", "isBaseTheme", "hasGradient", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZLandroidx/compose/runtime/a;I)J", "g", "(ZLandroidx/compose/runtime/a;I)J", "b", "(Landroidx/compose/runtime/a;I)J", "centeredSheetBackgroundColor", PhoneLaunchActivity.TAG, "standardFullSheetBackgroundColor", "d", "overlayFullSheetBackgroundColor", "e", "popoverSheetBackgroundColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "grabberColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd3.e */
/* loaded from: classes7.dex */
public final class C7991e {

    /* renamed from: a */
    @NotNull
    public static final C7991e f41064a = new C7991e();

    /* renamed from: a */
    public final long m32954a(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        long jM32982a;
        Color colorM13116j;
        interfaceC3048a.mo12271u(-613222622);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-613222622, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.bottomSheetBackgroundColor (SheetColors.kt:38)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z16) {
            interfaceC3048a.mo12271u(291179816);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM32982a = colorM13116j == null ? C7995i.m32982a(z14, interfaceC3048a, i14 & 14, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(291247272);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM32982a = colorM13116j == null ? C7995i.m32982a(z14, interfaceC3048a, i14 & 14, 0) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (eGDSColorTheme != null) {
            interfaceC3048a.mo12271u(840681480);
            interfaceC3048a.mo12262r();
            jM32982a = eGDSColorTheme.getSurfaceMediumElevation();
        } else {
            interfaceC3048a.mo12271u(840682856);
            jM32982a = C7995i.m32982a(z14, interfaceC3048a, i14 & 14, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM32982a;
    }

    @JvmName
    /* renamed from: b */
    public final long m32955b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1282461866);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1282461866, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.<get-centeredSheetBackgroundColor> (SheetColors.kt:11)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceHighElevation()) : null;
        long jM47148Pn = colorM13116j == null ? C18516a.f60310a.m47148Pn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47148Pn;
    }

    @JvmName
    /* renamed from: c */
    public final long m32956c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1912933270);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1912933270, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.<get-grabberColor> (SheetColors.kt:31)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM47307W0 = colorM13116j == null ? C18516a.f60310a.m47307W0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47307W0;
    }

    @JvmName
    /* renamed from: d */
    public final long m32957d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1814939048);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1814939048, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.<get-overlayFullSheetBackgroundColor> (SheetColors.kt:21)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOverlay()) : null;
        long jM47174Qn = colorM13116j == null ? C18516a.f60310a.m47174Qn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47174Qn;
    }

    @JvmName
    /* renamed from: e */
    public final long m32958e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2116419980);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2116419980, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.<get-popoverSheetBackgroundColor> (SheetColors.kt:26)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceHighElevation()) : null;
        long jM47200Rn = colorM13116j == null ? C18516a.f60310a.m47200Rn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47200Rn;
    }

    @JvmName
    /* renamed from: f */
    public final long m32959f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-34353494);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-34353494, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.<get-standardFullSheetBackgroundColor> (SheetColors.kt:16)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        long jM47200Rn = colorM13116j == null ? C18516a.f60310a.m47200Rn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47200Rn;
    }

    /* renamed from: g */
    public final long m32960g(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-698076138);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-698076138, i14, -1, "com.expediagroup.egds.components.core.model.sheet.SheetColors.sideSheetBackgroundColor (SheetColors.kt:50)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceHighElevation()) : null;
        long jM32982a = colorM13116j == null ? C7995i.m32982a(z14, interfaceC3048a, i14 & 14, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM32982a;
    }
}
