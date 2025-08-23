package ao2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p326iw.OffersRecommendationsModuleQuery;
import p658v0.C76975c;
import q02.C61749d;
import uz2.AbstractC76863d;

/* compiled from: OffersRecommendationsModule.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Luz2/d;", "Liw/a$b;", "result", "", "showStarIconInCards", "Lkotlin/Function1;", "Lao2/p;", "", "interaction", "d", "(Luz2/d;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "recommendations_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ao2.w0 */
/* loaded from: classes2.dex */
public final class C5012w0 {

    /* compiled from: OffersRecommendationsModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.w0$a */
    public static final class a implements Function3<OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f27265d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC4997p, Unit> f27266e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, Function1<? super AbstractC4997p, Unit> function1) {
            this.f27265d = z14;
            this.f27266e = function1;
        }

        /* renamed from: a */
        public final void m23752a(OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation data, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(2085006104, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationsModule.<anonymous> (OffersRecommendationsModule.kt:43)");
            }
            C5018z0.m23755c(data.getTitle(), data.m106720a(), this.f27265d, this.f27266e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation personalizedOffersRecommendation, InterfaceC3048a interfaceC3048a, Integer num) {
            m23752a(personalizedOffersRecommendation, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m23748d(@NotNull final AbstractC76863d<OffersRecommendationsModuleQuery.Data> result, boolean z14, @NotNull final Function1<? super AbstractC4997p, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1953108855);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            boolean z16 = i17 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1953108855, i16, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationsModule (OffersRecommendationsModule.kt:22)");
            }
            interfaceC3048aMo12172C.mo12271u(1089640699);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: ao2.t0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5012w0.m23749e((AbstractC76863d.Success) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1089642780);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ao2.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5012w0.m23750f((OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C61749d.m192565d("OffersRecommendation", result, function1, (Function1) objMo12199O2, null, C4971c.f27107a.m23624a(), null, C76975c.m241308e(2085006104, true, new a(z16, interaction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 12782982 | ((i16 << 3) & 112), 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5012w0.m23751g(result, z15, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation m23749e(AbstractC76863d.Success DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return ((OffersRecommendationsModuleQuery.Data) DiscoveryEGResultHandler.mo240752a()).getPersonalizedOffersRecommendation();
    }

    /* renamed from: f */
    public static final List m23750f(OffersRecommendationsModuleQuery.PersonalizedOffersRecommendation DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return DiscoveryEGResultHandler.m106720a();
    }

    /* renamed from: g */
    public static final Unit m23751g(AbstractC76863d abstractC76863d, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23748d(abstractC76863d, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
