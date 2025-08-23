package com.expedia.packages.hotels.results;

import com.expedia.hotels.search.tracking.HotelSearchTrackingDataBuilder;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvideHotelTrackingBuilderFactory implements InterfaceC86007c<HotelSearchTrackingDataBuilder> {
    private final PackagesHotelFragmentModule module;

    public PackagesHotelFragmentModule_ProvideHotelTrackingBuilderFactory(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        this.module = packagesHotelFragmentModule;
    }

    public static PackagesHotelFragmentModule_ProvideHotelTrackingBuilderFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return new PackagesHotelFragmentModule_ProvideHotelTrackingBuilderFactory(packagesHotelFragmentModule);
    }

    public static HotelSearchTrackingDataBuilder provideHotelTrackingBuilder(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return (HotelSearchTrackingDataBuilder) C86010f.m270122e(packagesHotelFragmentModule.provideHotelTrackingBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchTrackingDataBuilder get() {
        return provideHotelTrackingBuilder(this.module);
    }
}
