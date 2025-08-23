package com.expedia.bookings.dagger;

import com.expedia.bookings.packages.tracking.PackageTrackingInterface;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvidePackagesTrackingFactory implements InterfaceC86007c<PackageTrackingInterface> {
    private final HotelModule module;

    public HotelModule_ProvidePackagesTrackingFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvidePackagesTrackingFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvidePackagesTrackingFactory(hotelModule);
    }

    public static PackageTrackingInterface providePackagesTracking(HotelModule hotelModule) {
        return (PackageTrackingInterface) C86010f.m270122e(hotelModule.providePackagesTracking());
    }

    @Override // xt3.InterfaceC83974a
    public PackageTrackingInterface get() {
        return providePackagesTracking(this.module);
    }
}
