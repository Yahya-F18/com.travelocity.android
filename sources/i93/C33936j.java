package i93;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.air_app_excellence.C18373R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;

/* compiled from: EGDSTeamStepIndicatorBrandColorVertical.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"Li93/j;", "", "<init>", "()V", "Ll2/h;", "strokeWidth", "Landroidx/compose/ui/graphics/Color;", "startColor", "endColor", "startX", "", "startY", "endY", "Li93/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJLandroidx/compose/ui/graphics/Color;FFFLandroidx/compose/runtime/a;II)Li93/i;", "air-app-excellence_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i93.j */
/* loaded from: classes7.dex */
public final class C33936j {

    /* renamed from: a */
    @NotNull
    public static final C33936j f128730a = new C33936j();

    @NotNull
    /* renamed from: a */
    public final LineParameters m100952a(float f14, long j14, Color color, float f15, float f16, float f17, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1331900316);
        if ((i15 & 1) != 0) {
            f14 = C18518c.f60317a.m48388j4(interfaceC3048a, C18518c.f60318b);
        }
        if ((i15 & 2) != 0) {
            j14 = C71323b.m223039a(C18373R.color.accent__1__600, interfaceC3048a, 0);
        }
        Color color2 = (i15 & 4) != 0 ? null : color;
        float fM48516z4 = (i15 & 8) != 0 ? C18518c.f60317a.m48516z4(interfaceC3048a, C18518c.f60318b) : f15;
        float f18 = (i15 & 16) != 0 ? 0.0f : f16;
        float f19 = (i15 & 32) != 0 ? Float.POSITIVE_INFINITY : f17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1331900316, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.LineParametersDefaults.linearGradient (EGDSTeamStepIndicatorBrandColorVertical.kt:98)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Color colorM13116j = Color.m13116j(j14);
        if (color2 != null) {
            j14 = color2.getValue();
        }
        LineParameters lineParameters = new LineParameters(f14, AbstractC3154b0.Companion.m13221m(companion, C41063f.m123530q(colorM13116j, Color.m13116j(j14)), f18, f19, 0, 8, null), fM48516z4, f18, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return lineParameters;
    }
}
