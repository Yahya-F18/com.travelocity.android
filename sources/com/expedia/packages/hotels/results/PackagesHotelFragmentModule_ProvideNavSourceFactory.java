package com.expedia.packages.hotels.results;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvideNavSourceFactory implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesHotelFragmentModule module;

    public PackagesHotelFragmentModule_ProvideNavSourceFactory(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        this.module = packagesHotelFragmentModule;
    }

    public static PackagesHotelFragmentModule_ProvideNavSourceFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return new PackagesHotelFragmentModule_ProvideNavSourceFactory(packagesHotelFragmentModule);
    }

    public static PackagesNavigationSource provideNavSource(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesHotelFragmentModule.getNavSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return provideNavSource(this.module);
    }
}
