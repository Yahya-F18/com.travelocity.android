package nd3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolbarButtonColorsV2.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\u0007\u001a'\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\u0007\u001a'\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lnd3/q;", "buttonType", "", "enabled", "pressed", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/q;ZZLandroidx/compose/runtime/a;I)J", "d", "b", "Lnd3/z;", "colors", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLnd3/z;Landroidx/compose/runtime/a;I)J", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nd3.c0 */
/* loaded from: classes7.dex */
public final class C54952c0 {
    /* renamed from: a */
    public static final long m171031a(boolean z14, boolean z15, @NotNull EGDSToolbarButtonColorScheme colors, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        interfaceC3048a.mo12271u(-207127119);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-207127119, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.getToolbarButtonColor (EGDSToolbarButtonColorsV2.kt:58)");
        }
        long active = (z14 && z15) ? colors.getActive() : colors.getDefault();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return active;
    }

    /* renamed from: b */
    public static final long m171032b(@NotNull AbstractC54968q buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long value;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(-364675222);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-364675222, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarActionLabelColor (EGDSToolbarButtonColorsV2.kt:45)");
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
            value = m171031a(z14, z15, labelColors, interfaceC3048a, (i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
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
    public static final long m171033c(@NotNull AbstractC54968q buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        long value;
        Color colorM13116j;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(854603974);
        if (C3049b.m12463J()) {
            C3049b.m12472S(854603974, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarButtonBackgroundColor (EGDSToolbarButtonColorsV2.kt:15)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        interfaceC3048a.mo12271u(311087378);
        if (eGDSColorTheme == null) {
            colorM13116j = null;
        } else {
            interfaceC3048a.mo12271u(311087806);
            if (buttonType.getIsOverlay()) {
                value = Color.m13120n(eGDSColorTheme.getOverlay(), z15 ? 0.92f : 0.64f, 0.0f, 0.0f, 0.0f, 14, null);
            } else if (z15) {
                value = eGDSColorTheme.getSecondaryContainer();
            } else {
                Color color = (Color) interfaceC3048a.mo12231e(C21585p.m63426g());
                value = color != null ? color.getValue() : eGDSColorTheme.getSurfaceLowElevation();
            }
            interfaceC3048a.mo12262r();
            colorM13116j = Color.m13116j(value);
        }
        interfaceC3048a.mo12262r();
        long jM171031a = colorM13116j == null ? m171031a(z14, z15, buttonType.getBackgroundColors(), interfaceC3048a, (i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM171031a;
    }

    /* renamed from: d */
    public static final long m171034d(@NotNull AbstractC54968q buttonType, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        interfaceC3048a.mo12271u(-1273240559);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1273240559, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarButtonIconColor (EGDSToolbarButtonColorsV2.kt:30)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(buttonType.getIsOverlay() ? eGDSColorTheme.getOnOverlay() : z15 ? eGDSColorTheme.getOnSecondaryContainer() : eGDSColorTheme.getSecondary());
        } else {
            colorM13116j = null;
        }
        long jM171031a = colorM13116j == null ? m171031a(z14, z15, buttonType.getIconColors(), interfaceC3048a, (i14 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM171031a;
    }
}
