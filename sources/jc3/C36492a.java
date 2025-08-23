package jc3;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: EGDSCheckboxColors.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"Ljc3/a;", "", "<init>", "()V", "Lw1/a;", "state", "", "focused", "Landroidx/compose/ui/graphics/Color;", "b", "(Lw1/a;ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;Landroidx/compose/runtime/a;I)J", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "labelColor", "h", "suffixColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "descriptionColor", "d", "errorColor", "g", "requiredIndicatorColor", "e", "iconFillColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jc3.a */
/* loaded from: classes7.dex */
public final class C36492a {

    /* renamed from: a */
    @NotNull
    public static final C36492a f139964a = new C36492a();

    /* renamed from: a */
    public final long m109031a(@NotNull EnumC78664a state, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47815p4;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(1103256970);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1103256970, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.checkboxBackgroundColor (EGDSCheckboxColors.kt:30)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (state != EnumC78664a.Off) {
            interfaceC3048a.mo12271u(1766419893);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM47815p4 = colorM13116j == null ? C18516a.f60310a.m47763n4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1766518101);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
            jM47815p4 = colorM13116j == null ? C18516a.f60310a.m47815p4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47815p4;
    }

    /* renamed from: b */
    public final long m109032b(@NotNull EnumC78664a state, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47841q4;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(-1581789140);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1581789140, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.checkboxBorderColor (EGDSCheckboxColors.kt:14)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-1668017234);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            jM47841q4 = colorM13116j == null ? C18516a.f60310a.m47789o4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (state != EnumC78664a.Off) {
            interfaceC3048a.mo12271u(-1667906037);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM47841q4 = colorM13116j == null ? C18516a.f60310a.m47763n4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1667785137);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
            jM47841q4 = colorM13116j == null ? C18516a.f60310a.m47841q4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47841q4;
    }

    @JvmName
    /* renamed from: c */
    public final long m109033c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-163821830);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-163821830, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.<get-descriptionColor> (EGDSCheckboxColors.kt:49)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47603h4 = colorM13116j == null ? C18516a.f60310a.m47603h4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47603h4;
    }

    @JvmName
    /* renamed from: d */
    public final long m109034d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1968084038);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1968084038, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.<get-errorColor> (EGDSCheckboxColors.kt:54)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
        long jM47630i4 = colorM13116j == null ? C18516a.f60310a.m47630i4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47630i4;
    }

    @JvmName
    /* renamed from: e */
    public final long m109035e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(734614264);
        if (C3049b.m12463J()) {
            C3049b.m12472S(734614264, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.<get-iconFillColor> (EGDSCheckboxColors.kt:63)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSecondary()) : null;
        long jM47656j4 = colorM13116j == null ? C18516a.f60310a.m47656j4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47656j4;
    }

    @JvmName
    /* renamed from: f */
    public final long m109036f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1327011898);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1327011898, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.<get-labelColor> (EGDSCheckboxColors.kt:41)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47683k4 = colorM13116j == null ? C18516a.f60310a.m47683k4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47683k4;
    }

    @JvmName
    /* renamed from: g */
    public final long m109037g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-737814470);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-737814470, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.<get-requiredIndicatorColor> (EGDSCheckboxColors.kt:58)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
        long jM47737m4 = colorM13116j == null ? C18516a.f60310a.m47737m4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47737m4;
    }

    @JvmName
    /* renamed from: h */
    public final long m109038h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(345316514);
        if (C3049b.m12463J()) {
            C3049b.m12472S(345316514, i14, -1, "com.expediagroup.egds.components.core.model.checkbox.EGDSCheckboxColors.<get-suffixColor> (EGDSCheckboxColors.kt:45)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47710l4 = colorM13116j == null ? C18516a.f60310a.m47710l4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47710l4;
    }
}
