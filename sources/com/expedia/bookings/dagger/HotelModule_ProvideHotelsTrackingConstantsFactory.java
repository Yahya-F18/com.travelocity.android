package com.expedia.bookings.dagger;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelsTrackingConstantsFactory implements InterfaceC86007c<HotelsSharedTrackingConstants> {
    private final HotelModule module;

    public HotelModule_ProvideHotelsTrackingConstantsFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideHotelsTrackingConstantsFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideHotelsTrackingConstantsFactory(hotelModule);
    }

    public static HotelsSharedTrackingConstants provideHotelsTrackingConstants(HotelModule hotelModule) {
        return (HotelsSharedTrackingConstants) C86010f.m270122e(hotelModule.provideHotelsTrackingConstants());
    }

    @Override // xt3.InterfaceC83974a
    public HotelsSharedTrackingConstants get() {
        return provideHotelsTrackingConstants(this.module);
    }
}
