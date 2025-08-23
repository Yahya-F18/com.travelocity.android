package com.expedia.packages.shared.dagger;

import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideFlightsStringStyleSourceFactory implements InterfaceC86007c<FlightsStringStyleSource> {
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvideFlightsStringStyleSourceFactory(PackagesSharedLibModule packagesSharedLibModule) {
        this.module = packagesSharedLibModule;
    }

    public static PackagesSharedLibModule_ProvideFlightsStringStyleSourceFactory create(PackagesSharedLibModule packagesSharedLibModule) {
        return new PackagesSharedLibModule_ProvideFlightsStringStyleSourceFactory(packagesSharedLibModule);
    }

    public static FlightsStringStyleSource provideFlightsStringStyleSource(PackagesSharedLibModule packagesSharedLibModule) {
        return (FlightsStringStyleSource) C86010f.m270122e(packagesSharedLibModule.provideFlightsStringStyleSource());
    }

    @Override // xt3.InterfaceC83974a
    public FlightsStringStyleSource get() {
        return provideFlightsStringStyleSource(this.module);
    }
}
