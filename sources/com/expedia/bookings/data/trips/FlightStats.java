package com.expedia.bookings.data.trips;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightStats.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/FlightStats;", "", "error", "Lcom/expedia/bookings/data/trips/Error;", "flightStatuses", "", "Lcom/expedia/bookings/data/trips/Status;", "flightStatsRequest", "Lcom/expedia/bookings/data/trips/Request;", "<init>", "(Lcom/expedia/bookings/data/trips/Error;Ljava/util/List;Lcom/expedia/bookings/data/trips/Request;)V", "getError", "()Lcom/expedia/bookings/data/trips/Error;", "getFlightStatuses", "()Ljava/util/List;", "getFlightStatsRequest", "()Lcom/expedia/bookings/data/trips/Request;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightStats {
    private final Error error;
    private final Request flightStatsRequest;
    private final List<Status> flightStatuses;

    public FlightStats(Error error, List<Status> list, Request request) {
        this.error = error;
        this.flightStatuses = list;
        this.flightStatsRequest = request;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightStats copy$default(FlightStats flightStats, Error error, List list, Request request, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            error = flightStats.error;
        }
        if ((i14 & 2) != 0) {
            list = flightStats.flightStatuses;
        }
        if ((i14 & 4) != 0) {
            request = flightStats.flightStatsRequest;
        }
        return flightStats.copy(error, list, request);
    }

    /* renamed from: component1, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    public final List<Status> component2() {
        return this.flightStatuses;
    }

    /* renamed from: component3, reason: from getter */
    public final Request getFlightStatsRequest() {
        return this.flightStatsRequest;
    }

    @NotNull
    public final FlightStats copy(Error error, List<Status> flightStatuses, Request flightStatsRequest) {
        return new FlightStats(error, flightStatuses, flightStatsRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightStats)) {
            return false;
        }
        FlightStats flightStats = (FlightStats) other;
        return Intrinsics.m123810e(this.error, flightStats.error) && Intrinsics.m123810e(this.flightStatuses, flightStats.flightStatuses) && Intrinsics.m123810e(this.flightStatsRequest, flightStats.flightStatsRequest);
    }

    public final Error getError() {
        return this.error;
    }

    public final Request getFlightStatsRequest() {
        return this.flightStatsRequest;
    }

    public final List<Status> getFlightStatuses() {
        return this.flightStatuses;
    }

    public int hashCode() {
        Error error = this.error;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        List<Status> list = this.flightStatuses;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Request request = this.flightStatsRequest;
        return iHashCode2 + (request != null ? request.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightStats(error=" + this.error + ", flightStatuses=" + this.flightStatuses + ", flightStatsRequest=" + this.flightStatsRequest + ")";
    }
}
