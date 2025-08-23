package ao2;

import a02.C0066s;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: OffersRecommendationContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ao2.a */
/* loaded from: classes2.dex */
public final class C4967a {

    /* renamed from: a */
    @NotNull
    public static final C4967a f27095a = new C4967a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f27096b = C76975c.m241306c(1562510428, false, a.f27097d);

    /* compiled from: OffersRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f27097d = new a();

        /* renamed from: a */
        public final void m23621a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1562510428, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.ComposableSingletons$OffersRecommendationContainerKt.lambda-1.<anonymous> (OffersRecommendationContainer.kt:117)");
            }
            C0066s.m193b(nh0.f196374h, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23621a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m23620a() {
        return f27096b;
    }
}
