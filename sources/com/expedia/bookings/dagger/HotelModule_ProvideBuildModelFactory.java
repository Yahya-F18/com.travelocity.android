package com.expedia.bookings.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideBuildModelFactory implements InterfaceC86007c<String> {
    private final HotelModule module;

    public HotelModule_ProvideBuildModelFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideBuildModelFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideBuildModelFactory(hotelModule);
    }

    public static String provideBuildModel(HotelModule hotelModule) {
        return (String) C86010f.m270122e(hotelModule.provideBuildModel());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideBuildModel(this.module);
    }
}
