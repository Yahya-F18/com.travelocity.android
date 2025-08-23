package com.expedia.flights.search.hydration.repository;

import com.expedia.bookings.data.flights.FlightsCacheHydrateRequest;
import com.expedia.bookings.services.flights.FlightServicesSource;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightCacheHydrationRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepositoryImpl;", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", "flightsCacheHydrationDataStore", "Lcom/expedia/bookings/services/flights/FlightServicesSource;", "flightServicesSource", "<init>", "(Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;Lcom/expedia/bookings/services/flights/FlightServicesSource;)V", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", ReqResponseLog.KEY_REQUEST, "Lxs3/c;", "hydrateFlightSearchCache", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;)Lxs3/c;", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", "Lcom/expedia/bookings/services/flights/FlightServicesSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightCacheHydrationRepositoryImpl implements FlightCacheHydrationRepository {
    public static final int $stable = 8;

    @NotNull
    private final FlightServicesSource flightServicesSource;

    @NotNull
    private final FlightCacheHydrationDataStore flightsCacheHydrationDataStore;

    public FlightCacheHydrationRepositoryImpl(@NotNull FlightCacheHydrationDataStore flightsCacheHydrationDataStore, @NotNull FlightServicesSource flightServicesSource) {
        Intrinsics.checkNotNullParameter(flightsCacheHydrationDataStore, "flightsCacheHydrationDataStore");
        Intrinsics.checkNotNullParameter(flightServicesSource, "flightServicesSource");
        this.flightsCacheHydrationDataStore = flightsCacheHydrationDataStore;
        this.flightServicesSource = flightServicesSource;
    }

    @Override // com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepository
    @NotNull
    public InterfaceC83962c hydrateFlightSearchCache(@NotNull FlightsCacheHydrateRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.flightServicesSource.flightSearchHydrateCache(request, new InterfaceC80856x<Unit>() { // from class: com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepositoryImpl.hydrateFlightSearchCache.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Unit emptyResponse) {
                Intrinsics.checkNotNullParameter(emptyResponse, "emptyResponse");
                FlightCacheHydrationRepositoryImpl.this.flightsCacheHydrationDataStore.saveHydrationCallTimestamp(System.currentTimeMillis());
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }
}
