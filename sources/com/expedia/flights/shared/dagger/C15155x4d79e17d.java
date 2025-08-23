package com.expedia.flights.shared.dagger;

import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightSearchNetworkDataSource$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15155x4d79e17d implements InterfaceC86007c<FlightSearchNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final FlightsLibSharedModule module;

    public C15155x4d79e17d(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.clientProvider = interfaceC83974a;
    }

    public static C15155x4d79e17d create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        return new C15155x4d79e17d(flightsLibSharedModule, interfaceC83974a);
    }

    public static FlightSearchNetworkDataSource provideFlightSearchNetworkDataSource$flights_release(FlightsLibSharedModule flightsLibSharedModule, C43325c c43325c) {
        return (FlightSearchNetworkDataSource) C86010f.m270122e(flightsLibSharedModule.provideFlightSearchNetworkDataSource$flights_release(c43325c));
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchNetworkDataSource get() {
        return provideFlightSearchNetworkDataSource$flights_release(this.module, this.clientProvider.get());
    }
}
