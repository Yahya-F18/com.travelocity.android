package com.expedia.packages.udp.dagger;

import com.expedia.packages.data.PackagesUdpHotelDetailsData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePackagesHotelDetailsDataSubjectFactory implements InterfaceC86007c<C78332b<PackagesUdpHotelDetailsData>> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvidePackagesHotelDetailsDataSubjectFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvidePackagesHotelDetailsDataSubjectFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvidePackagesHotelDetailsDataSubjectFactory(packagesUDPModule);
    }

    public static C78332b<PackagesUdpHotelDetailsData> providePackagesHotelDetailsDataSubject(PackagesUDPModule packagesUDPModule) {
        return (C78332b) C86010f.m270122e(packagesUDPModule.providePackagesHotelDetailsDataSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<PackagesUdpHotelDetailsData> get() {
        return providePackagesHotelDetailsDataSubject(this.module);
    }
}
