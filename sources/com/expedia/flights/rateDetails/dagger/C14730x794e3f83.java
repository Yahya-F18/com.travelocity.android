package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.network.details.FlightsRateDetailsNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsRateDetailsNetworkDataSourceFactory */
/* loaded from: classes5.dex */
public final class C14730x794e3f83 implements InterfaceC86007c<FlightsRateDetailsNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final FlightsRateDetailsModule module;

    public C14730x794e3f83(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.clientProvider = interfaceC83974a;
    }

    public static C14730x794e3f83 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<C43325c> interfaceC83974a) {
        return new C14730x794e3f83(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsRateDetailsNetworkDataSource provideFlightsRateDetailsNetworkDataSource(FlightsRateDetailsModule flightsRateDetailsModule, C43325c c43325c) {
        return (FlightsRateDetailsNetworkDataSource) C86010f.m270122e(flightsRateDetailsModule.provideFlightsRateDetailsNetworkDataSource(c43325c));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsNetworkDataSource get() {
        return provideFlightsRateDetailsNetworkDataSource(this.module, this.clientProvider.get());
    }
}
