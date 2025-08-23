package com.expedia.packages.cars.results.dagger;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvidePackagesNavigationSourceFactory implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesCarResultsModule module;

    public PackagesCarResultsModule_ProvidePackagesNavigationSourceFactory(PackagesCarResultsModule packagesCarResultsModule) {
        this.module = packagesCarResultsModule;
    }

    public static PackagesCarResultsModule_ProvidePackagesNavigationSourceFactory create(PackagesCarResultsModule packagesCarResultsModule) {
        return new PackagesCarResultsModule_ProvidePackagesNavigationSourceFactory(packagesCarResultsModule);
    }

    public static PackagesNavigationSource providePackagesNavigationSource(PackagesCarResultsModule packagesCarResultsModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesCarResultsModule.getNavSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return providePackagesNavigationSource(this.module);
    }
}
