package com.expedia.packages.hotels.details;

import com.expedia.hotels.tracking.HotelErrorTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule_ProvideErrorTrackingFactory implements InterfaceC86007c<HotelErrorTracking> {
    private final PackagesHotelDetailFragmentModule module;

    public PackagesHotelDetailFragmentModule_ProvideErrorTrackingFactory(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        this.module = packagesHotelDetailFragmentModule;
    }

    public static PackagesHotelDetailFragmentModule_ProvideErrorTrackingFactory create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        return new PackagesHotelDetailFragmentModule_ProvideErrorTrackingFactory(packagesHotelDetailFragmentModule);
    }

    public static HotelErrorTracking provideErrorTracking(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        return (HotelErrorTracking) C86010f.m270122e(packagesHotelDetailFragmentModule.provideErrorTracking());
    }

    @Override // xt3.InterfaceC83974a
    public HotelErrorTracking get() {
        return provideErrorTracking(this.module);
    }
}
