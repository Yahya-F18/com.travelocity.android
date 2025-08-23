package com.expedia.packages.hotels.details;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule_ProvidePageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesPageIdentityProvider> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public PackagesHotelDetailFragmentModule_ProvidePageIdentityFactory(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesHotelDetailFragmentModule_ProvidePageIdentityFactory create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        return new PackagesHotelDetailFragmentModule_ProvidePageIdentityFactory(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePageIdentity(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, PackagesPageIdentityProvider packagesPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(packagesHotelDetailFragmentModule.providePageIdentity(packagesPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePageIdentity(this.module, this.implProvider.get());
    }
}
