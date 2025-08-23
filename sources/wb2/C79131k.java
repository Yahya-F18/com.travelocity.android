package wb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Map;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly.LodgingPriceInsightTrackingView;
import md0.n22;
import md0.p32;
import md0.r22;
import p662v4.C77246a;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vb2.AlertMessageAnalytics;
import vb2.BellIconAnalytics;
import vb2.C77539a0;
import vb2.C77569k0;
import vb2.LodgingPriceAlertsState;
import vb2.PriceAlertsAnalytics;
import zk2.InterfaceC87968d;

/* compiled from: LodgingPriceAlertsInsightLegacy.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\t\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lwb2/l;", "lodgingPriceAlertsViewModel", "Lzk2/d;", "permissionHandler", "Lkotlin/Function0;", "", "onBellClick", "Lly/g;", "view", PhoneLaunchActivity.TAG, "(Lwb2/l;Lzk2/d;Lkotlin/jvm/functions/Function0;Lly/g;Landroidx/compose/runtime/a;I)V", "h", "(Lwb2/l;Lly/g;Lzk2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wb2.k */
/* loaded from: classes19.dex */
public final class C79131k {
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249426f(wb2.InterfaceC79132l r9, @org.jetbrains.annotations.NotNull zk2.InterfaceC87968d r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r11, ly.LodgingPriceInsightTrackingView r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79131k.m249426f(wb2.l, zk2.d, kotlin.jvm.functions.Function0, ly.g, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: g */
    public static final Unit m249427g(InterfaceC79132l interfaceC79132l, InterfaceC87968d interfaceC87968d, Function0 function0, LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249426f(interfaceC79132l, interfaceC87968d, function0, lodgingPriceInsightTrackingView, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m249428h(final InterfaceC79132l interfaceC79132l, final LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, final InterfaceC87968d interfaceC87968d, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2073986530);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC79132l) : interfaceC3048aMo12172C.mo12203Q(interfaceC79132l) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingPriceInsightTrackingView) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC87968d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2073986530, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.PriceAlertsBellAndDescriptionContent (LodgingPriceAlertsInsightLegacy.kt:41)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC79132l.mo249442v2(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) ((AbstractC76863d) interfaceC53426d3M242495c.getValue()).mo240752a();
            final p32 subscriptionStatusType = lodgingPriceAlertsState != null ? lodgingPriceAlertsState.getSubscriptionStatusType() : null;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            LodgingPriceAlertsState lodgingPriceAlertsState2 = (LodgingPriceAlertsState) ((AbstractC76863d) interfaceC53426d3M242495c.getValue()).mo240752a();
            interfaceC3048aMo12172C.mo12271u(-870756872);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingPriceInsightTrackingView) | interfaceC3048aMo12172C.mo12268t(subscriptionStatusType) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wb2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79131k.m249429i(lodgingPriceInsightTrackingView, subscriptionStatusType, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function03 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-870749177);
            boolean zMo12203Q2 = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC79132l))) | interfaceC3048aMo12172C.mo12203Q(lodgingPriceInsightTrackingView) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(subscriptionStatusType) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                final p32 p32Var = subscriptionStatusType;
                i16 = i15;
                Function0 function04 = new Function0() { // from class: wb2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79131k.m249430j(interfaceC79132l, tracking, lodgingPriceInsightTrackingView, p32Var, function02);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function04);
                objMo12199O2 = function04;
            } else {
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            C77569k0.m243384h(lodgingPriceInsightTrackingView, lodgingPriceAlertsState2, interfaceC87968d, function03, (Function0) objMo12199O2, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (i16 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wb2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79131k.m249432l(interfaceC79132l, lodgingPriceInsightTrackingView, interfaceC87968d, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m249429i(LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, p32 p32Var, InterfaceC74590v interfaceC74590v) {
        PriceAlertsAnalytics priceAlertsAnalyticsM243284i;
        Map<p32, BellIconAnalytics> mapM243401b;
        BellIconAnalytics bellIconAnalytics;
        ClientSideImpressionEventAnalytics impression;
        if (lodgingPriceInsightTrackingView != null && (priceAlertsAnalyticsM243284i = C77539a0.m243284i(lodgingPriceInsightTrackingView)) != null && (mapM243401b = priceAlertsAnalyticsM243284i.m243401b()) != null && (bellIconAnalytics = mapM243401b.get(p32Var)) != null && (impression = bellIconAnalytics.getImpression()) != null) {
            C68042r.m213551n(interfaceC74590v, impression);
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m249430j(InterfaceC79132l interfaceC79132l, final InterfaceC74590v interfaceC74590v, final LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, p32 p32Var, Function0 function0) {
        PriceAlertsAnalytics priceAlertsAnalyticsM243284i;
        Map<p32, BellIconAnalytics> mapM243401b;
        BellIconAnalytics bellIconAnalytics;
        interfaceC79132l.mo249440X0(new Function2() { // from class: wb2.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C79131k.m249431k(lodgingPriceInsightTrackingView, interfaceC74590v, (r22) obj, (n22) obj2);
            }
        });
        C68042r.m213549l(interfaceC74590v, (lodgingPriceInsightTrackingView == null || (priceAlertsAnalyticsM243284i = C77539a0.m243284i(lodgingPriceInsightTrackingView)) == null || (mapM243401b = priceAlertsAnalyticsM243284i.m243401b()) == null || (bellIconAnalytics = mapM243401b.get(p32Var)) == null) ? null : bellIconAnalytics.getInteraction());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m249431k(LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, InterfaceC74590v interfaceC74590v, r22 subscriptionStatusType, n22 trackingToastType) {
        Map<r22, Map<n22, AlertMessageAnalytics>> mapM243277b;
        Map<n22, AlertMessageAnalytics> map;
        AlertMessageAnalytics alertMessageAnalytics;
        ClientSideImpressionEventAnalytics impression;
        Intrinsics.checkNotNullParameter(subscriptionStatusType, "subscriptionStatusType");
        Intrinsics.checkNotNullParameter(trackingToastType, "trackingToastType");
        if (lodgingPriceInsightTrackingView != null && (mapM243277b = C77539a0.m243277b(lodgingPriceInsightTrackingView)) != null && (map = mapM243277b.get(subscriptionStatusType)) != null && (alertMessageAnalytics = map.get(trackingToastType)) != null && (impression = alertMessageAnalytics.getImpression()) != null) {
            C68042r.m213551n(interfaceC74590v, impression);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m249432l(InterfaceC79132l interfaceC79132l, LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, InterfaceC87968d interfaceC87968d, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249428h(interfaceC79132l, lodgingPriceInsightTrackingView, interfaceC87968d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
