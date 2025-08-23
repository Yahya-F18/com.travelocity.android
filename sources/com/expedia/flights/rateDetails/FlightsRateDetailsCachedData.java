package com.expedia.flights.rateDetails;

import com.expedia.bookings.data.flights.FlightSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsJourneyAvailableFares;

/* compiled from: FlightsRateDetailsCachedData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R!\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParams", "", "Lwr/e9;", "flightsDetailsAndFareInfoArray", "", "numberOfLegs", "Lcom/expedia/flights/rateDetails/JourneyDetails;", "journeyDetails", "<init>", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;[Lwr/e9;Ljava/lang/Integer;[Lcom/expedia/flights/rateDetails/JourneyDetails;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getFlightSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "[Lwr/e9;", "getFlightsDetailsAndFareInfoArray", "()[Lwr/e9;", "Ljava/lang/Integer;", "getNumberOfLegs", "()Ljava/lang/Integer;", "[Lcom/expedia/flights/rateDetails/JourneyDetails;", "getJourneyDetails", "()[Lcom/expedia/flights/rateDetails/JourneyDetails;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsCachedData {
    public static final int $stable = 8;
    private final FlightSearchParams flightSearchParams;

    @NotNull
    private final FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray;
    private final JourneyDetails[] journeyDetails;
    private final Integer numberOfLegs;

    public FlightsRateDetailsCachedData(FlightSearchParams flightSearchParams, @NotNull FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray, Integer num, JourneyDetails[] journeyDetailsArr) {
        Intrinsics.checkNotNullParameter(flightsDetailsAndFareInfoArray, "flightsDetailsAndFareInfoArray");
        this.flightSearchParams = flightSearchParams;
        this.flightsDetailsAndFareInfoArray = flightsDetailsAndFareInfoArray;
        this.numberOfLegs = num;
        this.journeyDetails = journeyDetailsArr;
    }

    public final FlightSearchParams getFlightSearchParams() {
        return this.flightSearchParams;
    }

    @NotNull
    public final FlightsJourneyAvailableFares[] getFlightsDetailsAndFareInfoArray() {
        return this.flightsDetailsAndFareInfoArray;
    }

    public final JourneyDetails[] getJourneyDetails() {
        return this.journeyDetails;
    }

    public final Integer getNumberOfLegs() {
        return this.numberOfLegs;
    }

    public /* synthetic */ FlightsRateDetailsCachedData(FlightSearchParams flightSearchParams, FlightsJourneyAvailableFares[] flightsJourneyAvailableFaresArr, Integer num, JourneyDetails[] journeyDetailsArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightSearchParams, flightsJourneyAvailableFaresArr, num, (i14 & 8) != 0 ? null : journeyDetailsArr);
    }
}
