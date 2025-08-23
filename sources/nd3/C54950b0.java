package nd3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54967p;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;

/* compiled from: EGDSToolbarButtonColors.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0002*\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lnd3/g;", C20314k.a.f69536h, "", "pressed", "Landroidx/compose/ui/graphics/Color;", "d", "(Lnd3/g;ZLandroidx/compose/runtime/a;I)J", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/a0;", "colors", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/g;ZLnd3/a0;Landroidx/compose/runtime/a;I)J", "Lnd3/p;", "b", "(Lnd3/p;)Z", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nd3.b0 */
/* loaded from: classes7.dex */
public final class C54950b0 {
    @Deprecated
    /* renamed from: a */
    public static final long m171022a(@NotNull EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, boolean z14, @NotNull EGDSToolbarButtonColors colors, InterfaceC3048a interfaceC3048a, int i14) {
        long jM223039a;
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonAttributes, "<this>");
        Intrinsics.checkNotNullParameter(colors, "colors");
        interfaceC3048a.mo12271u(793336677);
        if (C3049b.m12463J()) {
            C3049b.m12472S(793336677, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.getColor (EGDSToolbarButtonColors.kt:102)");
        }
        if (!eGDSToolBarButtonAttributes.getIsEnabled()) {
            interfaceC3048a.mo12271u(-946216347);
            jM223039a = C71323b.m223039a(colors.getDefault(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-946214620);
            jM223039a = C71323b.m223039a(colors.getActive(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-946213019);
            jM223039a = C71323b.m223039a(colors.getDefault(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM223039a;
    }

    @Deprecated
    /* renamed from: b */
    public static final boolean m171023b(AbstractC54967p abstractC54967p) {
        return (abstractC54967p instanceof AbstractC54967p.d) || (abstractC54967p instanceof AbstractC54967p.c);
    }

    @Deprecated
    /* renamed from: c */
    public static final long m171024c(@NotNull EGDSToolBarButtonAttributes attributes, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long value;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        interfaceC3048a.mo12271u(-1863253048);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1863253048, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarActionLabelColor (EGDSToolbarButtonColors.kt:78)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(m171023b(attributes.getButtonType()) ? eGDSColorTheme.getOnOverlay() : z14 ? eGDSColorTheme.getOnSecondaryContainer() : eGDSColorTheme.getSecondary());
        } else {
            colorM13116j = null;
        }
        if (colorM13116j == null) {
            EGDSToolbarButtonColors labelColors = attributes.getButtonType().getLabelColors();
            Intrinsics.m123812g(labelColors);
            value = m171022a(attributes, z14, labelColors, interfaceC3048a, (i14 & 112) | 8);
        } else {
            value = colorM13116j.getValue();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    @Deprecated
    /* renamed from: d */
    public static final long m171025d(@NotNull EGDSToolBarButtonAttributes attributes, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long secondaryContainer;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        interfaceC3048a.mo12271u(-814622228);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-814622228, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarButtonBackgroundColor (EGDSToolbarButtonColors.kt:26)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            if (m171023b(attributes.getButtonType())) {
                secondaryContainer = Color.m13120n(eGDSColorTheme.getOverlay(), z14 ? 0.92f : 0.64f, 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                secondaryContainer = z14 ? eGDSColorTheme.getSecondaryContainer() : eGDSColorTheme.getSurfaceLowElevation();
            }
            colorM13116j = Color.m13116j(secondaryContainer);
        } else {
            colorM13116j = null;
        }
        long jM171022a = colorM13116j == null ? m171022a(attributes, z14, attributes.getButtonType().getBackgroundColors(), interfaceC3048a, (i14 & 112) | 8) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM171022a;
    }

    @Deprecated
    /* renamed from: e */
    public static final long m171026e(@NotNull EGDSToolBarButtonAttributes attributes, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        interfaceC3048a.mo12271u(644971777);
        if (C3049b.m12463J()) {
            C3049b.m12472S(644971777, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.toolbarButtonIconColor (EGDSToolbarButtonColors.kt:52)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            colorM13116j = Color.m13116j(m171023b(attributes.getButtonType()) ? eGDSColorTheme.getOnOverlay() : z14 ? eGDSColorTheme.getOnSecondaryContainer() : eGDSColorTheme.getSecondary());
        } else {
            colorM13116j = null;
        }
        long jM171022a = colorM13116j == null ? m171022a(attributes, z14, attributes.getButtonType().getIconColors(), interfaceC3048a, (i14 & 112) | 8) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM171022a;
    }
}
