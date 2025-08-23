package com.expedia.packages.udp.dagger;

import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkDataSource;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsNetworkSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvideFlightsAncillaryDetailsNetworkDataSourceFactory */
/* loaded from: classes6.dex */
public final class C16965xf3685d05 implements InterfaceC86007c<FlightsAncillaryDetailsNetworkSource> {
    private final InterfaceC83974a<FlightsAncillaryDetailsNetworkDataSource> flightsAncillaryDetailsNetworkDataSourceProvider;
    private final PackagesUDPModule module;

    public C16965xf3685d05(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsAncillaryDetailsNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.flightsAncillaryDetailsNetworkDataSourceProvider = interfaceC83974a;
    }

    public static C16965xf3685d05 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsAncillaryDetailsNetworkDataSource> interfaceC83974a) {
        return new C16965xf3685d05(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsAncillaryDetailsNetworkSource provideFlightsAncillaryDetailsNetworkDataSource(PackagesUDPModule packagesUDPModule, FlightsAncillaryDetailsNetworkDataSource flightsAncillaryDetailsNetworkDataSource) {
        return (FlightsAncillaryDetailsNetworkSource) C86010f.m270122e(packagesUDPModule.provideFlightsAncillaryDetailsNetworkDataSource(flightsAncillaryDetailsNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDetailsNetworkSource get() {
        return provideFlightsAncillaryDetailsNetworkDataSource(this.module, this.flightsAncillaryDetailsNetworkDataSourceProvider.get());
    }
}
