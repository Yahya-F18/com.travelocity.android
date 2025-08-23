package com.expedia.bookings.launch.tripplanning;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;

/* compiled from: TripPlanningTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/tripplanning/TripPlanningTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackTripPlanningCardClick", "", "trackPossibleTripCarouselItemClick", "pos", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripPlanningTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackPossibleTripCarouselItemClick(int pos) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Trip.Planning." + (pos + 1)), "App Landing", null, false, null, 14, null);
    }

    public final void trackTripPlanningCardClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Trip.Planning"), "App Landing", null, false, null, 14, null);
    }
}
