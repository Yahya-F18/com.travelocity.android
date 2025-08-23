package com.expedia.packages.hotels.details;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule_ProvideDeviceIdStringFactory implements InterfaceC86007c<String> {
    private final PackagesHotelDetailFragmentModule module;

    public PackagesHotelDetailFragmentModule_ProvideDeviceIdStringFactory(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        this.module = packagesHotelDetailFragmentModule;
    }

    public static PackagesHotelDetailFragmentModule_ProvideDeviceIdStringFactory create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        return new PackagesHotelDetailFragmentModule_ProvideDeviceIdStringFactory(packagesHotelDetailFragmentModule);
    }

    public static String provideDeviceIdString(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        return (String) C86010f.m270122e(packagesHotelDetailFragmentModule.provideDeviceIdString());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideDeviceIdString(this.module);
    }
}
