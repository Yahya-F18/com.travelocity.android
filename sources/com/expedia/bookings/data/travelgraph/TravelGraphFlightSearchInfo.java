package com.expedia.bookings.data.travelgraph;

import kotlin.Metadata;

/* compiled from: TravelGraphFlightSearchInfo.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightSearchInfo;", "", "<init>", "()V", "destination", "Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightInfo;", "getDestination", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightInfo;", "setDestination", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightInfo;)V", "nonStop", "", "getNonStop", "()Ljava/lang/Boolean;", "setNonStop", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "origin", "getOrigin", "setOrigin", "passengerSummary", "Lcom/expedia/bookings/data/travelgraph/TravelGraphPassengerSummary;", "getPassengerSummary", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphPassengerSummary;", "setPassengerSummary", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphPassengerSummary;)V", "routeType", "Lcom/expedia/bookings/data/travelgraph/TravelGraphRouteType;", "getRouteType", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphRouteType;", "setRouteType", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphRouteType;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphFlightSearchInfo {
    private TravelGraphFlightInfo destination;
    private Boolean nonStop;
    private TravelGraphFlightInfo origin;
    private TravelGraphPassengerSummary passengerSummary;
    private TravelGraphRouteType routeType;

    public final TravelGraphFlightInfo getDestination() {
        return this.destination;
    }

    public final Boolean getNonStop() {
        return this.nonStop;
    }

    public final TravelGraphFlightInfo getOrigin() {
        return this.origin;
    }

    public final TravelGraphPassengerSummary getPassengerSummary() {
        return this.passengerSummary;
    }

    public final TravelGraphRouteType getRouteType() {
        return this.routeType;
    }

    public final void setDestination(TravelGraphFlightInfo travelGraphFlightInfo) {
        this.destination = travelGraphFlightInfo;
    }

    public final void setNonStop(Boolean bool) {
        this.nonStop = bool;
    }

    public final void setOrigin(TravelGraphFlightInfo travelGraphFlightInfo) {
        this.origin = travelGraphFlightInfo;
    }

    public final void setPassengerSummary(TravelGraphPassengerSummary travelGraphPassengerSummary) {
        this.passengerSummary = travelGraphPassengerSummary;
    }

    public final void setRouteType(TravelGraphRouteType travelGraphRouteType) {
        this.routeType = travelGraphRouteType;
    }
}
