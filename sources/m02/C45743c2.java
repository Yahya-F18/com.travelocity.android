package m02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expediagroup.egds.tokens.C18518c;
import fo.DiscoveryRecommendationsModuleQuery;
import java.util.List;
import jo.DiscoveryContainer;
import jo.DiscoveryItemsGroup;
import k02.C38579j;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nh0;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p658v0.C76975c;
import q02.C61749d;
import sy.EgdsExpandoCardFragment;
import uz2.AbstractC76863d;
import vq1.ScreenBorderRatio;
import zz1.DiscoveryCardsProperties;

/* compiled from: DiscoveryRecommendationsModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aM\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lfo/d$b;", "result", "Lzz1/w;", "cardsProperties", "Lp02/c;", "moduleProperties", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "d", "(Landroidx/compose/ui/Modifier;Luz2/d;Lzz1/w;Lp02/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.c2 */
/* loaded from: classes19.dex */
public final class C45743c2 {

    /* compiled from: DiscoveryRecommendationsModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.c2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryCardsProperties f183688d;

        public a(DiscoveryCardsProperties discoveryCardsProperties) {
            this.f183688d = discoveryCardsProperties;
        }

        /* renamed from: a */
        public final void m144140a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2014734648, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryRecommendationsModule.<anonymous> (DiscoveryRecommendationsModule.kt:45)");
            }
            nh0 contentSize = this.f183688d.getContentSize();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C45775k2.m144181b(contentSize, C1998d1.m7342e(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 4, null), null, null, interfaceC3048a, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144140a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryRecommendationsModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.c2$b */
    public static final class b implements Function3<DiscoveryRecommendationsModuleQuery.RecommendationsModule, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f183689d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryCardsProperties f183690e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryModuleProperties f183691f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f183692g;

        /* renamed from: h */
        public final /* synthetic */ String f183693h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, Function1<? super AbstractC7318s, Unit> function1, String str) {
            this.f183689d = modifier;
            this.f183690e = discoveryCardsProperties;
            this.f183691f = discoveryModuleProperties;
            this.f183692g = function1;
            this.f183693h = str;
        }

        /* renamed from: a */
        public final void m144141a(DiscoveryRecommendationsModuleQuery.RecommendationsModule data, InterfaceC3048a interfaceC3048a, int i14) {
            DiscoveryItemsGroup.OnDiscoveryContainer onDiscoveryContainer;
            DiscoveryContainer discoveryContainer;
            DiscoveryContainer.Wrapper wrapper;
            float fM48461s5;
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-107260982, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryRecommendationsModule.<anonymous> (DiscoveryRecommendationsModule.kt:55)");
            }
            DiscoveryItemsGroup discoveryItemsGroup = data.getDiscoveryItemsGroup();
            Modifier modifierM7351n = this.f183689d;
            interfaceC3048a.mo12271u(-131766781);
            EgdsExpandoCardFragment egdsExpandoCardFragment = null;
            if (modifierM7351n == null) {
                Modifier modifierM7560D = C2043r1.m7560D(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12806i(), true);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM48144E5 = c18518c.m48144E5(interfaceC3048a, i15);
                float fM48144E52 = c18518c.m48144E5(interfaceC3048a, i15);
                float fM48144E53 = c18518c.m48144E5(interfaceC3048a, i15);
                if (data.getDiscoveryItemsGroup().m112619c().size() == 1) {
                    interfaceC3048a.mo12271u(-131754205);
                    fM48461s5 = c18518c.m48144E5(interfaceC3048a, i15);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-131752605);
                    fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
                    interfaceC3048a.mo12262r();
                }
                modifierM7351n = C1998d1.m7351n(modifierM7560D, fM48144E5, fM48144E52, fM48461s5, fM48144E53);
            }
            interfaceC3048a.mo12262r();
            DiscoveryItemsGroup.Container container = data.getDiscoveryItemsGroup().getContainer();
            if (container != null && (onDiscoveryContainer = container.getOnDiscoveryContainer()) != null && (discoveryContainer = onDiscoveryContainer.getDiscoveryContainer()) != null && (wrapper = discoveryContainer.getWrapper()) != null) {
                egdsExpandoCardFragment = wrapper.getEgdsExpandoCardFragment();
            }
            C38579j.m115413m(0, this.f183690e, modifierM7351n, null, this.f183691f, discoveryItemsGroup, this.f183692g, egdsExpandoCardFragment, this.f183693h, null, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | 100663302, 0, 1544);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(DiscoveryRecommendationsModuleQuery.RecommendationsModule recommendationsModule, InterfaceC3048a interfaceC3048a, Integer num) {
            m144141a(recommendationsModule, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m144136d(Modifier modifier, @NotNull final AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> result, @NotNull final DiscoveryCardsProperties cardsProperties, @NotNull final DiscoveryModuleProperties moduleProperties, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(cardsProperties, "cardsProperties");
        Intrinsics.checkNotNullParameter(moduleProperties, "moduleProperties");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-184668181);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(cardsProperties) : interfaceC3048aMo12172C.mo12203Q(cardsProperties) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(moduleProperties) : interfaceC3048aMo12172C.mo12203Q(moduleProperties) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-184668181, i18, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryRecommendationsModule (DiscoveryRecommendationsModule.kt:36)");
            }
            interfaceC3048aMo12172C.mo12271u(-571220615);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: m02.z1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45743c2.m144137e((AbstractC76863d.Success) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-571218856);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: m02.a2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45743c2.m144138f((DiscoveryRecommendationsModuleQuery.RecommendationsModule) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            C61749d.m192565d("DiscoveryRecommendationsModule", result, function1, (Function1) objMo12199O2, null, C76975c.m241308e(2014734648, true, new a(cardsProperties), interfaceC3048aMo12172C, 54), null, C76975c.m241308e(-107260982, true, new b(modifier5, cardsProperties, moduleProperties, interaction, "DiscoveryRecommendationsModule"), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 12782982 | (i18 & 112), 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45743c2.m144139g(modifier3, result, cardsProperties, moduleProperties, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final DiscoveryRecommendationsModuleQuery.RecommendationsModule m144137e(AbstractC76863d.Success DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return ((DiscoveryRecommendationsModuleQuery.Data) DiscoveryEGResultHandler.mo240752a()).getRecommendationsModule();
    }

    /* renamed from: f */
    public static final List m144138f(DiscoveryRecommendationsModuleQuery.RecommendationsModule DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return DiscoveryEGResultHandler.getDiscoveryItemsGroup().m112619c();
    }

    /* renamed from: g */
    public static final Unit m144139g(Modifier modifier, AbstractC76863d abstractC76863d, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144136d(modifier, abstractC76863d, discoveryCardsProperties, discoveryModuleProperties, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
