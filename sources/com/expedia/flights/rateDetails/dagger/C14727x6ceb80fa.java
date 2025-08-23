package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsAncillaryDetailsNetworkDataSourceFactory */
/* loaded from: classes5.dex */
public final class C14727x6ceb80fa implements InterfaceC86007c<FlightsAncillaryDetailsNetworkSource> {
    private final InterfaceC83974a<FlightsAncillaryDetailsNetworkDataSource> flightsAncillaryDetailsNetworkDataSourceProvider;
    private final FlightsRateDetailsModule module;

    public C14727x6ceb80fa(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsAncillaryDetailsNetworkDataSource> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.flightsAncillaryDetailsNetworkDataSourceProvider = interfaceC83974a;
    }

    public static C14727x6ceb80fa create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsAncillaryDetailsNetworkDataSource> interfaceC83974a) {
        return new C14727x6ceb80fa(flightsRateDetailsModule, interfaceC83974a);
    }

    public static FlightsAncillaryDetailsNetworkSource provideFlightsAncillaryDetailsNetworkDataSource(FlightsRateDetailsModule flightsRateDetailsModule, FlightsAncillaryDetailsNetworkDataSource flightsAncillaryDetailsNetworkDataSource) {
        return (FlightsAncillaryDetailsNetworkSource) C86010f.m270122e(flightsRateDetailsModule.provideFlightsAncillaryDetailsNetworkDataSource(flightsAncillaryDetailsNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDetailsNetworkSource get() {
        return provideFlightsAncillaryDetailsNetworkDataSource(this.module, this.flightsAncillaryDetailsNetworkDataSourceProvider.get());
    }
}
