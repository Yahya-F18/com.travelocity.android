package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;

/* compiled from: FlightRecentSearchCardTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/tracking/FlightRecentSearchCardTrackingImpl;", "Lcom/expedia/bookings/tracking/FlightRecentSearchCardTracking;", "Lcom/expedia/bookings/tracking/RecentSearchCardTracking;", "<init>", "()V", "trackFlightClicked", "", "tripPosition", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightRecentSearchCardTrackingImpl extends RecentSearchCardTracking implements FlightRecentSearchCardTracking {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.tracking.FlightRecentSearchCardTracking
    public void trackFlightClicked(int tripPosition) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.LS.SP." + toOneBasedPosition(tripPosition) + ".FSR");
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "Launch.SP.Flight");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "Scratchpad", null, false, null, 14, null);
    }
}
