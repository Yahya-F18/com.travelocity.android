package zd3;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18525j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposeHelpers.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "", "disabledOpacity", "b", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)F", "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zd3.a */
/* loaded from: classes8.dex */
public final class C87139a {
    /* renamed from: a */
    public static final float m273454a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(132124878);
        if (C3049b.m12463J()) {
            C3049b.m12472S(132124878, i14, -1, "com.expediagroup.egds.components.flights_shopping.util.getSystemFontScale (ComposeHelpers.kt:15)");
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
    /* renamed from: b */
    public static final Modifier m273455b(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(2119203916);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2119203916, i14, -1, "com.expediagroup.egds.components.flights_shopping.util.resolveAlpha (ComposeHelpers.kt:10)");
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
