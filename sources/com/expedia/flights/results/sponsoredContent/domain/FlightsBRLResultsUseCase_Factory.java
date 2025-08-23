package com.expedia.flights.results.sponsoredContent.domain;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.network.search.FlightsBRLNetworkDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsBRLResultsUseCase_Factory implements InterfaceC86007c<FlightsBRLResultsUseCase> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<FlightsBRLNetworkDataSource> flightsBRLNetworkDataSourceProvider;

    public FlightsBRLResultsUseCase_Factory(InterfaceC83974a<FlightsBRLNetworkDataSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.flightsBRLNetworkDataSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static FlightsBRLResultsUseCase_Factory create(InterfaceC83974a<FlightsBRLNetworkDataSource> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new FlightsBRLResultsUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsBRLResultsUseCase newInstance(FlightsBRLNetworkDataSource flightsBRLNetworkDataSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return new FlightsBRLResultsUseCase(flightsBRLNetworkDataSource, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBRLResultsUseCase get() {
        return newInstance(this.flightsBRLNetworkDataSourceProvider.get(), this.contextInputProvider.get());
    }
}
