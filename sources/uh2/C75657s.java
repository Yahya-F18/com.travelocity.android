package uh2;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomToolbarHelpers.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\u0007\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000e8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0002¨\u0006\u0011"}, m122960d2 = {"", "b", "(Landroidx/compose/runtime/a;I)F", "Landroidx/compose/ui/Modifier;", "", "enabled", "disabledOpacity", "e", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "Lnd3/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Lnd3/v;", "d", "(Landroidx/compose/runtime/a;I)Z", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "iconContainerSizingHeight", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uh2.s */
/* loaded from: classes19.dex */
public final class C75657s {
    @JvmName
    /* renamed from: a */
    public static final float m237047a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-830420519);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-830420519, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.<get-iconContainerSizingHeight> (CustomToolbarHelpers.kt:62)");
        }
        float fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    /* renamed from: b */
    public static final float m237048b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2124175398);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2124175398, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.getSystemFontScale (CustomToolbarHelpers.kt:17)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    @NotNull
    /* renamed from: c */
    public static final EnumC54973v m237049c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2038458789);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2038458789, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.getToolbarMarginPageType (CustomToolbarHelpers.kt:50)");
        }
        EnumC54973v enumC54973v = m237050d(interfaceC3048a, 0) ? EnumC54973v.f217488e : EnumC54973v.f217489f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC54973v;
    }

    /* renamed from: d */
    public static final boolean m237050d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1697589958);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1697589958, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.isSmallScreenSize (CustomToolbarHelpers.kt:54)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp <= ((int) C18518c.f60317a.m48234Q(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m237051e(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(2129795236);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2129795236, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.resolveAlpha (CustomToolbarHelpers.kt:31)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }
}
