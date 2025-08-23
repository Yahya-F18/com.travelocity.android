package du2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m50.TripCarousel;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p773yd.TripContextualCardCarousel;
import rz2.C66903q;
import s72.C68042r;
import st2.C69673c;
import st2.C69679f;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.InterfaceC80868c;
import yt2.C86106d;

/* compiled from: TripContextualCardCarousel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lyd/a;", "tripContextualCardCarouselFragment", "", IdentifiersLandingPage.TEST_TAG_LOADING, "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "g", "(Lyd/a;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "e", "(Landroidx/compose/runtime/a;I)V", "", "Lyd/a$b;", "messageCardItemsList", "i", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: du2.h */
/* loaded from: classes2.dex */
public final class C23258h {

    /* compiled from: TripContextualCardCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: du2.h$a */
    public static final class a implements Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f81123d;

        public a(int i14) {
            this.f81123d = i14;
        }

        /* renamed from: a */
        public final void m68165a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
            if ((i16 & 6) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i16 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1223500299, i16, -1, "com.eg.shareduicomponents.trips.contextualcard.LoadingCarousel.<anonymous>.<anonymous> (TripContextualCardCarousel.kt:66)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C42759h c42759hM134760k = C42759h.m134760k(c18518c.m48144E5(interfaceC3048a, i17));
            c42759hM134760k.m134769v();
            if (i14 != 0) {
                c42759hM134760k = null;
            }
            interfaceC3048a.mo12271u(221056527);
            float fM48461s5 = c42759hM134760k == null ? c18518c.m48461s5(interfaceC3048a, i17) : c42759hM134760k.m134769v();
            interfaceC3048a.mo12262r();
            C42759h c42759hM134760k2 = C42759h.m134760k(c18518c.m48144E5(interfaceC3048a, i17));
            int i18 = this.f81123d;
            c42759hM134760k2.m134769v();
            if (i14 != i18 - 1) {
                c42759hM134760k2 = null;
            }
            interfaceC3048a.mo12271u(221060827);
            float fM48461s52 = c42759hM134760k2 == null ? c18518c.m48461s5(interfaceC3048a, i17) : c42759hM134760k2.m134769v();
            interfaceC3048a.mo12262r();
            C86106d.m270362b(C2043r1.m7573h(C1998d1.m7352o(companion, fM48461s5, 0.0f, fM48461s52, 0.0f, 10, null), 0.0f, 1, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, InterfaceC3048a interfaceC3048a, Integer num3) {
            m68165a(num.intValue(), num2.intValue(), interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripContextualCardCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: du2.h$b */
    public static final class b implements Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripContextualCardCarousel.Content> f81124d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC80868c, Unit> f81125e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<TripContextualCardCarousel.Content> list, Function1<? super InterfaceC80868c, Unit> function1) {
            this.f81124d = list;
            this.f81125e = function1;
        }

        /* renamed from: a */
        public final void m68166a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            if ((i16 & 6) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 4 : 2) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 48) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 32 : 16;
            }
            if ((i17 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1243139839, i17, -1, "com.eg.shareduicomponents.trips.contextualcard.TripsCarouselView.<anonymous>.<anonymous> (TripContextualCardCarousel.kt:102)");
            }
            C69679f.m217557c(this.f81124d, i14, i15, this.f81125e, interfaceC3048a, (i17 << 3) & 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, InterfaceC3048a interfaceC3048a, Integer num3) {
            m68166a(num.intValue(), num2.intValue(), interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m68158e(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1925281649);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1925281649, i14, -1, "com.eg.shareduicomponents.trips.contextualcard.LoadingCarousel (TripContextualCardCarousel.kt:54)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C69673c.m217548c(C3519q2.m15206a(C2043r1.m7568c(C2024l.f10204a.mo7508d(companion, companion2.m12799b()), 0.45f), "Trips Contextual Card Loading Carousel"), C76975c.m241308e(-1223500299, true, new a(2), interfaceC3048aMo12172C, 54), 2, interfaceC3048aMo12172C, 432, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: du2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23258h.m68159f(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m68159f(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m68158e(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m68160g(final TripContextualCardCarousel tripContextualCardCarousel, boolean z14, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Unit unit;
        TripContextualCardCarousel.Carousel carousel;
        TripCarousel tripCarousel;
        TripCarousel.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-962367640);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripContextualCardCarousel) ? 4 : 2) | i14;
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-962367640, i16, -1, "com.eg.shareduicomponents.trips.contextualcard.TripContextualCardCarousel (TripContextualCardCarousel.kt:32)");
            }
            List<TripContextualCardCarousel.Content> listM267874b = tripContextualCardCarousel != null ? tripContextualCardCarousel.m267874b() : null;
            List<TripContextualCardCarousel.Content> list = listM267874b;
            if (list == null || list.isEmpty()) {
                listM267874b = null;
            }
            interfaceC3048aMo12172C.mo12271u(384183801);
            if (listM267874b == null) {
                unit = null;
            } else {
                m68162i(listM267874b, navAction, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(384181137);
            if (unit == null) {
                if ((z14 ? Boolean.valueOf(z14) : null) != null) {
                    m68158e(interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (tripContextualCardCarousel != null && (carousel = tripContextualCardCarousel.getCarousel()) != null && (tripCarousel = carousel.getTripCarousel()) != null && (analytics = tripCarousel.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(tracking, new ClientSideAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), vr0.f205001h));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: du2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23258h.m68161h(tripContextualCardCarousel, z15, navAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m68161h(TripContextualCardCarousel tripContextualCardCarousel, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m68160g(tripContextualCardCarousel, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m68162i(@NotNull final List<TripContextualCardCarousel.Content> messageCardItemsList, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(messageCardItemsList, "messageCardItemsList");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-309636483);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(messageCardItemsList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-309636483, i15, -1, "com.eg.shareduicomponents.trips.contextualcard.TripsCarouselView (TripContextualCardCarousel.kt:87)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierM7568c = C2043r1.m7568c(C2024l.f10204a.mo7508d(companion, companion2.m12799b()), 0.4f);
            interfaceC3048aMo12172C.mo12271u(-1064777509);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: du2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C23258h.m68163j((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C69673c.m217548c(C3519q2.m15206a(C77028m.m241497e(modifierM7568c, true, (Function1) objMo12199O), "Trips Contextual Card Carousel"), C76975c.m241308e(-1243139839, true, new b(messageCardItemsList, navAction), interfaceC3048aMo12172C, 54), messageCardItemsList.size(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: du2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23258h.m68164k(messageCardItemsList, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m68163j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m68164k(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m68162i(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
