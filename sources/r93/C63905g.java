package r93;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolbarButtonColors;
import o93.C57201c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import r93.AbstractC63901c;

/* compiled from: EGDSTeamToolbarColors.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0010\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u000f\u001a'\u0010\u0014\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u000b*\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "g", "(Landroidx/compose/runtime/a;I)J", "h", "i", "Lr93/f;", "toolbarType", "d", "(Lr93/f;Landroidx/compose/runtime/a;I)J", "Lr93/c;", "buttonType", "", "isEnabled", "pressed", "e", "(Lr93/c;ZZLandroidx/compose/runtime/a;I)J", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/a0;", "colors", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLnd3/a0;Landroidx/compose/runtime/a;I)J", "b", "(Lr93/c;)Z", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r93.g */
/* loaded from: classes7.dex */
public final class C63905g {
    /* renamed from: a */
    public static final long m198752a(boolean z14, boolean z15, @NotNull EGDSToolbarButtonColors colors, InterfaceC3048a interfaceC3048a, int i14) {
        long jM223039a;
        Intrinsics.checkNotNullParameter(colors, "colors");
        interfaceC3048a.mo12271u(126378465);
        if (C3049b.m12463J()) {
            C3049b.m12472S(126378465, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.getToolbarButtonColor (EGDSTeamToolbarColors.kt:98)");
        }
        if (!z14) {
            interfaceC3048a.mo12271u(397845513);
            jM223039a = C71323b.m223039a(colors.getDefault(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(397847240);
            jM223039a = C71323b.m223039a(colors.getActive(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(397848841);
            jM223039a = C71323b.m223039a(colors.getDefault(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM223039a;
    }

    /* renamed from: b */
    public static final boolean m198753b(AbstractC63901c abstractC63901c) {
        return (abstractC63901c instanceof AbstractC63901c.d) || (abstractC63901c instanceof AbstractC63901c.c);
    }

    /* renamed from: c */
    public static final long m198754c(@NotNull AbstractC63901c buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long value;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(-571027392);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-571027392, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarActionLabelColor (EGDSTeamToolbarColors.kt:85)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(m198753b(buttonType) ? eGDSColorTheme.getOnOverlay() : z15 ? eGDSColorTheme.getOnSecondaryContainer() : eGDSColorTheme.getSecondary());
        } else {
            colorM13116j = null;
        }
        if (colorM13116j == null) {
            EGDSToolbarButtonColors labelColors = buttonType.getLabelColors();
            Intrinsics.m123812g(labelColors);
            value = m198752a(z14, z15, labelColors, interfaceC3048a, ((i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (EGDSToolbarButtonColors.f217376c << 6));
        } else {
            value = colorM13116j.getValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    /* renamed from: d */
    public static final long m198755d(@NotNull AbstractC63904f toolbarType, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47149Po;
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        interfaceC3048a.mo12271u(-1879017068);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1879017068, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarBackgroundColor (EGDSTeamToolbarColors.kt:32)");
        }
        if (C57201c.m178363u(toolbarType, interfaceC3048a, i14 & 14)) {
            interfaceC3048a.mo12271u(-1827309654);
            interfaceC3048a.mo12262r();
            jM47149Po = Color.INSTANCE.m13137g();
        } else {
            if (toolbarType.getElevationType() == EnumC63902d.f254808e) {
                interfaceC3048a.mo12271u(-811921566);
                EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
                colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
                jM47149Po = colorM13116j == null ? C18516a.f60310a.m47175Qo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-811775990);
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

    /* renamed from: e */
    public static final long m198756e(@NotNull AbstractC63901c buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long secondaryContainer;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(-1369791844);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1369791844, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarButtonBackgroundColor (EGDSTeamToolbarColors.kt:54)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            if (m198753b(buttonType)) {
                secondaryContainer = Color.m13120n(eGDSColorTheme.getOverlay(), z15 ? 0.92f : 0.64f, 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                secondaryContainer = z15 ? eGDSColorTheme.getSecondaryContainer() : eGDSColorTheme.getSurfaceLowElevation();
            }
            colorM13116j = Color.m13116j(secondaryContainer);
        } else {
            colorM13116j = null;
        }
        long jM198752a = colorM13116j == null ? m198752a(z14, z15, buttonType.getBackgroundColors(), interfaceC3048a, ((i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (EGDSToolbarButtonColors.f217376c << 6)) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM198752a;
    }

    /* renamed from: f */
    public static final long m198757f(@NotNull AbstractC63901c buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(-1823955161);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1823955161, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarButtonIconColor (EGDSTeamToolbarColors.kt:69)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(m198753b(buttonType) ? eGDSColorTheme.getOnOverlay() : z15 ? eGDSColorTheme.getOnSecondaryContainer() : eGDSColorTheme.getSecondary());
        } else {
            colorM13116j = null;
        }
        long jM198752a = colorM13116j == null ? m198752a(z14, z15, buttonType.getIconColors(), interfaceC3048a, ((i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (EGDSToolbarButtonColors.f217376c << 6)) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM198752a;
    }

    /* renamed from: g */
    public static final long m198758g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1162157139);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1162157139, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarRatingIconColor (EGDSTeamToolbarColors.kt:16)");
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

    /* renamed from: h */
    public static final long m198759h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1799428348);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1799428348, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarSubtitleTextColor (EGDSTeamToolbarColors.kt:22)");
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

    /* renamed from: i */
    public static final long m198760i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(472481406);
        if (C3049b.m12463J()) {
            C3049b.m12472S(472481406, i14, -1, "com.expediagroup.egds.components.app_shell.model.toolbar.toolbarTitleTextColor (EGDSTeamToolbarColors.kt:27)");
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
