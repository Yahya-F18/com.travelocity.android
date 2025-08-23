package com.expedia.flights.search.hydration.domain.useCases;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HydrateCacheUseCase_Factory implements InterfaceC86007c<HydrateCacheUseCase> {
    private final InterfaceC83974a<FlightCacheHydrationDataStore> flightsCacheHydrationDataStoreProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<FlightCacheHydrationRepository> repositoryProvider;

    public HydrateCacheUseCase_Factory(InterfaceC83974a<FlightCacheHydrationRepository> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<FlightCacheHydrationDataStore> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.posInfoProvider = interfaceC83974a2;
        this.flightsCacheHydrationDataStoreProvider = interfaceC83974a3;
    }

    public static HydrateCacheUseCase_Factory create(InterfaceC83974a<FlightCacheHydrationRepository> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<FlightCacheHydrationDataStore> interfaceC83974a3) {
        return new HydrateCacheUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HydrateCacheUseCase newInstance(FlightCacheHydrationRepository flightCacheHydrationRepository, IPOSInfoProvider iPOSInfoProvider, FlightCacheHydrationDataStore flightCacheHydrationDataStore) {
        return new HydrateCacheUseCase(flightCacheHydrationRepository, iPOSInfoProvider, flightCacheHydrationDataStore);
    }

    @Override // xt3.InterfaceC83974a
    public HydrateCacheUseCase get() {
        return newInstance(this.repositoryProvider.get(), this.posInfoProvider.get(), this.flightsCacheHydrationDataStoreProvider.get());
    }
}
