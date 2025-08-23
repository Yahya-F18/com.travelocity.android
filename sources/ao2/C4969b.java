package ao2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: OffersRecommendationSingleCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ao2.b */
/* loaded from: classes2.dex */
public final class C4969b {

    /* renamed from: a */
    @NotNull
    public static final C4969b f27103a = new C4969b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f27104b = C76975c.m241306c(939093228, false, a.f27105d);

    /* compiled from: OffersRecommendationSingleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f27105d = new a();

        /* renamed from: a */
        public final void m23623a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(939093228, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.ComposableSingletons$OffersRecommendationSingleCardKt.lambda-1.<anonymous> (OffersRecommendationSingleCard.kt:483)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23623a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m23622a() {
        return f27104b;
    }
}
