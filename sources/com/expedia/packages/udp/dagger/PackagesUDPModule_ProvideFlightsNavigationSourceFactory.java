package com.expedia.packages.udp.dagger;

import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightsNavigationSourceFactory implements InterfaceC86007c<FlightsNavigationSource> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightsNavigationSourceFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideFlightsNavigationSourceFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideFlightsNavigationSourceFactory(packagesUDPModule);
    }

    public static FlightsNavigationSource provideFlightsNavigationSource(PackagesUDPModule packagesUDPModule) {
        return (FlightsNavigationSource) C86010f.m270122e(packagesUDPModule.provideFlightsNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsNavigationSource get() {
        return provideFlightsNavigationSource(this.module);
    }
}
