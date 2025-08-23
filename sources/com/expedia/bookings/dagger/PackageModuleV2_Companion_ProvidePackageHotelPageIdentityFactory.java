package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvidePackageHotelPageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesPageIdentityProvider> implProvider;

    public PackageModuleV2_Companion_ProvidePackageHotelPageIdentityFactory(InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvidePackageHotelPageIdentityFactory create(InterfaceC83974a<PackagesPageIdentityProvider> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvidePackageHotelPageIdentityFactory(interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePackageHotelPageIdentity(PackagesPageIdentityProvider packagesPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackageHotelPageIdentity(packagesPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePackageHotelPageIdentity(this.implProvider.get());
    }
}
