package com.expedia.flights.shared.dagger;

import com.expedia.bookings.services.flights.FlightServicesSource;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightCacheHydrationRepository$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15154x6e828a60 implements InterfaceC86007c<FlightCacheHydrationRepository> {
    private final InterfaceC83974a<FlightServicesSource> flightServicesSourceProvider;
    private final InterfaceC83974a<FlightCacheHydrationDataStore> flightsCacheHydrationDataStoreProvider;
    private final FlightsLibSharedModule module;

    public C15154x6e828a60(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightCacheHydrationDataStore> interfaceC83974a, InterfaceC83974a<FlightServicesSource> interfaceC83974a2) {
        this.module = flightsLibSharedModule;
        this.flightsCacheHydrationDataStoreProvider = interfaceC83974a;
        this.flightServicesSourceProvider = interfaceC83974a2;
    }

    public static C15154x6e828a60 create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightCacheHydrationDataStore> interfaceC83974a, InterfaceC83974a<FlightServicesSource> interfaceC83974a2) {
        return new C15154x6e828a60(flightsLibSharedModule, interfaceC83974a, interfaceC83974a2);
    }

    public static FlightCacheHydrationRepository provideFlightCacheHydrationRepository$flights_release(FlightsLibSharedModule flightsLibSharedModule, FlightCacheHydrationDataStore flightCacheHydrationDataStore, FlightServicesSource flightServicesSource) {
        return (FlightCacheHydrationRepository) C86010f.m270122e(flightsLibSharedModule.provideFlightCacheHydrationRepository$flights_release(flightCacheHydrationDataStore, flightServicesSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightCacheHydrationRepository get() {
        return provideFlightCacheHydrationRepository$flights_release(this.module, this.flightsCacheHydrationDataStoreProvider.get(), this.flightServicesSourceProvider.get());
    }
}
