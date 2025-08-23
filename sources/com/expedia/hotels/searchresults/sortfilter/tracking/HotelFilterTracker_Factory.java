package com.expedia.hotels.searchresults.sortfilter.tracking;

import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelFilterTracker_Factory implements InterfaceC86007c<HotelFilterTracker> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public HotelFilterTracker_Factory(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static HotelFilterTracker_Factory create(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new HotelFilterTracker_Factory(interfaceC83974a);
    }

    public static HotelFilterTracker newInstance(HotelTracking hotelTracking) {
        return new HotelFilterTracker(hotelTracking);
    }

    @Override // xt3.InterfaceC83974a
    public HotelFilterTracker get() {
        return newInstance(this.hotelTrackingProvider.get());
    }
}
