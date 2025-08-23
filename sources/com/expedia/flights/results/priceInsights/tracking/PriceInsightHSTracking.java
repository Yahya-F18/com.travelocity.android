package com.expedia.flights.results.priceInsights.tracking;

import com.expedia.bookings.androidcommon.uilistitem.DisplayAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightHSTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;", "", "trackCardClick", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "trackImpression", "displayAnalytics", "Lcom/expedia/bookings/androidcommon/uilistitem/DisplayAnalytics;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PriceInsightHSTracking {
    void trackCardClick(@NotNull SDUIAnalytics analytics);

    void trackImpression(@NotNull DisplayAnalytics displayAnalytics);
}
