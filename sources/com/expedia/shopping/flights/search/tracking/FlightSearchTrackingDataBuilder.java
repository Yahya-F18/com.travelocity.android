package com.expedia.shopping.flights.search.tracking;

import com.expedia.analytics.legacy.data.FlightSearchTrackingData;
import com.expedia.analytics.legacy.omnitureData.AbstractTrackingDataBuilder;
import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchTrackingDataBuilder.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\fH\u0002J\u0016\u0010\u0013\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002R\u001a\u0010\u0005\u001a\u00020\u0002X\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/tracking/FlightSearchTrackingDataBuilder;", "Lcom/expedia/analytics/legacy/omnitureData/AbstractTrackingDataBuilder;", "Lcom/expedia/analytics/legacy/data/FlightSearchTrackingData;", "<init>", "()V", "trackingData", "getTrackingData", "()Lcom/expedia/analytics/legacy/data/FlightSearchTrackingData;", "setTrackingData", "(Lcom/expedia/analytics/legacy/data/FlightSearchTrackingData;)V", "searchParams", "", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchResponse", "flightLegs", "", "Lcom/expedia/bookings/data/flights/FlightLeg;", "build", "populateSearchParamFields", "populateSearchResponseFields", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightSearchTrackingDataBuilder extends AbstractTrackingDataBuilder<FlightSearchTrackingData> {
    public static final int $stable = 8;

    @NotNull
    private FlightSearchTrackingData trackingData = new FlightSearchTrackingData();

    private final void populateSearchParamFields(FlightSearchParams searchParams) {
        if (searchParams.getTripType() == FlightSearchParams.TripType.MULTI_DEST) {
            List<FlightMultiDestinationSearchParam> trips = searchParams.getTrips();
            if (trips != null) {
                getTrackingData().setDepartureAirport(((FlightMultiDestinationSearchParam) CollectionsKt.m123361v0(trips)).getDepartureAirport());
                getTrackingData().setArrivalAirport(((FlightMultiDestinationSearchParam) CollectionsKt.m123304G0(trips)).getArrivalAirport());
                getTrackingData().setDepartureDate(((FlightMultiDestinationSearchParam) CollectionsKt.m123361v0(trips)).getDepartureDate());
                getTrackingData().setReturnDate(((FlightMultiDestinationSearchParam) CollectionsKt.m123304G0(trips)).getDepartureDate());
            }
        } else {
            getTrackingData().setDepartureAirport(searchParams.getDepartureAirport());
            getTrackingData().setArrivalAirport(searchParams.getArrivalAirport());
            getTrackingData().setDepartureDate(searchParams.getDepartureDate());
            getTrackingData().setReturnDate(searchParams.getReturnDate());
        }
        getTrackingData().setAdults(searchParams.getAdults());
        getTrackingData().setChildren(searchParams.getChildren());
        getTrackingData().setGuests(searchParams.getGuests());
        getTrackingData().setInfantSeatingInLap(searchParams.getInfantSeatingInLap());
        getTrackingData().setFlightCabinClass(searchParams.getFlightCabinClass());
    }

    private final void populateSearchResponseFields(List<? extends FlightLeg> flightLegs) {
        getTrackingData().setResultsReturned(true);
        getTrackingData().setFlightLegList(flightLegs);
    }

    public final void searchParams(@NotNull FlightSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        populateSearchParamFields(searchParams);
        setParamsPopulated(true);
    }

    public final void searchResponse(@NotNull List<? extends FlightLeg> flightLegs) {
        Intrinsics.checkNotNullParameter(flightLegs, "flightLegs");
        populateSearchResponseFields(flightLegs);
        setResponsePopulated(true);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AbstractTrackingDataBuilder
    @NotNull
    public FlightSearchTrackingData build() {
        setParamsPopulated(false);
        setResponsePopulated(false);
        setResponseTimePopulated(false);
        return getTrackingData();
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AbstractTrackingDataBuilder
    @NotNull
    public FlightSearchTrackingData getTrackingData() {
        return this.trackingData;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AbstractTrackingDataBuilder
    public void setTrackingData(@NotNull FlightSearchTrackingData flightSearchTrackingData) {
        Intrinsics.checkNotNullParameter(flightSearchTrackingData, "<set-?>");
        this.trackingData = flightSearchTrackingData;
    }
}
