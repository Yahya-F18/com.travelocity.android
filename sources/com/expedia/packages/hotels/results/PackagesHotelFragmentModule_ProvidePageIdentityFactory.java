package com.expedia.packages.hotels.results;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvidePageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesPageIdentityProvider> implProvider;
    private final PackagesHotelFragmentModule module;

    public PackagesHotelFragmentModule_ProvidePageIdentityFactory(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        this.module = packagesHotelFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesHotelFragmentModule_ProvidePageIdentityFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        return new PackagesHotelFragmentModule_ProvidePageIdentityFactory(packagesHotelFragmentModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePageIdentity(PackagesHotelFragmentModule packagesHotelFragmentModule, PackagesPageIdentityProvider packagesPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(packagesHotelFragmentModule.providePageIdentity(packagesPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePageIdentity(this.module, this.implProvider.get());
    }
}
