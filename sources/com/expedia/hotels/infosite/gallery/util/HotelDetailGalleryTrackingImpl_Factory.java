package com.expedia.hotels.infosite.gallery.util;

import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelDetailGalleryTrackingImpl_Factory implements InterfaceC86007c<HotelDetailGalleryTrackingImpl> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public HotelDetailGalleryTrackingImpl_Factory(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static HotelDetailGalleryTrackingImpl_Factory create(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new HotelDetailGalleryTrackingImpl_Factory(interfaceC83974a);
    }

    public static HotelDetailGalleryTrackingImpl newInstance(HotelTracking hotelTracking) {
        return new HotelDetailGalleryTrackingImpl(hotelTracking);
    }

    @Override // xt3.InterfaceC83974a
    public HotelDetailGalleryTrackingImpl get() {
        return newInstance(this.hotelTrackingProvider.get());
    }
}
