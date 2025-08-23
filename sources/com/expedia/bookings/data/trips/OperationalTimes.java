package com.expedia.bookings.data.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightStats.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/OperationalTimes;", "", "estimatedGateDeparture", "Lcom/expedia/bookings/data/trips/FlightStatsDate;", "estimatedGateArrival", "scheduledGateDeparture", "<init>", "(Lcom/expedia/bookings/data/trips/FlightStatsDate;Lcom/expedia/bookings/data/trips/FlightStatsDate;Lcom/expedia/bookings/data/trips/FlightStatsDate;)V", "getEstimatedGateDeparture", "()Lcom/expedia/bookings/data/trips/FlightStatsDate;", "getEstimatedGateArrival", "getScheduledGateDeparture", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OperationalTimes {
    private final FlightStatsDate estimatedGateArrival;
    private final FlightStatsDate estimatedGateDeparture;
    private final FlightStatsDate scheduledGateDeparture;

    public OperationalTimes(FlightStatsDate flightStatsDate, FlightStatsDate flightStatsDate2, FlightStatsDate flightStatsDate3) {
        this.estimatedGateDeparture = flightStatsDate;
        this.estimatedGateArrival = flightStatsDate2;
        this.scheduledGateDeparture = flightStatsDate3;
    }

    public static /* synthetic */ OperationalTimes copy$default(OperationalTimes operationalTimes, FlightStatsDate flightStatsDate, FlightStatsDate flightStatsDate2, FlightStatsDate flightStatsDate3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightStatsDate = operationalTimes.estimatedGateDeparture;
        }
        if ((i14 & 2) != 0) {
            flightStatsDate2 = operationalTimes.estimatedGateArrival;
        }
        if ((i14 & 4) != 0) {
            flightStatsDate3 = operationalTimes.scheduledGateDeparture;
        }
        return operationalTimes.copy(flightStatsDate, flightStatsDate2, flightStatsDate3);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightStatsDate getEstimatedGateDeparture() {
        return this.estimatedGateDeparture;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightStatsDate getEstimatedGateArrival() {
        return this.estimatedGateArrival;
    }

    /* renamed from: component3, reason: from getter */
    public final FlightStatsDate getScheduledGateDeparture() {
        return this.scheduledGateDeparture;
    }

    @NotNull
    public final OperationalTimes copy(FlightStatsDate estimatedGateDeparture, FlightStatsDate estimatedGateArrival, FlightStatsDate scheduledGateDeparture) {
        return new OperationalTimes(estimatedGateDeparture, estimatedGateArrival, scheduledGateDeparture);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperationalTimes)) {
            return false;
        }
        OperationalTimes operationalTimes = (OperationalTimes) other;
        return Intrinsics.m123810e(this.estimatedGateDeparture, operationalTimes.estimatedGateDeparture) && Intrinsics.m123810e(this.estimatedGateArrival, operationalTimes.estimatedGateArrival) && Intrinsics.m123810e(this.scheduledGateDeparture, operationalTimes.scheduledGateDeparture);
    }

    public final FlightStatsDate getEstimatedGateArrival() {
        return this.estimatedGateArrival;
    }

    public final FlightStatsDate getEstimatedGateDeparture() {
        return this.estimatedGateDeparture;
    }

    public final FlightStatsDate getScheduledGateDeparture() {
        return this.scheduledGateDeparture;
    }

    public int hashCode() {
        FlightStatsDate flightStatsDate = this.estimatedGateDeparture;
        int iHashCode = (flightStatsDate == null ? 0 : flightStatsDate.hashCode()) * 31;
        FlightStatsDate flightStatsDate2 = this.estimatedGateArrival;
        int iHashCode2 = (iHashCode + (flightStatsDate2 == null ? 0 : flightStatsDate2.hashCode())) * 31;
        FlightStatsDate flightStatsDate3 = this.scheduledGateDeparture;
        return iHashCode2 + (flightStatsDate3 != null ? flightStatsDate3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OperationalTimes(estimatedGateDeparture=" + this.estimatedGateDeparture + ", estimatedGateArrival=" + this.estimatedGateArrival + ", scheduledGateDeparture=" + this.scheduledGateDeparture + ")";
    }
}
