package com.expedia.bookings.launch.trip;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripLaunchTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackTripCardClick", "", "trackFlightCardClick", "status", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;", "trackSeeAllUpcomingTripButtonClick", "trackSeeAllPossibleTripButtonClick", "trackTripPlanningClick", "position", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripLaunchTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackFlightCardClick(@NotNull FlightItinSegmentSummaryViewModelImpl.FlightStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.TACS.24hrFlight." + status.getText()), "App Landing", null, false, null, 14, null);
    }

    public final void trackSeeAllPossibleTripButtonClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.TACS.SeeAllPossible"), "App Landing", null, false, null, 14, null);
    }

    public final void trackSeeAllUpcomingTripButtonClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.TACS.SeeAllTrips"), "App Landing", null, false, null, 14, null);
    }

    public final void trackTripCardClick() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.TACS.DestinationTile"), "App Landing", null, false, null, 14, null);
    }

    public final void trackTripPlanningClick(int position) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS.Trip.Planning." + (position + 1)), "App Landing", null, false, null, 14, null);
    }
}
