package ig2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import mf2.C52184u;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sy.LodgingPolicyDialog;

/* compiled from: UnitCategorization.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.c0 */
/* loaded from: classes19.dex */
public final class C34246c0 {

    /* renamed from: a */
    @NotNull
    public static final C34246c0 f130157a = new C34246c0();

    /* renamed from: b */
    @NotNull
    public static Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f130158b = C76975c.m241306c(570255127, false, a.f130159d);

    /* compiled from: UnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.c0$a */
    public static final class a implements Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f130159d = new a();

        /* renamed from: a */
        public final void m101965a(LodgingPolicyDialog content, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(content, "content");
            if (C3049b.m12463J()) {
                C3049b.m12472S(570255127, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.ComposableSingletons$UnitCategorizationKt.lambda-1.<anonymous> (UnitCategorization.kt:76)");
            }
            C52184u.m164180x(null, content.getPolicyContent().getLodgingDetailedTimeline(), content.getAnalyticsPayload(), interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPolicyDialog lodgingPolicyDialog, InterfaceC3048a interfaceC3048a, Integer num) {
            m101965a(lodgingPolicyDialog, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> m101964a() {
        return f130158b;
    }
}
