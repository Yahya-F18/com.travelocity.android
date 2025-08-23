package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvidePackageHotelPageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesPageIdentityProvider> implProvider;
    private final HotelModule module;

    public HotelModule_ProvidePackageHotelPageIdentityFactory(HotelModule hotelModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvidePackageHotelPageIdentityFactory create(HotelModule hotelModule, InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        return new HotelModule_ProvidePackageHotelPageIdentityFactory(hotelModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePackageHotelPageIdentity(HotelModule hotelModule, PackagesPageIdentityProvider packagesPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(hotelModule.providePackageHotelPageIdentity(packagesPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePackageHotelPageIdentity(this.module, this.implProvider.get());
    }
}
