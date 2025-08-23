package com.expedia.shopping.flights.search.tracking;

import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.legacy.tracking.FlightCabinClassTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchTracking.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/tracking/FlightsSearchTracking;", "Lcom/expedia/legacy/tracking/FlightCabinClassTracking;", "trackSearchClick", "", "flightSearchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "isGreedyCallAborted", "", "carnivalTracking", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "trackSearchPageLoad", "trackFlightSearchFormInteraction", "actionLabel", "", "trackFlightSearchFormInteracted", "trackRecentSearchDisplayed", "count", "", "trackRecentSearchItemClicked", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface FlightsSearchTracking extends FlightCabinClassTracking {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String FLIGHTS_SEARCH_FORM_CHANGE_PREFIX = "App.Flight.DS.";

    @NotNull
    public static final String FLIGHTS_SEARCH_FORM_INTERACTED = "App.Flight.DS.Form.Interacted";

    @NotNull
    public static final String FLIGHT_DESTINATION = "Destination";

    @NotNull
    public static final String FLIGHT_ORIGIN = "Origin";

    @NotNull
    public static final String FLIGHT_RS_ITEMS_TEMPLATE = "App.Flight.Dest.Search.RS.";

    @NotNull
    public static final String FLIGHT_RS_ITEM_CLICK_TEMPLATE = "App.Flight.Dest.Search.RS.Clicked.";

    @NotNull
    public static final String FLIGHT_SEARCH = "App.Flight.Dest-Search";

    @NotNull
    public static final String FLIGHT_SEARCH_FORM_INTERACTION = "App.Flight.Dest.Search.";

    @NotNull
    public static final String TAG = "FlightsSearchOmnitureTracking";

    /* compiled from: FlightsSearchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/tracking/FlightsSearchTracking$Companion;", "", "<init>", "()V", "TAG", "", "FLIGHTS_SEARCH_FORM_CHANGE_PREFIX", "FLIGHT_SEARCH", "FLIGHT_SEARCH_FORM_INTERACTION", "FLIGHTS_SEARCH_FORM_INTERACTED", "FLIGHT_RS_ITEMS_TEMPLATE", "FLIGHT_RS_ITEM_CLICK_TEMPLATE", "FLIGHT_ORIGIN", "FLIGHT_DESTINATION", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String FLIGHTS_SEARCH_FORM_CHANGE_PREFIX = "App.Flight.DS.";

        @NotNull
        public static final String FLIGHTS_SEARCH_FORM_INTERACTED = "App.Flight.DS.Form.Interacted";

        @NotNull
        public static final String FLIGHT_DESTINATION = "Destination";

        @NotNull
        public static final String FLIGHT_ORIGIN = "Origin";

        @NotNull
        public static final String FLIGHT_RS_ITEMS_TEMPLATE = "App.Flight.Dest.Search.RS.";

        @NotNull
        public static final String FLIGHT_RS_ITEM_CLICK_TEMPLATE = "App.Flight.Dest.Search.RS.Clicked.";

        @NotNull
        public static final String FLIGHT_SEARCH = "App.Flight.Dest-Search";

        @NotNull
        public static final String FLIGHT_SEARCH_FORM_INTERACTION = "App.Flight.Dest.Search.";

        @NotNull
        public static final String TAG = "FlightsSearchOmnitureTracking";

        private Companion() {
        }
    }

    /* compiled from: FlightsSearchTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackSearchClick$default(FlightsSearchTracking flightsSearchTracking, FlightSearchParams flightSearchParams, boolean z14, CarnivalTracking carnivalTracking, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackSearchClick");
            }
            if ((i14 & 2) != 0) {
                z14 = true;
            }
            flightsSearchTracking.trackSearchClick(flightSearchParams, z14, carnivalTracking);
        }
    }

    void trackFlightSearchFormInteracted();

    void trackFlightSearchFormInteraction(@NotNull String actionLabel);

    void trackRecentSearchDisplayed(int count);

    void trackRecentSearchItemClicked(int index, int count);

    void trackSearchClick(@NotNull FlightSearchParams flightSearchParams, boolean isGreedyCallAborted, @NotNull CarnivalTracking carnivalTracking);

    void trackSearchPageLoad();
}
