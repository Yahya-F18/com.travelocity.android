package com.expedia.flights.shared.dagger;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.flights.network.search.FlightLoadingSearchCacheDataStore;
import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import com.expedia.flights.network.search.FlightSearchRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightSearchRepository$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15156x420a89cc implements InterfaceC86007c<FlightSearchRepository> {
    private final InterfaceC83974a<FlightLoadingSearchCacheDataStore> cacheDataStoreProvider;
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<FlightSearchNetworkDataSource> networkDataSourceProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;

    public C15156x420a89cc(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightSearchNetworkDataSource> interfaceC83974a, InterfaceC83974a<FlightLoadingSearchCacheDataStore> interfaceC83974a2, InterfaceC83974a<RemoteLogger> interfaceC83974a3) {
        this.module = flightsLibSharedModule;
        this.networkDataSourceProvider = interfaceC83974a;
        this.cacheDataStoreProvider = interfaceC83974a2;
        this.remoteLoggerProvider = interfaceC83974a3;
    }

    public static C15156x420a89cc create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightSearchNetworkDataSource> interfaceC83974a, InterfaceC83974a<FlightLoadingSearchCacheDataStore> interfaceC83974a2, InterfaceC83974a<RemoteLogger> interfaceC83974a3) {
        return new C15156x420a89cc(flightsLibSharedModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightSearchRepository provideFlightSearchRepository$flights_release(FlightsLibSharedModule flightsLibSharedModule, FlightSearchNetworkDataSource flightSearchNetworkDataSource, FlightLoadingSearchCacheDataStore flightLoadingSearchCacheDataStore, RemoteLogger remoteLogger) {
        return (FlightSearchRepository) C86010f.m270122e(flightsLibSharedModule.provideFlightSearchRepository$flights_release(flightSearchNetworkDataSource, flightLoadingSearchCacheDataStore, remoteLogger));
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchRepository get() {
        return provideFlightSearchRepository$flights_release(this.module, this.networkDataSourceProvider.get(), this.cacheDataStoreProvider.get(), this.remoteLoggerProvider.get());
    }
}
