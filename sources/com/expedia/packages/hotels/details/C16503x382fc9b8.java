package com.expedia.packages.hotels.details;

import com.expedia.packages.hotels.details.sponsoredcontent.PackageHotelDetailsSponsoredContentMapper;
import com.expedia.packages.hotels.details.sponsoredcontent.PackageHotelDetailsSponsoredContentMapperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvidePackageHotelDetailsSponsoredContentContextMapperFactory */
/* loaded from: classes6.dex */
public final class C16503x382fc9b8 implements InterfaceC86007c<PackageHotelDetailsSponsoredContentMapper> {
    private final InterfaceC83974a<PackageHotelDetailsSponsoredContentMapperImpl> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16503x382fc9b8(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackageHotelDetailsSponsoredContentMapperImpl> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16503x382fc9b8 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackageHotelDetailsSponsoredContentMapperImpl> interfaceC83974a) {
        return new C16503x382fc9b8(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static PackageHotelDetailsSponsoredContentMapper providePackageHotelDetailsSponsoredContentContextMapper(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, PackageHotelDetailsSponsoredContentMapperImpl packageHotelDetailsSponsoredContentMapperImpl) {
        return (PackageHotelDetailsSponsoredContentMapper) C86010f.m270122e(packagesHotelDetailFragmentModule.providePackageHotelDetailsSponsoredContentContextMapper(packageHotelDetailsSponsoredContentMapperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageHotelDetailsSponsoredContentMapper get() {
        return providePackageHotelDetailsSponsoredContentContextMapper(this.module, this.implProvider.get());
    }
}
