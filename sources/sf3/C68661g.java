package sf3;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: LineParameters.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsf3/g;", "", "<init>", "()V", "Ll2/h;", "strokeWidth", "Landroidx/compose/ui/graphics/Color;", "startColor", "endColor", "", "startY", "endY", "Lsf3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJLandroidx/compose/ui/graphics/Color;FFLandroidx/compose/runtime/a;II)Lsf3/f;", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf3.g */
/* loaded from: classes6.dex */
public final class C68661g {

    /* renamed from: a */
    @NotNull
    public static final C68661g f275126a = new C68661g();

    /* renamed from: b */
    public static final int f275127b = 0;

    @NotNull
    /* renamed from: a */
    public final LineParameters m214645a(float f14, long j14, Color color, float f15, float f16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(153356218);
        if ((i15 & 1) != 0) {
            f14 = C18518c.f60317a.m48326b6(interfaceC3048a, C18518c.f60318b);
        }
        if ((i15 & 2) != 0) {
            j14 = Color.INSTANCE.m13131a();
        }
        Color color2 = (i15 & 4) != 0 ? null : color;
        float f17 = (i15 & 8) != 0 ? 0.0f : f15;
        float f18 = (i15 & 16) != 0 ? Float.POSITIVE_INFINITY : f16;
        if (C3049b.m12463J()) {
            C3049b.m12472S(153356218, i14, -1, "com.expediagroup.egds.patterns.lodging.composables.timelineNode.LineParametersDefaults.linearGradient (LineParameters.kt:22)");
        }
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Color colorM13116j = Color.m13116j(j14);
        if (color2 != null) {
            j14 = color2.getValue();
        }
        LineParameters lineParameters = new LineParameters(f14, AbstractC3154b0.Companion.m13221m(companion, C41063f.m123530q(colorM13116j, Color.m13116j(j14)), f17, f18, 0, 8, null), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return lineParameters;
    }
}
