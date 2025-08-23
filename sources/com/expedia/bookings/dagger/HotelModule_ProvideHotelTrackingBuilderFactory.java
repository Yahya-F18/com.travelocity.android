package com.expedia.bookings.dagger;

import com.expedia.hotels.search.tracking.HotelSearchTrackingDataBuilder;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelTrackingBuilderFactory implements InterfaceC86007c<HotelSearchTrackingDataBuilder> {
    private final HotelModule module;

    public HotelModule_ProvideHotelTrackingBuilderFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideHotelTrackingBuilderFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideHotelTrackingBuilderFactory(hotelModule);
    }

    public static HotelSearchTrackingDataBuilder provideHotelTrackingBuilder(HotelModule hotelModule) {
        return (HotelSearchTrackingDataBuilder) C86010f.m270122e(hotelModule.provideHotelTrackingBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public HotelSearchTrackingDataBuilder get() {
        return provideHotelTrackingBuilder(this.module);
    }
}
