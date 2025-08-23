package com.expedia.cars.utils;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import tl.CarAction;
import tl.CarAnalytics;

/* compiled from: AnalyticsExtensions.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b*\u00020\r¢\u0006\u0004\b\u000b\u0010\u000e\u001a\u001d\u0010\u0002\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lke/l;", "Ltl/j;", "toCarAnalytics", "(Lke/l;)Ltl/j;", "", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "toPageIdentity", "(Ljava/util/Map;)Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "", "Lkotlin/Pair;", "", "toAnalytics", "(Lke/l;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)Ljava/util/List;", "(Lkotlin/Pair;)Ltl/j;", "Ltl/a;", "toCarAction", "(Ltl/j;)Ltl/a;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AnalyticsExtensionsKt {
    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull ClientSideAnalytics c40191l) {
        Intrinsics.checkNotNullParameter(c40191l, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(c40191l.getReferrerId(), c40191l.getLinkName()));
    }

    @NotNull
    public static final CarAction toCarAction(@NotNull CarAnalytics c73013j) {
        Intrinsics.checkNotNullParameter(c73013j, "<this>");
        return new CarAction(EnumC47048bv.f188813R, "close_btn", new CarAction.Analytics("", c73013j));
    }

    @NotNull
    public static final CarAnalytics toCarAnalytics(@NotNull ClientSideAnalytics c40191l) {
        Intrinsics.checkNotNullParameter(c40191l, "<this>");
        return new CarAnalytics("", c40191l.getLinkName(), c40191l.getReferrerId());
    }

    public static final UISPrimeData.PageIdentity toPageIdentity(@NotNull Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (!map.containsKey(CarConstants.KEY_FUNNEL_LOCATION) || !map.containsKey(CarConstants.KEY_LINE_OF_BUSINESS) || !map.containsKey(CarConstants.KEY_PAGE_IDENTIFIER)) {
            return null;
        }
        Object obj = map.get(CarConstants.KEY_FUNNEL_LOCATION);
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = map.get(CarConstants.KEY_LINE_OF_BUSINESS);
        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = map.get(CarConstants.KEY_PAGE_IDENTIFIER);
        Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.String");
        return new UISPrimeData.PageIdentity(iIntValue, (String) obj2, (String) obj3);
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull FilterAnalytics filterAnalytics) {
        Intrinsics.checkNotNullParameter(filterAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(filterAnalytics.getReferrerId(), filterAnalytics.getLinkName()));
    }

    @NotNull
    public static final CarAnalytics toCarAnalytics(@NotNull Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return new CarAnalytics("", pair.m122970e(), pair.m122971f());
    }
}
