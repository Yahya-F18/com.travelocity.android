package z93;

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

/* compiled from: EGDSCardColorsCheckout.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0011\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Lz93/d;", "", "<init>", "()V", "Lz93/b;", "", "isThemeBase", "hasGradient", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz93/b;ZZLandroidx/compose/runtime/a;II)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "headerBackgroundColor", "d", "selectedBorderColor", "b", "defaultBorderColor", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z93.d */
/* loaded from: classes7.dex */
public final class C86968d {

    /* renamed from: a */
    @NotNull
    public static final C86968d f359246a = new C86968d();

    /* renamed from: a */
    public final long m272959a(@NotNull EnumC86966b color, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM272956b;
        Intrinsics.checkNotNullParameter(color, "$this$color");
        interfaceC3048a.mo12271u(-1430492764);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1430492764, i14, -1, "com.expediagroup.egds.components.checkout.models.card.EGDSCardColorsCheckout.color (EGDSCardColorsCheckout.kt:35)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14 || z15) {
            interfaceC3048a.mo12271u(-2134397345);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM272956b = colorM13116j == null ? color.m272956b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC86966b.f359224e) {
            interfaceC3048a.mo12271u(-2134300749);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM272956b = colorM13116j == null ? color.m272956b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC86966b.f359225f) {
            interfaceC3048a.mo12271u(-2134189521);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceContainerVariant()) : null;
            jM272956b = colorM13116j == null ? color.m272956b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC86966b.f359233n) {
            interfaceC3048a.mo12271u(-2134044689);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getPrimaryContainerVariant()) : null;
            jM272956b = colorM13116j == null ? color.m272956b(interfaceC3048a, i14 & 14) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (color == EnumC86966b.f359234o) {
            interfaceC3048a.mo12271u(-2133931818);
            jM272956b = eGDSColorTheme.getPositiveContainer();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1869949524);
            jM272956b = color.m272956b(interfaceC3048a, i14 & 14);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM272956b;
    }

    @JvmName
    /* renamed from: b */
    public final long m272960b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1723680191);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1723680191, i14, -1, "com.expediagroup.egds.components.checkout.models.card.EGDSCardColorsCheckout.<get-defaultBorderColor> (EGDSCardColorsCheckout.kt:22)");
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
    public final long m272961c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1857939619);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1857939619, i14, -1, "com.expediagroup.egds.components.checkout.models.card.EGDSCardColorsCheckout.<get-headerBackgroundColor> (EGDSCardColorsCheckout.kt:11)");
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
    public final long m272962d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1492326283);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1492326283, i14, -1, "com.expediagroup.egds.components.checkout.models.card.EGDSCardColorsCheckout.<get-selectedBorderColor> (EGDSCardColorsCheckout.kt:16)");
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
