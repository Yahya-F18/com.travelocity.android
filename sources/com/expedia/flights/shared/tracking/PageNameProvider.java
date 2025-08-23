package com.expedia.flights.shared.tracking;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageNameProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/PageNameProvider;", "", "getFlightResultsPageName", "", FlightsConstants.LEG_NUMBER, "", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "shouldAvoidSuffix", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PageNameProvider {

    /* compiled from: PageNameProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ String getFlightResultsPageName$default(PageNameProvider pageNameProvider, int i14, FlightSearchParams.TripType tripType, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFlightResultsPageName");
            }
            if ((i15 & 4) != 0) {
                z14 = false;
            }
            return pageNameProvider.getFlightResultsPageName(i14, tripType, z14);
        }
    }

    @NotNull
    String getFlightResultsPageName(int legNumber, @NotNull FlightSearchParams.TripType tripType, boolean shouldAvoidSuffix);
}
