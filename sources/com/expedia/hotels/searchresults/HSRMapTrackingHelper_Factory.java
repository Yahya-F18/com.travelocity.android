package com.expedia.hotels.searchresults;

import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HSRMapTrackingHelper_Factory implements InterfaceC86007c<HSRMapTrackingHelper> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public HSRMapTrackingHelper_Factory(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static HSRMapTrackingHelper_Factory create(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new HSRMapTrackingHelper_Factory(interfaceC83974a);
    }

    public static HSRMapTrackingHelper newInstance(HotelTracking hotelTracking) {
        return new HSRMapTrackingHelper(hotelTracking);
    }

    @Override // xt3.InterfaceC83974a
    public HSRMapTrackingHelper get() {
        return newInstance(this.hotelTrackingProvider.get());
    }
}
