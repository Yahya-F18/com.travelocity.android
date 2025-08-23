package ao2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21643f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import m02.C45775k2;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: OffersRecommendationsModule.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ao2.c */
/* loaded from: classes2.dex */
public final class C4971c {

    /* renamed from: a */
    @NotNull
    public static final C4971c f27107a = new C4971c();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f27108b = C76975c.m241306c(-678687146, false, a.f27109d);

    /* compiled from: OffersRecommendationsModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f27109d = new a();

        /* renamed from: a */
        public final void m23625a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-678687146, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.ComposableSingletons$OffersRecommendationsModuleKt.lambda-1.<anonymous> (OffersRecommendationsModule.kt:31)");
            }
            nh0 nh0Var = nh0.f196374h;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C45775k2.m144181b(nh0Var, C1998d1.m7342e(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 4, null), EnumC21643f.f74847e, EnumC21643f.f74846d, interfaceC3048a, 3462, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23625a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m23624a() {
        return f27108b;
    }
}
