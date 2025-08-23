package pw2;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import po0.Event;
import po0.NoteMenuSelected;
import pw2.C61428m2;
import re.IconFragment;
import rz2.C66903q;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import u90.TripsUIItineraryCardMenu;
import vj0.InterfaceC77835d;
import x50.TripsUIGraphicTrigger;
import x50.TripsUIMenu;

/* compiled from: TripItineraryThreeDotMenu.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltz2/v;", "tracking", "Lcq1/j;", "bottomSheetDialogHelper", "Lu90/k3;", "tripsUIItineraryCardMenu", "", "e", "(Landroidx/compose/ui/Modifier;Ltz2/v;Lcq1/j;Lu90/k3;Landroidx/compose/runtime/a;II)V", "", "Lu90/k3$a;", "menuItems", "i", "(Lcq1/j;Ljava/util/List;)V", "Lk50/c;", "Lpo0/b;", "k", "(Lk50/c;)Lpo0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.m2 */
/* loaded from: classes2.dex */
public final class C61428m2 {

    /* compiled from: TripItineraryThreeDotMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.m2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIItineraryCardMenu.Item> f244283d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f244284e;

        public a(List<TripsUIItineraryCardMenu.Item> list, C20475j c20475j) {
            this.f244283d = list;
            this.f244284e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m191900i(C20475j c20475j, InterfaceC77835d interfaceC77835d, List signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            c20475j.m59708g();
            Iterator it = signals.iterator();
            while (it.hasNext()) {
                interfaceC77835d.publish((AbstractC74249l0) it.next());
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m191901k(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m191902h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(779879923, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.handleItineraryMenuClick.<anonymous> (TripItineraryThreeDotMenu.kt:88)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
            List<TripsUIItineraryCardMenu.Item> list = this.f244283d;
            interfaceC3048a.mo12271u(-1269570616);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f244284e) | interfaceC3048a.mo12203Q(interfaceC77835d);
            final C20475j c20475j = this.f244284e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.k2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61428m2.a.m191900i(c20475j, interfaceC77835d, (List) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1269574469);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f244284e);
            final C20475j c20475j2 = this.f244284e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: pw2.l2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61428m2.a.m191901k(c20475j2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C61466s1.m192000t(list, c2738f2M10779j, function1, (Function0) objMo12199O2, interfaceC3048a, C2738f2.f14586e << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191902h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191891e(androidx.compose.p019ui.Modifier r22, tz2.InterfaceC74590v r23, @org.jetbrains.annotations.NotNull final kotlin.C20475j r24, final u90.TripsUIItineraryCardMenu r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61428m2.m191891e(androidx.compose.ui.Modifier, tz2.v, cq1.j, u90.k3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m191892f(IconFragment iconFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, iconFragment.getDescription());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m191893g(InterfaceC74590v interfaceC74590v, TripsUIMenu tripsUIMenu, C20475j c20475j, List list) {
        TripsUIGraphicTrigger.GraphTriggerClickstreamAnalytics graphTriggerClickstreamAnalytics;
        TripsUIGraphicTrigger.Analytics analytics;
        TripsUIGraphicTrigger tripsUIGraphicTrigger = tripsUIMenu.getTrigger().getTripsUIMenuTrigger().getTripsUIGraphicTrigger();
        C68042r.m213549l(interfaceC74590v, (tripsUIGraphicTrigger == null || (analytics = tripsUIGraphicTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        TripsUIGraphicTrigger tripsUIGraphicTrigger2 = tripsUIMenu.getTrigger().getTripsUIMenuTrigger().getTripsUIGraphicTrigger();
        if (tripsUIGraphicTrigger2 != null && (graphTriggerClickstreamAnalytics = tripsUIGraphicTrigger2.getGraphTriggerClickstreamAnalytics()) != null) {
            interfaceC74590v.track(m191897k(graphTriggerClickstreamAnalytics.getTripsUIClickstreamAnalytics()), graphTriggerClickstreamAnalytics.getTripsUIClickstreamAnalytics().getPayload());
        }
        m191895i(c20475j, list);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m191894h(Modifier modifier, InterfaceC74590v interfaceC74590v, C20475j c20475j, TripsUIItineraryCardMenu tripsUIItineraryCardMenu, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191891e(modifier, interfaceC74590v, c20475j, tripsUIItineraryCardMenu, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m191895i(@NotNull final C20475j bottomSheetDialogHelper, @NotNull List<TripsUIItineraryCardMenu.Item> menuItems) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: pw2.g2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C61428m2.m191896j(bottomSheetDialogHelper);
            }
        }, C76975c.m241306c(779879923, true, new a(menuItems, bottomSheetDialogHelper)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: j */
    public static final Unit m191896j(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final NoteMenuSelected m191897k(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new NoteMenuSelected(new Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }
}
