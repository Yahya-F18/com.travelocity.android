package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsPageIdentityProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "", "getResultsPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", FlightsConstants.LEG_NUMBER, "", "getRateDetailsPageIdentity", "setTripType", "", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsPageIdentityProvider {

    /* compiled from: FlightsPageIdentityProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void setTripType(@NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull FlightSearchParams.TripType tripType) {
            Intrinsics.checkNotNullParameter(tripType, "tripType");
        }
    }

    @NotNull
    UISPrimeData.PageIdentity getRateDetailsPageIdentity();

    @NotNull
    UISPrimeData.PageIdentity getResultsPageIdentity(int legNumber);

    void setTripType(@NotNull FlightSearchParams.TripType tripType);
}
