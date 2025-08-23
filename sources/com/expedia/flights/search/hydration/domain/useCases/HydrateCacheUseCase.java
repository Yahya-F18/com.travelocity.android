package com.expedia.flights.search.hydration.domain.useCases;

import com.expedia.bookings.data.flights.FlightsCacheHydrateRequestKt;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;

/* compiled from: HydrateCacheUseCase.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/hydration/domain/useCases/HydrateCacheUseCase;", "", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;", "repository", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", "flightsCacheHydrationDataStore", "<init>", "(Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;)V", "Lmd0/u40;", ReqResponseLog.KEY_REQUEST, "Lxs3/c;", "execute", "(Lmd0/u40;)Lxs3/c;", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationRepository;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HydrateCacheUseCase {
    public static final int $stable = 8;

    @NotNull
    private final FlightCacheHydrationDataStore flightsCacheHydrationDataStore;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final FlightCacheHydrationRepository repository;

    public HydrateCacheUseCase(@NotNull FlightCacheHydrationRepository repository, @NotNull IPOSInfoProvider posInfoProvider, @NotNull FlightCacheHydrationDataStore flightsCacheHydrationDataStore) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(flightsCacheHydrationDataStore, "flightsCacheHydrationDataStore");
        this.repository = repository;
        this.posInfoProvider = posInfoProvider;
        this.flightsCacheHydrationDataStore = flightsCacheHydrationDataStore;
    }

    @NotNull
    public final InterfaceC83962c execute(@NotNull ContextInput request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (FlightCacheHydrationDataStore.isOutdated$default(this.flightsCacheHydrationDataStore, false, System.currentTimeMillis(), 1, null)) {
            return this.repository.hydrateFlightSearchCache(FlightsCacheHydrateRequestKt.getFlightsCacheHydrateRequest(request, this.posInfoProvider));
        }
        InterfaceC83962c interfaceC83962cEmpty = InterfaceC83962c.empty();
        Intrinsics.m123812g(interfaceC83962cEmpty);
        return interfaceC83962cEmpty;
    }
}
