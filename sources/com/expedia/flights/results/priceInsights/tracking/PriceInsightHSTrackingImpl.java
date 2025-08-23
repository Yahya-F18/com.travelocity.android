package com.expedia.flights.results.priceInsights.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.uilistitem.DisplayAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightHSTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTrackingImpl;", "Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackCardClick", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "trackImpression", "displayAnalytics", "Lcom/expedia/bookings/androidcommon/uilistitem/DisplayAnalytics;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceInsightHSTrackingImpl extends OmnitureTracking implements PriceInsightHSTracking {
    public static final int $stable = 0;

    @Override // com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTracking
    public void trackCardClick(@NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(analytics.getRefId());
        String eVar12 = analytics.getEVar12();
        if (eVar12 != null) {
            appAnalyticsCreateTrackLinkEvent.setEvar(12, eVar12);
        }
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, analytics.getLink(), null, false, null, 14, null);
    }

    @Override // com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTracking
    public void trackImpression(@NotNull DisplayAnalytics displayAnalytics) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(displayAnalytics.getReferrerId()), displayAnalytics.getEvent(), null, false, null, 14, null);
    }
}
