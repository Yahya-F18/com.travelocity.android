package pw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import av2.C5461b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardSwitch;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.InterfaceC74271w0;
import u90.TripsUICreateTripItineraryTemplatePrimer;
import u90.TripsUIItineraryAIRecommendationsActionSwitch;
import u90.TripsUIItineraryBuilderRecommendationsCard;
import vu2.InterfaceC78415a;

/* compiled from: TripsUIItineraryBuilderRecommendationsCard.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aU\u0010\u0012\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\u0011\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f\u0012\u0004\u0012\u00020\u00040\u000eH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u001a\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lu90/y2;", "card", "", "preferencesSet", "", "k", "(Lu90/y2;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "Lge/u8;", "switch", "Lu90/d0;", "primer", "Lt50/r4;", "errorToast", "Lkotlin/Function1;", "", "Ltv2/l0;", "onResult", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/layout/o1;Lge/u8;Lu90/d0;Lt50/r4;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "q", "(Lu90/y2;)Lu90/d0;", "r", "(Lu90/y2;)Lge/u8;", "Lke/n;", "o", "(Lu90/y2;)Lke/n;", "analytics", "p", "(Lu90/y2;)Lt50/r4;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.s4 */
/* loaded from: classes2.dex */
public final class C61469s4 {

    /* compiled from: TripsUIItineraryBuilderRecommendationsCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"pw2/s4$a", "Lpw2/l;", "", "execute", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.s4$a */
    public static final class a implements InterfaceC61418l {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC78415a f244414a;

        public a(InterfaceC78415a interfaceC78415a) {
            this.f244414a = interfaceC78415a;
        }

        @Override // pw2.InterfaceC61418l
        public void execute() {
            this.f244414a.execute();
        }
    }

    /* compiled from: TripsUIItineraryBuilderRecommendationsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.s4$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryBuilderRecommendationsCard f244415d;

        /* renamed from: e */
        public final /* synthetic */ boolean f244416e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f244417f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard, boolean z14, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f244415d = tripsUIItineraryBuilderRecommendationsCard;
            this.f244416e = z14;
            this.f244417f = function1;
        }

        /* renamed from: a */
        public final void m192026a(InterfaceC2006f1 contentPadding, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(contentPadding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-575692030, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderRecommendationsCard.<anonymous> (TripsUIItineraryBuilderRecommendationsCard.kt:37)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, contentPadding);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard = this.f244415d;
            boolean z14 = this.f244416e;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f244417f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C61416k4.m191877s(tripsUIItineraryBuilderRecommendationsCard.getGraphic().getUIGraphicFragment(), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7569d(C2043r1.m7587v(companion, C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048a, 0);
            EgdsStandardSwitch egdsStandardSwitchM192025r = C61469s4.m192025r(tripsUIItineraryBuilderRecommendationsCard);
            interfaceC3048a.mo12271u(1322365125);
            if (egdsStandardSwitchM192025r == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C61469s4.m192013f(c2038p1, egdsStandardSwitchM192025r, C61469s4.m192024q(tripsUIItineraryBuilderRecommendationsCard), C61469s4.m192023p(tripsUIItineraryBuilderRecommendationsCard), z14, function1, interfaceC3048a2, 6);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m192026a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m192013f(@NotNull final InterfaceC2035o1 interfaceC2035o1, @NotNull final EgdsStandardSwitch egdsStandardSwitch, final TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimer, final TripsUIToast tripsUIToast, final boolean z14, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1;
        char c14;
        final a aVar;
        Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
        Intrinsics.checkNotNullParameter(egdsStandardSwitch, "switch");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-334505527);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardSwitch) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsUICreateTripItineraryTemplatePrimer) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIToast) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onResult;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-334505527, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.RecommendationsCardTrailingSwitch (TripsUIItineraryBuilderRecommendationsCard.kt:68)");
            }
            interfaceC3048aMo12172C.mo12271u(-1483468329);
            if (tripsUICreateTripItineraryTemplatePrimer != null) {
                String tripId = tripsUICreateTripItineraryTemplatePrimer.getTripId();
                Integer pollingInterval = tripsUICreateTripItineraryTemplatePrimer.getPollingInterval();
                interfaceC3048aMo12172C.mo12271u(-1483458379);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pw2.o4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61469s4.m192014g();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = 16384;
                c14 = 0;
                InterfaceC78415a interfaceC78415aM25206a = C5461b.m25206a(tripId, pollingInterval, tripsUIToast, "TripItineraryView", null, (Function0) objMo12199O, onResult, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 199680 | ((i15 << 3) & 3670016), 16);
                function1 = onResult;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                aVar = new a(interfaceC78415aM25206a);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 16384;
                function1 = onResult;
                c14 = 0;
                aVar = null;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1483451247);
            boolean zMo12268t = interfaceC3048a2.mo12268t(egdsStandardSwitch);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(egdsStandardSwitch.getChecked()), null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1483448239);
            boolean zMo12268t2 = interfaceC3048a2.mo12268t(egdsStandardSwitch);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.valueOf(egdsStandardSwitch.getEnabled()), null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1483444588);
            boolean zMo12268t3 = interfaceC3048a2.mo12268t(interfaceC53449i12) | interfaceC3048a2.mo12203Q(egdsStandardSwitch) | interfaceC3048a2.mo12268t(interfaceC53449i1);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: pw2.p4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61469s4.m192015h(interfaceC53449i12, egdsStandardSwitch, interfaceC53449i1, (InterfaceC74271w0) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C61416k4.m191870l((Function1) objMo12199O4, interfaceC3048a2, 0);
            int i17 = i16;
            int i18 = i15;
            Modifier modifierMo7513c = interfaceC2035o1.mo7513c(InterfaceC2035o1.m7538e(interfaceC2035o1, Modifier.INSTANCE, 1.0f, false, 2, null), InterfaceC3070c.INSTANCE.m12806i());
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) interfaceC53449i12.getValue()).booleanValue();
            interfaceC3048a2.mo12271u(-1483419616);
            boolean zMo12268t4 = interfaceC3048a2.mo12268t(interfaceC53449i1) | ((i18 & 57344) == i17) | interfaceC3048a2.mo12268t(aVar) | ((i18 & 458752) == 131072);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: pw2.q4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61469s4.m192016i(interfaceC53449i1, z14, aVar, function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            C61416k4.m191881w(modifierMo7513c, egdsStandardSwitch, zBooleanValue, zBooleanValue2, (Function1) objMo12199O5, interfaceC3048a2, i18 & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12 = function1;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.r4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61469s4.m192017j(interfaceC2035o1, egdsStandardSwitch, tripsUICreateTripItineraryTemplatePrimer, tripsUIToast, z14, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m192014g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m192015h(InterfaceC53449i1 interfaceC53449i1, EgdsStandardSwitch egdsStandardSwitch, InterfaceC53449i1 interfaceC53449i12, InterfaceC74271w0 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (payload instanceof InterfaceC74271w0.c) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else if (payload instanceof InterfaceC74271w0.b) {
            interfaceC53449i1.setValue(Boolean.valueOf(egdsStandardSwitch.getEnabled()));
            interfaceC53449i12.setValue(Boolean.valueOf(egdsStandardSwitch.getChecked()));
        } else if (!(payload instanceof InterfaceC74271w0.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m192016i(InterfaceC53449i1 interfaceC53449i1, boolean z14, a aVar, Function1 function1, boolean z15) {
        interfaceC53449i1.setValue(Boolean.valueOf(z15));
        C61416k4.m191856A(z15, z14, aVar, function1);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m192017j(InterfaceC2035o1 interfaceC2035o1, EgdsStandardSwitch egdsStandardSwitch, TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimer, TripsUIToast tripsUIToast, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192013f(interfaceC2035o1, egdsStandardSwitch, tripsUICreateTripItineraryTemplatePrimer, tripsUIToast, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m192018k(@NotNull final TripsUIItineraryBuilderRecommendationsCard card, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-244994800);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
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
                C3049b.m12472S(-244994800, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderRecommendationsCard (TripsUIItineraryBuilderRecommendationsCard.kt:31)");
            }
            C61416k4.m191873o(C3519q2.m15206a(Modifier.INSTANCE, "TripsUIItineraryBuilderRecommendationsCard"), m192022o(card), C76975c.m241308e(-575692030, true, new b(card, z14, C61416k4.m191857B(interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 390, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.n4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61469s4.m192019l(card, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m192019l(TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192018k(tripsUIItineraryBuilderRecommendationsCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final ClientSideImpressionEventAnalytics m192022o(TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard) {
        return tripsUIItineraryBuilderRecommendationsCard.getImpressionAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: p */
    public static final TripsUIToast m192023p(TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard) {
        TripsUIItineraryAIRecommendationsActionSwitch.ErrorToast errorToast;
        TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitch = tripsUIItineraryBuilderRecommendationsCard.getAction().getTripsUIItineraryAIRecommendationsActionSwitch();
        if (tripsUIItineraryAIRecommendationsActionSwitch == null || (errorToast = tripsUIItineraryAIRecommendationsActionSwitch.getErrorToast()) == null) {
            return null;
        }
        return errorToast.getTripsUIToast();
    }

    /* renamed from: q */
    public static final TripsUICreateTripItineraryTemplatePrimer m192024q(@NotNull TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard) {
        TripsUIItineraryAIRecommendationsActionSwitch.Primer primer;
        Intrinsics.checkNotNullParameter(tripsUIItineraryBuilderRecommendationsCard, "<this>");
        TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitch = tripsUIItineraryBuilderRecommendationsCard.getAction().getTripsUIItineraryAIRecommendationsActionSwitch();
        if (tripsUIItineraryAIRecommendationsActionSwitch == null || (primer = tripsUIItineraryAIRecommendationsActionSwitch.getPrimer()) == null) {
            return null;
        }
        return primer.getTripsUICreateTripItineraryTemplatePrimer();
    }

    /* renamed from: r */
    public static final EgdsStandardSwitch m192025r(TripsUIItineraryBuilderRecommendationsCard tripsUIItineraryBuilderRecommendationsCard) {
        TripsUIItineraryAIRecommendationsActionSwitch.Switch r04;
        TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitch = tripsUIItineraryBuilderRecommendationsCard.getAction().getTripsUIItineraryAIRecommendationsActionSwitch();
        if (tripsUIItineraryAIRecommendationsActionSwitch == null || (r04 = tripsUIItineraryAIRecommendationsActionSwitch.getSwitch()) == null) {
            return null;
        }
        return r04.getEgdsStandardSwitch();
    }
}
