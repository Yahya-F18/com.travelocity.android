package sf3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CircleParameters.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lsf3/b;", "", "<init>", "()V", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "Lsf3/h;", "stroke", "Lsf3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJLsf3/h;Landroidx/compose/runtime/a;II)Lsf3/a;", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf3.b */
/* loaded from: classes6.dex */
public final class C68656b {

    /* renamed from: a */
    @NotNull
    public static final C68656b f275112a = new C68656b();

    /* renamed from: b */
    public static final int f275113b = 0;

    @NotNull
    /* renamed from: a */
    public final CircleParameters m214635a(float f14, long j14, StrokeParameters strokeParameters, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-968442830);
        if ((i15 & 1) != 0) {
            f14 = C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b);
        }
        float f15 = f14;
        if ((i15 & 2) != 0) {
            j14 = Color.INSTANCE.m13131a();
        }
        long j15 = j14;
        if ((i15 & 4) != 0) {
            strokeParameters = null;
        }
        StrokeParameters strokeParameters2 = strokeParameters;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-968442830, i14, -1, "com.expediagroup.egds.patterns.lodging.composables.timelineNode.CircleParametersDefaults.circleParameters (CircleParameters.kt:20)");
        }
        CircleParameters circleParameters = new CircleParameters(f15, j15, strokeParameters2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return circleParameters;
    }
}
