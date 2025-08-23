package td3;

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
import p689w1.EnumC78664a;

/* compiled from: CheckboxCustomColors.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\b8AX\u0080\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"Ltd3/a;", "", "<init>", "()V", "Lw1/a;", "state", "", "focused", "Landroidx/compose/ui/graphics/Color;", "b", "(Lw1/a;ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;Landroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "iconFillColor", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: td3.a */
/* loaded from: classes8.dex */
public final class C72194a {

    /* renamed from: a */
    @NotNull
    public static final C72194a f289521a = new C72194a();

    /* renamed from: a */
    public final long m225347a(@NotNull EnumC78664a state, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47815p4;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(423120838);
        if (C3049b.m12463J()) {
            C3049b.m12472S(423120838, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.CheckboxCustomColors.checkboxBackgroundColor (CheckboxCustomColors.kt:30)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (state != EnumC78664a.Off) {
            interfaceC3048a.mo12271u(1259286171);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM47815p4 = colorM13116j == null ? C18516a.f60310a.m47763n4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1259384379);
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
    public final long m225348b(@NotNull EnumC78664a state, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47841q4;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(-1424705436);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1424705436, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.CheckboxCustomColors.checkboxBorderColor (CheckboxCustomColors.kt:14)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(1655498644);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            jM47841q4 = colorM13116j == null ? C18516a.f60310a.m47789o4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (state != EnumC78664a.Off) {
            interfaceC3048a.mo12271u(1655609841);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM47841q4 = colorM13116j == null ? C18516a.f60310a.m47763n4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1655730741);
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
    public final long m225349c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-10274536);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-10274536, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.CheckboxCustomColors.<get-iconFillColor> (CheckboxCustomColors.kt:41)");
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
}
