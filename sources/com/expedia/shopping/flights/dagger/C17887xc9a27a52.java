package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.services.flights.FlightServicesSource;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationDataStore;
import com.expedia.flights.search.hydration.repository.FlightCacheHydrationRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightCacheHydrationRepository$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17887xc9a27a52 implements InterfaceC86007c<FlightCacheHydrationRepository> {
    private final InterfaceC83974a<FlightServicesSource> flightServicesSourceProvider;
    private final InterfaceC83974a<FlightCacheHydrationDataStore> flightsCacheHydrationDataStoreProvider;

    public C17887xc9a27a52(InterfaceC83974a<FlightCacheHydrationDataStore> interfaceC83974a, InterfaceC83974a<FlightServicesSource> interfaceC83974a2) {
        this.flightsCacheHydrationDataStoreProvider = interfaceC83974a;
        this.flightServicesSourceProvider = interfaceC83974a2;
    }

    public static C17887xc9a27a52 create(InterfaceC83974a<FlightCacheHydrationDataStore> interfaceC83974a, InterfaceC83974a<FlightServicesSource> interfaceC83974a2) {
        return new C17887xc9a27a52(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightCacheHydrationRepository provideFlightCacheHydrationRepository$project_travelocityRelease(FlightCacheHydrationDataStore flightCacheHydrationDataStore, FlightServicesSource flightServicesSource) {
        return (FlightCacheHydrationRepository) C86010f.m270122e(FlightModule.INSTANCE.provideFlightCacheHydrationRepository$project_travelocityRelease(flightCacheHydrationDataStore, flightServicesSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightCacheHydrationRepository get() {
        return provideFlightCacheHydrationRepository$project_travelocityRelease(this.flightsCacheHydrationDataStoreProvider.get(), this.flightServicesSourceProvider.get());
    }
}
