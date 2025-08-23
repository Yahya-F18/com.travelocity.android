package gu2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import hu2.C33109s1;
import hu2.C33115u1;
import io.ably.lib.transport.Defaults;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md3.AbstractC52077e;
import nc3.EGDSExpandoListItem;
import p307i2.C33519j;
import p60.TripsUIExpandoCard;
import p60.TripsUIRestaurantRecommendationsPrimer;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.TripsUIItineraryExternalRecommendationExpandoItem;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: ExternalRestaurantRecommendation.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001d¨\u0006#²\u0006\u000e\u0010\u0015\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lu90/g4;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onEmptyResponse", "", "isLastSectionItem", Defaults.ABLY_VERSION_PARAM, "(Lu90/g4;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "q", "(Lu90/g4;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lp60/y2;", "primer", "", "loadingText", "h", "(Lp60/y2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lp60/a0;", "tripsUIExpandoCard", "expanded", "x", "(Lp60/a0;ZLandroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "Lk50/c;", "clickstreamAnalytics", "C", "(Ltz2/v;Lk50/c;)V", "D", "tripId", "", "filters", "externalTypes", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gu2.n */
/* loaded from: classes2.dex */
public final class C30722n {

    /* compiled from: ExternalRestaurantRecommendation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gu2.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryExternalRecommendationExpandoItem f114873d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f114874e;

        public a(TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f114873d = tripsUIItineraryExternalRecommendationExpandoItem;
            this.f114874e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m91695a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(961658544, i14, -1, "com.eg.shareduicomponents.trips.externalRecommendation.ExternalRecommendationExpando.<anonymous> (ExternalRestaurantRecommendation.kt:82)");
            }
            C30722n.m91692x(this.f114873d.getExpando().getTripsUIExpandoCard(), C30722n.m91686r(this.f114874e), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91695a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalRestaurantRecommendation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gu2.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryExternalRecommendationExpandoItem f114875d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f114876e;

        public b(TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem, Function0<Unit> function0) {
            this.f114875d = tripsUIItineraryExternalRecommendationExpandoItem;
            this.f114876e = function0;
        }

        /* renamed from: a */
        public final void m91696a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-911554993, i14, -1, "com.eg.shareduicomponents.trips.externalRecommendation.ExternalRecommendationExpando.<anonymous> (ExternalRestaurantRecommendation.kt:88)");
            }
            TripsUIRestaurantRecommendationsPrimer tripsUIRestaurantRecommendationsPrimer = this.f114875d.getExternalRecommendationsPrimer().getTripsUIRestaurantRecommendationsPrimer();
            if (tripsUIRestaurantRecommendationsPrimer != null) {
                TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem = this.f114875d;
                C30722n.m91676h(tripsUIRestaurantRecommendationsPrimer, tripsUIItineraryExternalRecommendationExpandoItem.getLoadingText(), this.f114876e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m91696a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: C */
    public static final void m91667C(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91652e(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: D */
    public static final void m91668D(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91654g(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: h */
    public static final void m91676h(final TripsUIRestaurantRecommendationsPrimer tripsUIRestaurantRecommendationsPrimer, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(179130856);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIRestaurantRecommendationsPrimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(179130856, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.ExpandoContent (ExternalRestaurantRecommendation.kt:120)");
            }
            interfaceC3048aMo12172C.mo12271u(-1992788136);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(tripsUIRestaurantRecommendationsPrimer.getTripId(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1992786151);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(tripsUIRestaurantRecommendationsPrimer.m186515b(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1992783938);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(tripsUIRestaurantRecommendationsPrimer.getExternalType(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String strM91677i = m91677i(interfaceC53449i1);
            EnumC81214a enumC81214a = EnumC81214a.f335356f;
            EnumC76865f enumC76865f = EnumC76865f.f311914f;
            interfaceC3048aMo12172C.mo12271u(339515458);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: gu2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30722n.m91682n(interfaceC53449i1, interfaceC53449i12, (AISearchData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C33109s1.m98203b(null, strM91677i, enumC81214a, enumC76865f, null, false, null, null, null, (Function1) objMo12199O4, interfaceC3048aMo12172C, 805309824, 497);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            int i16 = i15;
            String strM91677i2 = m91677i(interfaceC53449i1);
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(m91679k(interfaceC53449i12));
            String strM91681m = m91681m(interfaceC53449i13);
            interfaceC3048aMo12172C.mo12271u(339532258);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: gu2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30722n.m91683o(interfaceC53449i1, interfaceC53449i12, (AISearchData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C33115u1.m98207b(null, strM91681m, strM91677i2, presentM146518b, enumC81214a, enumC76865f, null, false, null, null, null, str, (Function1) objMo12199O5, function0, interfaceC3048aMo12172C, 221184, ((i16 << 3) & 7168) | (i16 & 112) | 384, 1985);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30722n.m91684p(tripsUIRestaurantRecommendationsPrimer, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final String m91677i(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: j */
    public static final void m91678j(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: k */
    public static final List<String> m91679k(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: l */
    public static final void m91680l(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: m */
    public static final String m91681m(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n */
    public static final Unit m91682n(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AISearchData searchData) {
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        m91678j(interfaceC53449i1, searchData.getTripId());
        m91680l(interfaceC53449i12, searchData.m91639a());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m91683o(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AISearchData searchData) {
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        m91678j(interfaceC53449i1, searchData.getTripId());
        m91680l(interfaceC53449i12, searchData.m91639a());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m91684p(TripsUIRestaurantRecommendationsPrimer tripsUIRestaurantRecommendationsPrimer, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91676h(tripsUIRestaurantRecommendationsPrimer, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m91685q(final TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem, Modifier modifier, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(147021364);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryExternalRecommendationExpandoItem) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(147021364, i16, -1, "com.eg.shareduicomponents.trips.externalRecommendation.ExternalRecommendationExpando (ExternalRestaurantRecommendation.kt:72)");
            }
            interfaceC3048aMo12172C.mo12271u(1343886904);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(tripsUIItineraryExternalRecommendationExpandoItem.getExpando().getTripsUIExpandoCard().getExpanded()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            boolean zM91686r = m91686r(interfaceC53449i1);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(961658544, true, new a(tripsUIItineraryExternalRecommendationExpandoItem, interfaceC53449i1), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-911554993, true, new b(tripsUIItineraryExternalRecommendationExpandoItem, function0), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(1343912465);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryExternalRecommendationExpandoItem) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gu2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30722n.m91688t(tripsUIItineraryExternalRecommendationExpandoItem, interfaceC53449i1, tracking, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM91686r, (Function1) objMo12199O2)), C3519q2.m15206a(modifier, "External Recommendation Expando"), false, false, false, interfaceC3048aMo12172C, 3456, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30722n.m91689u(tripsUIItineraryExternalRecommendationExpandoItem, modifier2, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final boolean m91686r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m91687s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final Unit m91688t(TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, boolean z14) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics2;
        m91687s(interfaceC53449i1, z14);
        if (z14) {
            TripsUIExpandoCard.ExpandAnalytics expandAnalytics = tripsUIItineraryExternalRecommendationExpandoItem.getExpando().getTripsUIExpandoCard().getExpandAnalytics();
            if (expandAnalytics != null && (tripsUIClickstreamAnalytics2 = expandAnalytics.getTripsUIClickstreamAnalytics()) != null) {
                m91668D(interfaceC74590v, tripsUIClickstreamAnalytics2);
            }
        } else {
            TripsUIExpandoCard.CollapseAnalytics collapseAnalytics = tripsUIItineraryExternalRecommendationExpandoItem.getExpando().getTripsUIExpandoCard().getCollapseAnalytics();
            if (collapseAnalytics != null && (tripsUIClickstreamAnalytics = collapseAnalytics.getTripsUIClickstreamAnalytics()) != null) {
                m91667C(interfaceC74590v, tripsUIClickstreamAnalytics);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m91689u(TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91685q(tripsUIItineraryExternalRecommendationExpandoItem, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91690v(@org.jetbrains.annotations.NotNull final u90.TripsUIItineraryExternalRecommendationExpandoItem r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, boolean r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gu2.C30722n.m91690v(u90.g4, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m91691w(TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem, Modifier modifier, Function0 function0, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91690v(tripsUIItineraryExternalRecommendationExpandoItem, modifier, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m91692x(final TripsUIExpandoCard tripsUIExpandoCard, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(941913409);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIExpandoCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(941913409, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.RecommendationExpandoHeader (ExternalRestaurantRecommendation.kt:155)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "External Recommendation Expando Header");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18400a1.m45685a(C3519q2.m15206a(companion, "Heading"), new EGDSTypographyAttributes(z14 ? tripsUIExpandoCard.getExpandedLabel() : tripsUIExpandoCard.getCollapsedLabel(), null, false, null, null, C33519j.INSTANCE.m99528d(), 30, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gu2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30722n.m91693y(tripsUIExpandoCard, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m91693y(TripsUIExpandoCard tripsUIExpandoCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91692x(tripsUIExpandoCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
