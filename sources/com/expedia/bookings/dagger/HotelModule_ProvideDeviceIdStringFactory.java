package com.expedia.bookings.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideDeviceIdStringFactory implements InterfaceC86007c<String> {
    private final HotelModule module;

    public HotelModule_ProvideDeviceIdStringFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideDeviceIdStringFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideDeviceIdStringFactory(hotelModule);
    }

    public static String provideDeviceIdString(HotelModule hotelModule) {
        return (String) C86010f.m270122e(hotelModule.provideDeviceIdString());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideDeviceIdString(this.module);
    }
}
