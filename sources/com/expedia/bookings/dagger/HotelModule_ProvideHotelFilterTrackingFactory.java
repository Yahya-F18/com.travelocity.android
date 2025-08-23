package com.expedia.bookings.dagger;

import com.expedia.hotels.searchresults.sortfilter.tracking.FilterTracker;
import com.expedia.hotels.searchresults.sortfilter.tracking.HotelFilterTracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelFilterTrackingFactory implements InterfaceC86007c<FilterTracker> {
    private final InterfaceC83974a<HotelFilterTracker> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelFilterTrackingFactory(HotelModule hotelModule, InterfaceC83974a<HotelFilterTracker> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelFilterTrackingFactory create(HotelModule hotelModule, InterfaceC83974a<HotelFilterTracker> interfaceC83974a) {
        return new HotelModule_ProvideHotelFilterTrackingFactory(hotelModule, interfaceC83974a);
    }

    public static FilterTracker provideHotelFilterTracking(HotelModule hotelModule, HotelFilterTracker hotelFilterTracker) {
        return (FilterTracker) C86010f.m270122e(hotelModule.provideHotelFilterTracking(hotelFilterTracker));
    }

    @Override // xt3.InterfaceC83974a
    public FilterTracker get() {
        return provideHotelFilterTracking(this.module, this.implProvider.get());
    }
}
