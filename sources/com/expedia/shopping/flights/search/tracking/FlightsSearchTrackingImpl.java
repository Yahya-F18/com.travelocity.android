package com.expedia.shopping.flights.search.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.shopping.flights.tracking.FlightsOmnitureTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/tracking/FlightsSearchTrackingImpl;", "Lcom/expedia/shopping/flights/search/tracking/FlightsSearchTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackSearchClick", "", "flightSearchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "isGreedyCallAborted", "", "carnivalTracking", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "trackSearchPageLoad", "trackFlightSearchFormInteraction", "actionLabel", "", "trackFlightSearchFormInteracted", "trackRecentSearchDisplayed", "count", "", "trackRecentSearchItemClicked", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "trackFlightCabinClassViewDisplayed", "trackFlightCabinClassSelect", "cabinClass", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightsSearchTrackingImpl extends OmnitureTracking implements FlightsSearchTracking {
    public static final int $stable = 0;

    @Override // com.expedia.legacy.tracking.FlightCabinClassTracking
    public void trackFlightCabinClassSelect(@NotNull String cabinClass) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        FlightsOmnitureTracking.INSTANCE.trackFlightCabinClassSelect(cabinClass);
    }

    @Override // com.expedia.legacy.tracking.FlightCabinClassTracking
    public void trackFlightCabinClassViewDisplayed() {
        FlightsOmnitureTracking.INSTANCE.trackFlightCabinClassViewDisplayed();
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchTracking
    public void trackFlightSearchFormInteracted() {
        Log.m40552d("OmnitureTracking", "Tracking \"App.Flight.DS.Form.Interacted\" interaction...");
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setEvar(28, "App.Flight.DS.Form.Interacted");
        freshTrackingObject.setProp(16, "App.Flight.DS.Form.Interacted");
        AppAnalytics.trackLink$default(freshTrackingObject, "Form Interaction", null, false, null, 14, null);
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchTracking
    public void trackFlightSearchFormInteraction(@NotNull String actionLabel) {
        Intrinsics.checkNotNullParameter(actionLabel, "actionLabel");
        OmnitureTracking.createAndTrackLinkEvent("App.Flight.Dest.Search." + actionLabel, "Flight Search Form Interaction");
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchTracking
    public void trackRecentSearchDisplayed(int count) {
        OmnitureTracking.createAndTrackLinkEvent("App.Flight.Dest.Search.RS." + count, "Flight Recent Search items displayed");
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchTracking
    public void trackRecentSearchItemClicked(int index, int count) {
        OmnitureTracking.createAndTrackLinkEvent("App.Flight.Dest.Search.RS.Clicked." + index + TypeaheadConstants.DOT_VALUE + count, "Flight Recent Search item Clicked");
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchTracking
    public void trackSearchClick(@NotNull FlightSearchParams flightSearchParams, boolean isGreedyCallAborted, @NotNull CarnivalTracking carnivalTracking) {
        SuggestionV4.RegionNames regionNames;
        Intrinsics.checkNotNullParameter(flightSearchParams, "flightSearchParams");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.Flight.DS.Search.Clicked");
        appAnalyticsCreateTrackLinkEvent.appendEvents(isGreedyCallAborted ? "event334" : "event333");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "Search Button Clicked", null, false, null, 14, null);
        SuggestionV4 destination = flightSearchParams.getDestination();
        carnivalTracking.trackFlightSearch((destination == null || (regionNames = destination.regionNames) == null) ? null : regionNames.fullName, flightSearchParams.getAdults(), flightSearchParams.getDepartureDate());
    }

    @Override // com.expedia.shopping.flights.search.tracking.FlightsSearchTracking
    public void trackSearchPageLoad() {
        AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
        freshTrackingObject.setAppState("App.Flight.Dest-Search");
        freshTrackingObject.setEvar(18, "App.Flight.Dest-Search");
        freshTrackingObject.setEvar(2, "D=c2");
        freshTrackingObject.track();
    }
}
