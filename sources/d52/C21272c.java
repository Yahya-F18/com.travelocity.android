package d52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: TrackingExtensions.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00112\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ltz2/v;", "Llq/j;", "clientAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Llq/j;)V", "Llq/p1;", "d", "(Ltz2/v;Llq/p1;)V", "Llq/q2;", "analytics", "e", "(Ltz2/v;Llq/q2;)V", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, PhoneLaunchActivity.TAG, "(Ltz2/v;Llq/q2;Lmd0/vr0;)V", "Lke/m4;", "b", "(Ltz2/v;Lke/m4;Lmd0/vr0;)V", "", "Lke/m4$a;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/Map;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d52.c */
/* loaded from: classes19.dex */
public final class C21272c {
    @NotNull
    /* renamed from: a */
    public static final Map<String, String> m62462a(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public static final void m62463b(@NotNull InterfaceC74590v interfaceC74590v, @NotNull UisPrimeClientSideAnalytics analytics, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        interfaceC74590v.trackEvent(analytics.getReferrerId(), analytics.getLinkName(), vr0Var != null ? vr0Var.getRawValue() : null, m62462a(analytics.m120756c()));
    }

    /* renamed from: c */
    public static final void m62464c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClientActionFragment clientAction) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Iterator<T> it = clientAction.m140951b().iterator();
        while (it.hasNext()) {
            C68042r.m213549l(interfaceC74590v, ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
        }
    }

    /* renamed from: d */
    public static final void m62465d(@NotNull InterfaceC74590v interfaceC74590v, @NotNull FlightsAction clientAction) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Iterator<T> it = clientAction.m141397b().iterator();
        while (it.hasNext()) {
            m62466e(interfaceC74590v, ((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics());
        }
    }

    /* renamed from: e */
    public static final void m62466e(@NotNull InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (flightsAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName(), null, null, 12, null);
        }
    }

    /* renamed from: f */
    public static final void m62467f(@NotNull InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (flightsAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName(), vr0Var != null ? vr0Var.getRawValue() : null, null, 8, null);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m62468g(InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, vr0 vr0Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            vr0Var = null;
        }
        m62463b(interfaceC74590v, uisPrimeClientSideAnalytics, vr0Var);
    }
}
