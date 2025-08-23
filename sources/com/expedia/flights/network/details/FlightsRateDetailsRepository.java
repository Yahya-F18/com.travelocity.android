package com.expedia.flights.network.details;

import com.expedia.bookings.androidcommon.repository.Result;
import kotlin.Metadata;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadingQuery;
import vt3.AbstractC78335e;

/* compiled from: FlightsRateDetailsRepository.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\f2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u00050\u0004H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/network/details/FlightsRateDetailsRepository;", "", "Lrf/b;", "query", "Lvt3/e;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lma/e;", "Lrf/b$b;", "subject", "", "flightsRateDetailsLoaded", "(Lrf/b;Lvt3/e;)V", "Lrf/c;", "Lrf/c$b;", "flightsRateDetailsLoading", "(Lrf/c;Lvt3/e;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsRateDetailsRepository {
    void flightsRateDetailsLoaded(@NotNull AndroidFlightsRateDetailFlightsDetailLoadedQuery query, @NotNull AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>>> subject);

    void flightsRateDetailsLoading(@NotNull AndroidFlightsRateDetailFlightsDetailLoadingQuery query, @NotNull AbstractC78335e<Result<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>>> subject);
}
