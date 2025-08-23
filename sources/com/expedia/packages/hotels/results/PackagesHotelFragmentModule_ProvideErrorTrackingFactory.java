package com.expedia.packages.hotels.results;

import com.expedia.hotels.tracking.HotelErrorTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvideErrorTrackingFactory implements InterfaceC86007c<HotelErrorTracking> {
    private final PackagesHotelFragmentModule module;

    public PackagesHotelFragmentModule_ProvideErrorTrackingFactory(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        this.module = packagesHotelFragmentModule;
    }

    public static PackagesHotelFragmentModule_ProvideErrorTrackingFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return new PackagesHotelFragmentModule_ProvideErrorTrackingFactory(packagesHotelFragmentModule);
    }

    public static HotelErrorTracking provideErrorTracking(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return (HotelErrorTracking) C86010f.m270122e(packagesHotelFragmentModule.provideErrorTracking());
    }

    @Override // xt3.InterfaceC83974a
    public HotelErrorTracking get() {
        return provideErrorTracking(this.module);
    }
}
