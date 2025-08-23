package com.expedia.packages.udp.dagger;

import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightsPageIdentityProviderFactory implements InterfaceC86007c<FlightsPageIdentityProvider> {
    private final InterfaceC83974a<FlightsPageIdentityProviderImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightsPageIdentityProviderFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsPageIdentityProviderImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideFlightsPageIdentityProviderFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<FlightsPageIdentityProviderImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideFlightsPageIdentityProviderFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsPageIdentityProvider provideFlightsPageIdentityProvider(PackagesUDPModule packagesUDPModule, FlightsPageIdentityProviderImpl flightsPageIdentityProviderImpl) {
        return (FlightsPageIdentityProvider) C86010f.m270122e(packagesUDPModule.provideFlightsPageIdentityProvider(flightsPageIdentityProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsPageIdentityProvider get() {
        return provideFlightsPageIdentityProvider(this.module, this.implProvider.get());
    }
}
