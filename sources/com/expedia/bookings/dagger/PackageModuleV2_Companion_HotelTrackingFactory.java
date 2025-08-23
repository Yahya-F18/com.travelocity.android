package com.expedia.bookings.dagger;

import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_HotelTrackingFactory implements InterfaceC86007c<IHotelTracking> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public PackageModuleV2_Companion_HotelTrackingFactory(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_HotelTrackingFactory create(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new PackageModuleV2_Companion_HotelTrackingFactory(interfaceC83974a);
    }

    public static IHotelTracking hotelTracking(HotelTracking hotelTracking) {
        return (IHotelTracking) C86010f.m270122e(PackageModuleV2.INSTANCE.hotelTracking(hotelTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelTracking get() {
        return hotelTracking(this.hotelTrackingProvider.get());
    }
}
