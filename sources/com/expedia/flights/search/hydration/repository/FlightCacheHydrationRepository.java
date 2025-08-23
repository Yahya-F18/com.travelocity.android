package com.expedia.flights.search.hydration.repository;

import com.expedia.bookings.data.flights.FlightsCacheHydrateRequest;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;

/* compiled from: FlightCacheHydrationRepository.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;", "", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", ReqResponseLog.KEY_REQUEST, "Lxs3/c;", "hydrateFlightSearchCache", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;)Lxs3/c;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightCacheHydrationRepository {
    @NotNull
    InterfaceC83962c hydrateFlightSearchCache(@NotNull FlightsCacheHydrateRequest request);
}
