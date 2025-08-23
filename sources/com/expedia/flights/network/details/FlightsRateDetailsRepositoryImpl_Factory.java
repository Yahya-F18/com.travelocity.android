package com.expedia.flights.network.details;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsRepositoryImpl_Factory implements InterfaceC86007c<FlightsRateDetailsRepositoryImpl> {
    private final InterfaceC83974a<FlightsRateDetailsNetworkDataSource> networkDataSourceProvider;

    public FlightsRateDetailsRepositoryImpl_Factory(InterfaceC83974a<FlightsRateDetailsNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static FlightsRateDetailsRepositoryImpl_Factory create(InterfaceC83974a<FlightsRateDetailsNetworkDataSource> interfaceC83974a) {
        return new FlightsRateDetailsRepositoryImpl_Factory(interfaceC83974a);
    }

    public static FlightsRateDetailsRepositoryImpl newInstance(FlightsRateDetailsNetworkDataSource flightsRateDetailsNetworkDataSource) {
        return new FlightsRateDetailsRepositoryImpl(flightsRateDetailsNetworkDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsRepositoryImpl get() {
        return newInstance(this.networkDataSourceProvider.get());
    }
}
