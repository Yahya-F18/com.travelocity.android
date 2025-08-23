package com.expedia.bookings.dagger;

import com.expedia.hotels.tracking.HotelErrorTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideErrorTrackingFactory implements InterfaceC86007c<HotelErrorTracking> {
    private final HotelModule module;

    public HotelModule_ProvideErrorTrackingFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideErrorTrackingFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideErrorTrackingFactory(hotelModule);
    }

    public static HotelErrorTracking provideErrorTracking(HotelModule hotelModule) {
        return (HotelErrorTracking) C86010f.m270122e(hotelModule.provideErrorTracking());
    }

    @Override // xt3.InterfaceC83974a
    public HotelErrorTracking get() {
        return provideErrorTracking(this.module);
    }
}
