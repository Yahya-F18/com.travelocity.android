package l42;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21270a;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import j42.AbstractC36125b;
import j42.SharedUIMessagingCardModel;
import k42.C38687e;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l42.AbstractC42981r;
import l42.AbstractC42982s;
import l42.AbstractC42984u;
import l62.C43136t;
import md0.FlightsDetailCriteriaInput;
import o42.C56981l;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p662v4.C77246a;
import v32.C77241g;
import x42.AbstractC81561a;

/* compiled from: FlightDetailsStep.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u0014\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aa\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001a\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0000H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001e\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010\"\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\"\u0010#\u001a%\u0010&\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b&\u0010#\u001a!\u0010)\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*\u001a+\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Law3/s0;", "Ll42/t;", "flightsInfoSiteDetailsUiStateFlow", "Lk42/f;", "flightInfoSiteDetailsStepInputParams", "Le52/h;", "flightsActionHandler", "Ll42/q;", "flightInfoSiteDetailsViewModel", "refreshPageContent", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "errorCallback", "", "tripType", "Lkotlin/Function1;", "Lx42/a;", "viewState", "j", "(Law3/s0;Lk42/f;Le52/h;Ll42/q;Law3/s0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "l", "(Ll42/q;Lk42/f;Le52/h;Law3/s0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ll42/r;", "flightsInfoSiteBannersUiState", "n", "(Law3/s0;Landroidx/compose/runtime/a;I)V", "Ll42/v;", "flightsInfoSiteMessagingCardUiState", "x", "(Law3/s0;Le52/h;Landroidx/compose/runtime/a;I)V", "Ll42/u;", "flightsInfoSiteFreeCancellationUiState", "r", "(Law3/s0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ll42/s;", "flightsInfoSiteBrandPoliciesUiState", "p", "Llq/p1;", "flightAction", "z", "(Le52/h;Llq/p1;)V", "Lj42/b;", "messagingCardData", "t", "(Lj42/b;Le52/h;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l42.j */
/* loaded from: classes19.dex */
public final class C42973j {
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0231  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135530j(@org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<? extends l42.AbstractC42983t> r25, @org.jetbrains.annotations.NotNull final k42.FlightInfoSiteDetailsStepInputParams r26, @org.jetbrains.annotations.NotNull final e52.C24064h r27, l42.C42980q r28, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5625s0<k42.FlightInfoSiteDetailsStepInputParams> r29, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x42.AbstractC81561a, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l42.C42973j.m135530j(aw3.s0, k42.f, e52.h, l42.q, aw3.s0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m135531k(InterfaceC5625s0 interfaceC5625s0, FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C24064h c24064h, C42980q c42980q, InterfaceC5625s0 interfaceC5625s02, Modifier modifier, Function0 function0, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m135530j(interfaceC5625s0, flightInfoSiteDetailsStepInputParams, c24064h, c42980q, interfaceC5625s02, modifier, function0, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m135532l(final C42980q c42980q, final FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, final C24064h c24064h, final InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> interfaceC5625s0, final Modifier modifier, final Function0<Unit> function0, final Function1<? super AbstractC81561a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        C42980q c42980q2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(16430067);
        if ((i14 & 6) == 0) {
            c42980q2 = c42980q;
            i15 = (interfaceC3048aMo12172C.mo12203Q(c42980q2) ? 4 : 2) | i14;
        } else {
            c42980q2 = c42980q;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightInfoSiteDetailsStepInputParams) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC5625s0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(16430067, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.FlightDetailsView (FlightDetailsStep.kt:84)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(modifier, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM6667f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m135534n(c42980q2.m135566o3(), interfaceC3048aMo12172C, 0);
            int i17 = i15 >> 3;
            m135544x(c42980q2.m135569r3(), c24064h, interfaceC3048aMo12172C, i17 & 112);
            interfaceC3048aMo12172C.mo12209T(-987100985, Integer.valueOf(flightInfoSiteDetailsStepInputParams.hashCode()));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C43136t.m135948b(C1998d1.m7339b(c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16)), C38687e.m115659d(flightInfoSiteDetailsStepInputParams, c24064h, function1, function0), c42980q2.getTripType(), null, interfaceC3048a2, 0, 8);
            interfaceC3048a2.mo12219Y();
            int i18 = i17 & 896;
            int i19 = i17 & 910;
            int i24 = i15;
            C77241g.m242462k(flightInfoSiteDetailsStepInputParams, c42980q2.getTripType(), interfaceC5625s0, C42974k.m135547a(modifier, interfaceC3048a2, (i15 >> 12) & 14), interfaceC3048a2, i19, 0);
            FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = flightInfoSiteDetailsStepInputParams.m115666d().m146515a();
            interfaceC3048a2.mo12271u(-987068155);
            if (flightsDetailCriteriaInputM146515a != null) {
                C56981l.m177643c(C42974k.m135547a(Modifier.INSTANCE, interfaceC3048a2, 6), flightsDetailCriteriaInputM146515a, interfaceC5625s0, c24064h, interfaceC3048a2, i18 | ((i24 << 3) & 7168), 0);
            }
            interfaceC3048a2.mo12262r();
            InterfaceC5625s0<AbstractC42984u> interfaceC5625s0M135568q3 = c42980q.m135568q3();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            m135538r(interfaceC5625s0M135568q3, C42974k.m135547a(companion2, interfaceC3048a2, 6), interfaceC3048a2, 0);
            m135536p(c42980q.m135567p3(), C42974k.m135547a(companion2, interfaceC3048a2, 6), interfaceC3048a2, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l42.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42973j.m135533m(c42980q, flightInfoSiteDetailsStepInputParams, c24064h, interfaceC5625s0, modifier, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m135533m(C42980q c42980q, FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C24064h c24064h, InterfaceC5625s0 interfaceC5625s0, Modifier modifier, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m135532l(c42980q, flightInfoSiteDetailsStepInputParams, c24064h, interfaceC5625s0, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m135534n(InterfaceC5625s0<? extends AbstractC42981r> interfaceC5625s0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC5625s0<? extends AbstractC42981r> interfaceC5625s02;
        Modifier modifierM135548b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1645811448);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(interfaceC5625s0) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC5625s02 = interfaceC5625s0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1645811448, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.FlightsInfoSiteBanners (FlightDetailsStep.kt:143)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC5625s0, null, null, null, interfaceC3048a2, i15 & 14, 7);
            interfaceC5625s02 = interfaceC5625s0;
            AbstractC42981r abstractC42981r = (AbstractC42981r) interfaceC53426d3M242495c.getValue();
            if (!(abstractC42981r instanceof AbstractC42981r.b)) {
                if (abstractC42981r instanceof AbstractC42981r.Success) {
                    AbstractC42981r.Success success = (AbstractC42981r.Success) abstractC42981r;
                    int i16 = 0;
                    for (Object obj : success.m135572a()) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            C41063f.m123537x();
                        }
                        AbstractC36125b abstractC36125b = (AbstractC36125b) obj;
                        if (i16 == success.m135572a().size() - 1) {
                            interfaceC3048a2.mo12271u(2051588864);
                            modifierM135548b = C42974k.m135549c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048a2, 6);
                            interfaceC3048a2.mo12262r();
                        } else {
                            interfaceC3048a2.mo12271u(2051747367);
                            modifierM135548b = C42974k.m135548b(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048a2, 6);
                            interfaceC3048a2.mo12262r();
                        }
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                        m135540t(abstractC36125b, null, modifierM135548b, interfaceC3048a3, 0, 2);
                        interfaceC3048a2 = interfaceC3048a3;
                        i16 = i17;
                    }
                } else if (!(abstractC42981r instanceof AbstractC42981r.a)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l42.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C42973j.m135535o(interfaceC5625s02, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m135535o(InterfaceC5625s0 interfaceC5625s0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m135534n(interfaceC5625s0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m135536p(InterfaceC5625s0<? extends AbstractC42982s> interfaceC5625s0, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC5625s0<? extends AbstractC42982s> interfaceC5625s02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-66141811);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC5625s0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC5625s02 = interfaceC5625s0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-66141811, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.FlightsInfoSiteBrandPolicies (FlightDetailsStep.kt:240)");
            }
            interfaceC5625s02 = interfaceC5625s0;
            AbstractC42982s abstractC42982s = (AbstractC42982s) C77246a.m242495c(interfaceC5625s02, null, null, null, interfaceC3048aMo12172C, i15 & 14, 7).getValue();
            if (!(abstractC42982s instanceof AbstractC42982s.b)) {
                if (abstractC42982s instanceof AbstractC42982s.Success) {
                    C42979p.m135556g(((AbstractC42982s.Success) abstractC42982s).getData(), modifier, interfaceC3048aMo12172C, i15 & 112, 0);
                } else if (!(abstractC42982s instanceof AbstractC42982s.a)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l42.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42973j.m135537q(interfaceC5625s02, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m135537q(InterfaceC5625s0 interfaceC5625s0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135536p(interfaceC5625s0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m135538r(InterfaceC5625s0<? extends AbstractC42984u> interfaceC5625s0, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC5625s0<? extends AbstractC42984u> interfaceC5625s02;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1910045801);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC5625s0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC5625s02 = interfaceC5625s0;
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1910045801, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.presentation.FlightsInfoSiteFreeCancellationCard (FlightDetailsStep.kt:214)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC5625s02 = interfaceC5625s0;
            AbstractC42984u abstractC42984u = (AbstractC42984u) C77246a.m242495c(interfaceC5625s0, null, null, null, interfaceC3048a2, i15 & 14, 7).getValue();
            if (abstractC42984u instanceof AbstractC42984u.b) {
                modifier2 = modifier;
            } else if (abstractC42984u instanceof AbstractC42984u.Success) {
                modifier2 = modifier;
                m135540t(((AbstractC42984u.Success) abstractC42984u).getData(), null, modifier2, interfaceC3048a2, (i15 << 3) & 896, 2);
                interfaceC3048a2 = interfaceC3048a2;
            } else {
                modifier2 = modifier;
                if (!(abstractC42984u instanceof AbstractC42984u.a)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l42.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42973j.m135539s(interfaceC5625s02, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m135539s(InterfaceC5625s0 interfaceC5625s0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m135538r(interfaceC5625s0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d4  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135540t(final j42.AbstractC36125b r28, e52.C24064h r29, final androidx.compose.p019ui.Modifier r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l42.C42973j.m135540t(j42.b, e52.h, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m135541u(C24064h c24064h, SharedUIMessagingCardModel sharedUIMessagingCardModel) {
        FlightsAction primaryAction;
        if (c24064h != null && (primaryAction = sharedUIMessagingCardModel.getActions().getPrimaryAction()) != null) {
            m135546z(c24064h, primaryAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m135542v(C24064h c24064h, SharedUIMessagingCardModel sharedUIMessagingCardModel) {
        FlightsAction secondaryAction;
        if (c24064h != null && (secondaryAction = sharedUIMessagingCardModel.getActions().getSecondaryAction()) != null) {
            m135546z(c24064h, secondaryAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m135543w(AbstractC36125b abstractC36125b, C24064h c24064h, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m135540t(abstractC36125b, c24064h, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00db  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135544x(aw3.InterfaceC5625s0<? extends l42.AbstractC42985v> r11, e52.C24064h r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l42.C42973j.m135544x(aw3.s0, e52.h, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: y */
    public static final Unit m135545y(InterfaceC5625s0 interfaceC5625s0, C24064h c24064h, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m135544x(interfaceC5625s0, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m135546z(C24064h c24064h, FlightsAction flightsAction) {
        FlightsAction.DisplayAnalytics displayAnalytics;
        FlightsAnalytics flightsAnalytics;
        c24064h.mo70884b(new AbstractC24049c.FlightsNavigateToSearchResults(new FlightsActionAnalytics(null, (flightsAction == null || (displayAnalytics = flightsAction.getDisplayAnalytics()) == null || (flightsAnalytics = displayAnalytics.getFlightsAnalytics()) == null) ? null : C21270a.m62458a(flightsAnalytics), null, 5, null), flightsAction, 0));
    }
}
