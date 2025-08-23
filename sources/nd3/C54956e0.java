package nd3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import gb3.C29277f;
import gb3.C29278g;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolbarColors.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "d", "e", "Lnd3/y;", "toolbarType", "b", "(Lnd3/y;Landroidx/compose/runtime/a;I)J", "Lnd3/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/x;Landroidx/compose/runtime/a;I)J", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nd3.e0 */
/* loaded from: classes7.dex */
public final class C54956e0 {
    @Deprecated
    /* renamed from: a */
    public static final long m171045a(@NotNull EnumC54975x toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47149Po;
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(457288901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(457288901, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarBackgroundColor (EGDSToolbarColors.kt:45)");
        }
        if (C29277f.m87149e(toolbarType, interfaceC3048a, i14 & 14)) {
            interfaceC3048a.mo12271u(454471451);
            interfaceC3048a.mo12262r();
            jM47149Po = Color.INSTANCE.m13137g();
        } else {
            if (toolbarType.getElevationType() == EnumC54969r.f217465f) {
                interfaceC3048a.mo12271u(1203812450);
                EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceMediumElevation()) : null;
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47175Qo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1203972441);
                EGDSColorTheme eGDSColorTheme2 = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                colorM13116j = eGDSColorTheme2 != null ? Color.m13116j(eGDSColorTheme2.getSurface()) : null;
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47149Po;
    }

    /* renamed from: b */
    public static final long m171046b(@NotNull AbstractC54976y toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47149Po;
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-619206084);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-619206084, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarBackgroundColor (EGDSToolbarColors.kt:24)");
        }
        if (C29278g.m87157h(toolbarType, interfaceC3048a, i14 & 14)) {
            interfaceC3048a.mo12271u(454445019);
            interfaceC3048a.mo12262r();
            jM47149Po = Color.INSTANCE.m13137g();
        } else {
            Color colorM13116j = null;
            if (toolbarType.getElevationType() == EnumC54970s.f217470e) {
                interfaceC3048a.mo12271u(1202996747);
                Color color = (Color) interfaceC3048a.mo12231e(C21585p.m63426g());
                interfaceC3048a.mo12271u(454448706);
                if (color == null) {
                    EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                    if (eGDSColorTheme != null) {
                        colorM13116j = Color.m13116j(eGDSColorTheme.getSurface());
                    }
                } else {
                    colorM13116j = color;
                }
                interfaceC3048a.mo12262r();
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47175Qo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1203179027);
                Color color2 = (Color) interfaceC3048a.mo12231e(C21585p.m63426g());
                interfaceC3048a.mo12271u(454454594);
                if (color2 == null) {
                    EGDSColorTheme eGDSColorTheme2 = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                    if (eGDSColorTheme2 != null) {
                        colorM13116j = Color.m13116j(eGDSColorTheme2.getSurface());
                    }
                } else {
                    colorM13116j = color2;
                }
                interfaceC3048a.mo12262r();
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47149Po;
    }

    /* renamed from: c */
    public static final long m171047c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-947531767);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-947531767, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarRatingIconColor (EGDSToolbarColors.kt:11)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
        long jM46783Bm = colorM13116j == null ? C18516a.f60310a.m46783Bm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46783Bm;
    }

    /* renamed from: d */
    public static final long m171048d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1753811512);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1753811512, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarSubtitleTextColor (EGDSToolbarColors.kt:16)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurfaceVariant()) : null;
        long jM47305Vo = colorM13116j == null ? C18516a.f60310a.m47305Vo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47305Vo;
    }

    /* renamed from: e */
    public static final long m171049e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1266762110);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1266762110, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarTitleTextColor (EGDSToolbarColors.kt:20)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47331Wo = colorM13116j == null ? C18516a.f60310a.m47331Wo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47331Wo;
    }
}
