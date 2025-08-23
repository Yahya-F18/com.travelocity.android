package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db0.TripsUIScheduleItemButton;
import db0.TripsUIScheduleItemContent;
import db0.TripsUIScheduleItemContentButton;
import db0.TripsUITripScheduleItemPrimer;
import db0.TripsUITripScheduleItineraryItemPrimer;
import db0.TripsUITripScheduleTripItemPrimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C86269g1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p60.TripsUIOption;
import p60.TripsUISelect;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rt2.C65974h;
import t50.TripsUIButton;
import t50.TripsUILinkActionButton;
import t50.TripsUISheetToolbar;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87004d;

/* compiled from: TripSelectDateTimeSheet.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aA\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\f\u001a9\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010 \u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lt50/g4;", "toolbar", "Ldb0/l0;", "content", "Ldb0/o1;", "primer", "Lcq1/j;", "bottomSheetDialogHelper", "Lkotlin/Function0;", "", "onDismiss", "r", "(Lt50/g4;Ldb0/l0;Ldb0/o1;Lcq1/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "A", "I", "(Lt50/g4;Ldb0/l0;Ldb0/o1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "sheetContent", "p", "(Ldb0/l0;Landroidx/compose/runtime/a;I)V", "", "fromSchedulePlanSheet", "onBackClick", "x", "(Lt50/g4;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lp60/a3;", "startTime", "endTime", "D", "(Lp60/a3;Lp60/a3;Landroidx/compose/runtime/a;I)V", "", "Ldb0/m0;", OTUXParamsKeys.OT_UX_BUTTONS, "t", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yw2.g1 */
/* loaded from: classes2.dex */
public final class C86269g1 {

    /* compiled from: TripSelectDateTimeSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yw2.g1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUISheetToolbar f356095d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIScheduleItemContent f356096e;

        /* renamed from: f */
        public final /* synthetic */ TripsUITripScheduleItemPrimer f356097f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f356098g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f356099h;

        public a(TripsUISheetToolbar tripsUISheetToolbar, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, C20475j c20475j, Function0<Unit> function0) {
            this.f356095d = tripsUISheetToolbar;
            this.f356096e = tripsUIScheduleItemContent;
            this.f356097f = tripsUITripScheduleItemPrimer;
            this.f356098g = c20475j;
            this.f356099h = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m270788h(Function0 function0, C20475j c20475j) {
            function0.invoke();
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m270789g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1340388277, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripSelectDateTimeSheetDialog.<anonymous> (TripSelectDateTimeSheet.kt:53)");
            }
            TripsUISheetToolbar tripsUISheetToolbar = this.f356095d;
            TripsUIScheduleItemContent tripsUIScheduleItemContent = this.f356096e;
            TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer = this.f356097f;
            C20475j c20475j = this.f356098g;
            interfaceC3048a.mo12271u(-1753131993);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f356099h) | interfaceC3048a.mo12203Q(this.f356098g);
            final Function0<Unit> function0 = this.f356099h;
            final C20475j c20475j2 = this.f356098g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yw2.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86269g1.a.m270788h(function0, c20475j2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C86269g1.m270749A(tripsUISheetToolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, c20475j, (Function0) objMo12199O, interfaceC3048a, C20475j.f70343e << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m270789g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripSelectDateTimeSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.g1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUISheetToolbar f356100d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIScheduleItemContent f356101e;

        /* renamed from: f */
        public final /* synthetic */ TripsUITripScheduleItemPrimer f356102f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f356103g;

        public b(TripsUISheetToolbar tripsUISheetToolbar, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, Function0<Unit> function0) {
            this.f356100d = tripsUISheetToolbar;
            this.f356101e = tripsUIScheduleItemContent;
            this.f356102f = tripsUITripScheduleItemPrimer;
            this.f356103g = function0;
        }

        /* renamed from: a */
        public final void m270790a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(223003382, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsScheduleSelectDateTimeBottomSheet.<anonymous> (TripSelectDateTimeSheet.kt:82)");
            }
            C86269g1.m270757I(this.f356100d, this.f356101e, this.f356102f, this.f356103g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m270790a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m270749A(@NotNull final TripsUISheetToolbar toolbar, final TripsUIScheduleItemContent tripsUIScheduleItemContent, final TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(673847345);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toolbar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIScheduleItemContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsUITripScheduleItemPrimer) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(673847345, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsScheduleSelectDateTimeBottomSheet (TripSelectDateTimeSheet.kt:75)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(223003382, true, new b(toolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, onDismiss), interfaceC3048aMo12172C, 54));
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1525017913);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yw2.e1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86269g1.m270750B((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), c2738f2M10779j, false, false, false, null, interfaceC3048aMo12172C, 196608 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 88);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                bottomSheetDialogHelper.m59708g();
                onDismiss.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86269g1.m270751C(toolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, bottomSheetDialogHelper, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m270750B(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m270751C(TripsUISheetToolbar tripsUISheetToolbar, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, C20475j c20475j, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270749A(tripsUISheetToolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m270752D(@NotNull final TripsUISelect startTime, final TripsUISelect tripsUISelect, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1915947267);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(startTime) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUISelect) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1915947267, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsScheduleTimeSelector (TripSelectDateTimeSheet.kt:198)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            if (tripsUISelect == null) {
                interfaceC3048aMo12172C.mo12271u(389490725);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "TripsScheduleTimeSelector_StartTime");
                interfaceC3048aMo12172C.mo12271u(151117150);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yw2.z0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86269g1.m270753E((TripsUIOption) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C86311u1.m270918c(modifierM15206a, startTime, (Function1) objMo12199O, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 390);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(389698456);
                Modifier modifierM15206a2 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), "TripsScheduleTimeSelector_StartTime");
                interfaceC3048aMo12172C.mo12271u(151120957);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: yw2.a1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86269g1.m270754F((TripsUIOption) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C86311u1.m270918c(modifierM15206a2, startTime, (Function1) objMo12199O2, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 384);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a3 = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), "TripsScheduleTimeSelector_EndTime");
                interfaceC3048aMo12172C.mo12271u(151129789);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: yw2.b1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86269g1.m270755G((TripsUIOption) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C86311u1.m270918c(modifierM15206a3, tripsUISelect, (Function1) objMo12199O3, interfaceC3048aMo12172C, (i15 & 112) | 384);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86269g1.m270756H(startTime, tripsUISelect, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m270753E(TripsUIOption tripsUIOption) {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m270754F(TripsUIOption tripsUIOption) {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m270755G(TripsUIOption tripsUIOption) {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m270756H(TripsUISelect tripsUISelect, TripsUISelect tripsUISelect2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270752D(tripsUISelect, tripsUISelect2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m270757I(final TripsUISheetToolbar tripsUISheetToolbar, final TripsUIScheduleItemContent tripsUIScheduleItemContent, final TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        TripsUISheetToolbar tripsUISheetToolbar2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1695655953);
        if ((i14 & 6) == 0) {
            tripsUISheetToolbar2 = tripsUISheetToolbar;
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUISheetToolbar2) ? 4 : 2) | i14;
        } else {
            tripsUISheetToolbar2 = tripsUISheetToolbar;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIScheduleItemContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsUITripScheduleItemPrimer) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1695655953, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsSelectDateTimeSheet (TripSelectDateTimeSheet.kt:104)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            boolean z14 = tripsUIScheduleItemContent != null;
            interfaceC3048aMo12172C.mo12271u(-447431183);
            boolean z15 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yw2.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86269g1.m270758J(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m270784x(tripsUISheetToolbar2, z14, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 14, 0);
            interfaceC3048aMo12172C.mo12271u(-447429464);
            if (tripsUIScheduleItemContent != null) {
                m270776p(tripsUIScheduleItemContent, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-447426449);
            if (tripsUITripScheduleItemPrimer == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                TripsUITripScheduleItineraryItemPrimer tripsUITripScheduleItineraryItemPrimer = tripsUITripScheduleItemPrimer.getTripsUITripScheduleItineraryItemPrimer();
                interfaceC3048aMo12172C.mo12271u(-447424867);
                if (tripsUITripScheduleItineraryItemPrimer != null) {
                    AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                    C86261e.m270742b(null, companion2.m146519c(tripsUITripScheduleItineraryItemPrimer.getScheduleDate()), tripsUITripScheduleItineraryItemPrimer.getItineraryId(), companion2.m146519c(tripsUITripScheduleItineraryItemPrimer.getItineraryItemId()), null, null, null, false, null, null, null, interfaceC3048aMo12172C, 0, 0, 2033);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer = tripsUITripScheduleItemPrimer.getTripsUITripScheduleTripItemPrimer();
                interfaceC3048aMo12172C.mo12271u(-447413594);
                if (tripsUITripScheduleTripItemPrimer == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    String tripId = tripsUITripScheduleTripItemPrimer.getTripId();
                    AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
                    C86267g.m270746b(null, companion3.m146519c(tripsUITripScheduleTripItemPrimer.getScheduleDate()), companion3.m146519c(tripsUITripScheduleTripItemPrimer.getItemId()), tripId, null, null, null, false, null, null, null, interfaceC3048a2, 0, 0, 2033);
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86269g1.m270759K(tripsUISheetToolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m270758J(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m270759K(TripsUISheetToolbar tripsUISheetToolbar, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m270757I(tripsUISheetToolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m270776p(@NotNull final TripsUIScheduleItemContent sheetContent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-83116184);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheetContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-83116184, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectDateTimeSheetContent (TripSelectDateTimeSheet.kt:137)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C90463m0.m270810K(C90463m0.m270837f0(sheetContent.getCard().getTripsUIScheduleItemReplayCard()), null, interfaceC3048aMo12172C, 0, 2);
            C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            C86302r1.m270905p(sheetContent.getDate().getTripsUIDateSelector(), null, interfaceC3048aMo12172C, 0, 2);
            C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            TripsUISelect tripsUISelect = sheetContent.getStartTime().getTripsUISelect();
            TripsUIScheduleItemContent.EndTime endTime = sheetContent.getEndTime();
            m270752D(tripsUISelect, endTime != null ? endTime.getTripsUISelect() : null, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            List<TripsUIScheduleItemContent.Button> listM63114a = sheetContent.m63114a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM63114a, 10));
            Iterator<T> it = listM63114a.iterator();
            while (it.hasNext()) {
                arrayList.add(((TripsUIScheduleItemContent.Button) it.next()).getTripsUIScheduleItemContentButton());
            }
            m270780t(arrayList, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86269g1.m270777q(sheetContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m270777q(TripsUIScheduleItemContent tripsUIScheduleItemContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m270776p(tripsUIScheduleItemContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m270778r(@NotNull final TripsUISheetToolbar toolbar, final TripsUIScheduleItemContent tripsUIScheduleItemContent, final TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUIScheduleItemContent tripsUIScheduleItemContent2;
        TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer2;
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1093395110);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(toolbar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            tripsUIScheduleItemContent2 = tripsUIScheduleItemContent;
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIScheduleItemContent2) ? 32 : 16;
        } else {
            tripsUIScheduleItemContent2 = tripsUIScheduleItemContent;
        }
        if ((i14 & 384) == 0) {
            tripsUITripScheduleItemPrimer2 = tripsUITripScheduleItemPrimer;
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsUITripScheduleItemPrimer2) ? 256 : 128;
        } else {
            tripsUITripScheduleItemPrimer2 = tripsUITripScheduleItemPrimer;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1093395110, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripSelectDateTimeSheetDialog (TripSelectDateTimeSheet.kt:49)");
            }
            C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(null, C76975c.m241308e(1340388277, true, new a(toolbar, tripsUIScheduleItemContent2, tripsUITripScheduleItemPrimer2, bottomSheetDialogHelper, onDismiss), interfaceC3048aMo12172C, 54), 0, 5, null), false, false, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86269g1.m270779s(toolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, bottomSheetDialogHelper, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m270779s(TripsUISheetToolbar tripsUISheetToolbar, TripsUIScheduleItemContent tripsUIScheduleItemContent, TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer, C20475j c20475j, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270778r(tripsUISheetToolbar, tripsUIScheduleItemContent, tripsUITripScheduleItemPrimer, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m270780t(@NotNull final List<TripsUIScheduleItemContentButton> buttons, InterfaceC3048a interfaceC3048a, final int i14) {
        TripsUIScheduleItemContentButton tripsUIScheduleItemContentButton;
        TripsUILinkActionButton.Button button;
        TripsUIScheduleItemButton.Button button2;
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1153145700);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(buttons) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1153145700, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsScheduleDateTimeSheetButtons (TripSelectDateTimeSheet.kt:224)");
            }
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            interfaceC3048aMo12172C.mo12271u(359863842);
            for (TripsUIScheduleItemContentButton tripsUIScheduleItemContentButton2 : buttons) {
                TripsUIScheduleItemButton tripsUIScheduleItemButton = tripsUIScheduleItemContentButton2.getTripsUIScheduleItemButton();
                TripsUIButton tripsUIButton = (tripsUIScheduleItemButton == null || (button2 = tripsUIScheduleItemButton.getButton()) == null) ? null : button2.getTripsUIButton();
                interfaceC3048aMo12172C.mo12271u(359866113);
                if (tripsUIButton == null) {
                    tripsUIScheduleItemContentButton = tripsUIScheduleItemContentButton2;
                } else {
                    TripsUIButton tripsUIButton2 = tripsUIButton;
                    AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "TripsScheduleSubmitButton");
                    interfaceC3048aMo12172C.mo12271u(273971358);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: yw2.w0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C86269g1.m270781u((UisPrimeClientSideAnalytics) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    tripsUIScheduleItemContentButton = tripsUIScheduleItemContentButton2;
                    C65974h.m207033p(tripsUIButton2, primary, modifierM15206a, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 25008, 4);
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUILinkActionButton tripsUILinkActionButton = tripsUIScheduleItemContentButton.getTripsUILinkActionButton();
                TripsUIButton tripsUIButton3 = (tripsUILinkActionButton == null || (button = tripsUILinkActionButton.getButton()) == null) ? null : button.getTripsUIButton();
                interfaceC3048aMo12172C.mo12271u(359876294);
                if (tripsUIButton3 != null) {
                    AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                    Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "TripsScheduleLinkButton");
                    interfaceC3048aMo12172C.mo12271u(273981508);
                    final TripsUIScheduleItemContentButton tripsUIScheduleItemContentButton3 = tripsUIScheduleItemContentButton;
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC80867b) | interfaceC3048aMo12172C.mo12203Q(tripsUIScheduleItemContentButton3);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: yw2.x0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C86269g1.m270782v(interfaceC80867b, tripsUIScheduleItemContentButton3, (UisPrimeClientSideAnalytics) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C65974h.m207033p(tripsUIButton3, tertiary, modifierM15206a2, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 432, 4);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86269g1.m270783w(buttons, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m270781u(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m270782v(InterfaceC80867b interfaceC80867b, TripsUIScheduleItemContentButton tripsUIScheduleItemContentButton, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        interfaceC80867b.navigate(C80871f.m255878i(tripsUIScheduleItemContentButton.getTripsUILinkActionButton().getLinkAction().getTripsUiLinkAction()));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m270783w(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270780t(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270784x(t50.TripsUISheetToolbar r23, boolean r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C86269g1.m270784x(t50.g4, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m270785y(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m270786z(TripsUISheetToolbar tripsUISheetToolbar, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270784x(tripsUISheetToolbar, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
