package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightSearchMetrics;", "", "flightSearchDuration", "", "<init>", "(Ljava/lang/Long;)V", "getFlightSearchDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/expedia/flights/search/params/FlightSearchMetrics;", "equals", "", "other", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchMetrics {
    public static final int $stable = 0;
    private final Long flightSearchDuration;

    public FlightSearchMetrics(Long l14) {
        this.flightSearchDuration = l14;
    }

    public static /* synthetic */ FlightSearchMetrics copy$default(FlightSearchMetrics flightSearchMetrics, Long l14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            l14 = flightSearchMetrics.flightSearchDuration;
        }
        return flightSearchMetrics.copy(l14);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getFlightSearchDuration() {
        return this.flightSearchDuration;
    }

    @NotNull
    public final FlightSearchMetrics copy(Long flightSearchDuration) {
        return new FlightSearchMetrics(flightSearchDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightSearchMetrics) && Intrinsics.m123810e(this.flightSearchDuration, ((FlightSearchMetrics) other).flightSearchDuration);
    }

    public final Long getFlightSearchDuration() {
        return this.flightSearchDuration;
    }

    public int hashCode() {
        Long l14 = this.flightSearchDuration;
        if (l14 == null) {
            return 0;
        }
        return l14.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightSearchMetrics(flightSearchDuration=" + this.flightSearchDuration + ")";
    }
}
