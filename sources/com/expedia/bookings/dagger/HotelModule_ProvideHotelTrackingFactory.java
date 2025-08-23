package com.expedia.bookings.dagger;

import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelTrackingFactory implements InterfaceC86007c<IHotelTracking> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelTrackingFactory(HotelModule hotelModule, InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.module = hotelModule;
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelTrackingFactory create(HotelModule hotelModule, InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new HotelModule_ProvideHotelTrackingFactory(hotelModule, interfaceC83974a);
    }

    public static IHotelTracking provideHotelTracking(HotelModule hotelModule, HotelTracking hotelTracking) {
        return (IHotelTracking) C86010f.m270122e(hotelModule.provideHotelTracking(hotelTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelTracking get() {
        return provideHotelTracking(this.module, this.hotelTrackingProvider.get());
    }
}
