package com.expedia.bookings.dagger;

import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvidePageIdentityProviderFactory implements InterfaceC86007c<PackagesPageIdentityProvider> {
    private final HotelModule module;
    private final InterfaceC83974a<PackagesSharedViewModel> packagesSharedViewModelProvider;

    public HotelModule_ProvidePageIdentityProviderFactory(HotelModule hotelModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.module = hotelModule;
        this.packagesSharedViewModelProvider = interfaceC83974a;
    }

    public static HotelModule_ProvidePageIdentityProviderFactory create(HotelModule hotelModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new HotelModule_ProvidePageIdentityProviderFactory(hotelModule, interfaceC83974a);
    }

    public static PackagesPageIdentityProvider providePageIdentityProvider(HotelModule hotelModule, PackagesSharedViewModel packagesSharedViewModel) {
        return (PackagesPageIdentityProvider) C86010f.m270122e(hotelModule.providePageIdentityProvider(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPageIdentityProvider get() {
        return providePageIdentityProvider(this.module, this.packagesSharedViewModelProvider.get());
    }
}
