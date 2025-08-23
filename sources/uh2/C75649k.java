package uh2;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21571b;
import db3.C21584o;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C72578g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomToolbarButtonColors.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\f\u0010\u0007\u001a'\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\r\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Luh2/y;", "buttonType", "", "enabled", "pressed", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luh2/y;ZZLandroidx/compose/runtime/a;I)J", "Luh2/z;", "colors", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLuh2/z;Landroidx/compose/runtime/a;I)J", "d", "b", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uh2.k */
/* loaded from: classes19.dex */
public final class C75649k {
    /* renamed from: a */
    public static final long m237030a(boolean z14, boolean z15, @NotNull EGDSToolbarButtonColorScheme colors, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        interfaceC3048a.mo12271u(-2042648032);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2042648032, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.getToolbarButtonColor (CustomToolbarButtonColors.kt:30)");
        }
        long active = (z14 && z15) ? colors.getActive() : colors.getDefault();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return active;
    }

    /* renamed from: b */
    public static final long m237031b(@NotNull AbstractC75663y buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long value;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(-1166921337);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1166921337, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.toolbarActionLabelColor (CustomToolbarButtonColors.kt:59)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(buttonType.getIsOverlay() ? eGDSColorTheme.getOnOverlay() : z15 ? eGDSColorTheme.getOnSecondaryContainer() : eGDSColorTheme.getSecondary());
        } else {
            colorM13116j = null;
        }
        if (colorM13116j == null) {
            EGDSToolbarButtonColorScheme labelColors = buttonType.getLabelColors();
            Intrinsics.m123812g(labelColors);
            value = m237030a(z14, z15, labelColors, interfaceC3048a, (i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
        } else {
            value = colorM13116j.getValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    /* renamed from: c */
    public static final long m237032c(@NotNull AbstractC75663y buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        long value;
        Color colorM13116j;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(1880873899);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1880873899, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.toolbarButtonBackgroundColor (CustomToolbarButtonColors.kt:15)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        interfaceC3048a.mo12271u(1508255471);
        if (eGDSColorTheme == null) {
            colorM13116j = null;
        } else {
            interfaceC3048a.mo12271u(1508255899);
            if (buttonType.getIsOverlay()) {
                value = Color.m13120n(eGDSColorTheme.getOverlay(), z15 ? 0.92f : 0.64f, 0.0f, 0.0f, 0.0f, 14, null);
            } else if (z15) {
                value = eGDSColorTheme.getSecondaryContainer();
            } else {
                Color color = (Color) interfaceC3048a.mo12231e(C72578g.m228676j());
                value = color != null ? color.getValue() : eGDSColorTheme.getSurfaceLowElevation();
            }
            interfaceC3048a.mo12262r();
            colorM13116j = Color.m13116j(value);
        }
        interfaceC3048a.mo12262r();
        long jM237030a = colorM13116j == null ? m237030a(z14, z15, buttonType.getBackgroundColors(), interfaceC3048a, (i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM237030a;
    }

    /* renamed from: d */
    public static final long m237033d(@NotNull AbstractC75663y buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(320393152);
        if (C3049b.m12463J()) {
            C3049b.m12472S(320393152, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.toolbarButtonIconColor (CustomToolbarButtonColors.kt:43)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1947273857);
            eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a, 0);
        } else {
            interfaceC3048a.mo12271u(1947274594);
            eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        long overlay = buttonType.getIsOverlay() ? eGDSColorThemeM63419a.getOverlay() : z15 ? eGDSColorThemeM63419a.getSurface() : eGDSColorThemeM63419a.getOnSurface();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return overlay;
    }
}
