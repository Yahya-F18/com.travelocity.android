package com.expedia.flights.network.ancillary;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsAncillaryDetailsRepositoryImpl_Factory implements InterfaceC86007c<FlightsAncillaryDetailsRepositoryImpl> {
    private final InterfaceC83974a<FlightsAncillaryDetailsNetworkSource> networkDataSourceProvider;

    public FlightsAncillaryDetailsRepositoryImpl_Factory(InterfaceC83974a<FlightsAncillaryDetailsNetworkSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static FlightsAncillaryDetailsRepositoryImpl_Factory create(InterfaceC83974a<FlightsAncillaryDetailsNetworkSource> interfaceC83974a) {
        return new FlightsAncillaryDetailsRepositoryImpl_Factory(interfaceC83974a);
    }

    public static FlightsAncillaryDetailsRepositoryImpl newInstance(FlightsAncillaryDetailsNetworkSource flightsAncillaryDetailsNetworkSource) {
        return new FlightsAncillaryDetailsRepositoryImpl(flightsAncillaryDetailsNetworkSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDetailsRepositoryImpl get() {
        return newInstance(this.networkDataSourceProvider.get());
    }
}
