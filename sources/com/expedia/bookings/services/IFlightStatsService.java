package com.expedia.bookings.services;

import com.expedia.bookings.data.trips.FlightStats;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: FlightStatsService.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/services/IFlightStatsService;", "", "", "carrierCode", "flightNumber", "Lorg/joda/time/DateTime;", "departureDate", "departureAirportCode", "Lio/reactivex/rxjava3/observers/d;", "Lcom/expedia/bookings/data/trips/FlightStats;", "observer", "", "getFlightStats", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;Ljava/lang/String;Lio/reactivex/rxjava3/observers/d;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IFlightStatsService {
    void getFlightStats(@NotNull String carrierCode, @NotNull String flightNumber, @NotNull DateTime departureDate, @NotNull String departureAirportCode, @NotNull AbstractC35180d<FlightStats> observer);
}
