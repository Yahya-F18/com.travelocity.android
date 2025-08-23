package com.expedia.shopping.flights.dagger;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.flights.network.search.FlightLoadingSearchCacheDataStore;
import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import com.expedia.flights.network.search.FlightSearchRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightSearchRepository$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17889x9504d566 implements InterfaceC86007c<FlightSearchRepository> {
    private final InterfaceC83974a<FlightLoadingSearchCacheDataStore> cacheDataStoreProvider;
    private final InterfaceC83974a<FlightSearchNetworkDataSource> networkDataSourceProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;

    public C17889x9504d566(InterfaceC83974a<FlightSearchNetworkDataSource> interfaceC83974a, InterfaceC83974a<FlightLoadingSearchCacheDataStore> interfaceC83974a2, InterfaceC83974a<RemoteLogger> interfaceC83974a3) {
        this.networkDataSourceProvider = interfaceC83974a;
        this.cacheDataStoreProvider = interfaceC83974a2;
        this.remoteLoggerProvider = interfaceC83974a3;
    }

    public static C17889x9504d566 create(InterfaceC83974a<FlightSearchNetworkDataSource> interfaceC83974a, InterfaceC83974a<FlightLoadingSearchCacheDataStore> interfaceC83974a2, InterfaceC83974a<RemoteLogger> interfaceC83974a3) {
        return new C17889x9504d566(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightSearchRepository provideFlightSearchRepository$project_travelocityRelease(FlightSearchNetworkDataSource flightSearchNetworkDataSource, FlightLoadingSearchCacheDataStore flightLoadingSearchCacheDataStore, RemoteLogger remoteLogger) {
        return (FlightSearchRepository) C86010f.m270122e(FlightModule.INSTANCE.provideFlightSearchRepository$project_travelocityRelease(flightSearchNetworkDataSource, flightLoadingSearchCacheDataStore, remoteLogger));
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchRepository get() {
        return provideFlightSearchRepository$project_travelocityRelease(this.networkDataSourceProvider.get(), this.cacheDataStoreProvider.get(), this.remoteLoggerProvider.get());
    }
}
