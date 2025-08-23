package com.expedia.packages.udp.dagger;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePackagesNavigationSourceFactory implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvidePackagesNavigationSourceFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvidePackagesNavigationSourceFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvidePackagesNavigationSourceFactory(packagesUDPModule);
    }

    public static PackagesNavigationSource providePackagesNavigationSource(PackagesUDPModule packagesUDPModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesUDPModule.getNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return providePackagesNavigationSource(this.module);
    }
}
