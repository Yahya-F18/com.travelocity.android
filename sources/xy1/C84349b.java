package xy1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xa3.C81911b;

/* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xy1.b */
/* loaded from: classes18.dex */
public final class C84349b {

    /* renamed from: a */
    @NotNull
    public static final C84349b f347546a = new C84349b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f347547b = C76975c.m241306c(1093142070, false, a.f347549d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f347548c = C76975c.m241306c(-979955616, false, b.f347550d);

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f347549d = new a();

        /* renamed from: a */
        public final void m265418a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1093142070, i14, -1, "com.eg.shareduicomponents.destination.recommendation.ComposableSingletons$DestinationTravelGuideRecommendationNewEntrypointKt.lambda-1.<anonymous> (DestinationTravelGuideRecommendationNewEntrypoint.kt:386)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m265418a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.b$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f347550d = new b();

        /* renamed from: a */
        public final void m265419a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-979955616, i14, -1, "com.eg.shareduicomponents.destination.recommendation.ComposableSingletons$DestinationTravelGuideRecommendationNewEntrypointKt.lambda-2.<anonymous> (DestinationTravelGuideRecommendationNewEntrypoint.kt:383)");
            }
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C84349b.f347546a.m265416a())), C3080h.m12843a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C2329e.m8720d(C18518c.f60317a.m48345e1(interfaceC3048a, C18518c.f60318b))), null, interfaceC3048a, AbstractC6422c.a.f33425b, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m265419a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m265416a() {
        return f347547b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m265417b() {
        return f347548c;
    }
}
