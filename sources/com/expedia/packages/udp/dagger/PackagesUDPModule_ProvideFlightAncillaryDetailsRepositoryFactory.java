package com.expedia.packages.udp.dagger;

import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository;
import com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightAncillaryDetailsRepositoryFactory implements InterfaceC86007c<FlightsAncillaryDetailsRepository> {
    private final InterfaceC83974a<FlightsAncillaryDetailsRepositoryImpl> flightsAncillaryDetailsRepositoryImplProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightAncillaryDetailsRepositoryFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsAncillaryDetailsRepositoryImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.flightsAncillaryDetailsRepositoryImplProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideFlightAncillaryDetailsRepositoryFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsAncillaryDetailsRepositoryImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideFlightAncillaryDetailsRepositoryFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsAncillaryDetailsRepository provideFlightAncillaryDetailsRepository(PackagesUDPModule packagesUDPModule, FlightsAncillaryDetailsRepositoryImpl flightsAncillaryDetailsRepositoryImpl) {
        return (FlightsAncillaryDetailsRepository) C86010f.m270122e(packagesUDPModule.provideFlightAncillaryDetailsRepository(flightsAncillaryDetailsRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsAncillaryDetailsRepository get() {
        return provideFlightAncillaryDetailsRepository(this.module, this.flightsAncillaryDetailsRepositoryImplProvider.get());
    }
}
