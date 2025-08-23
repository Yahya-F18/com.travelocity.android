package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideDetailGalleryTrackingFactory implements InterfaceC86007c<DetailGalleryTracking> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final HotelModule module;

    public HotelModule_ProvideDetailGalleryTrackingFactory(HotelModule hotelModule, InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.module = hotelModule;
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideDetailGalleryTrackingFactory create(HotelModule hotelModule, InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new HotelModule_ProvideDetailGalleryTrackingFactory(hotelModule, interfaceC83974a);
    }

    public static DetailGalleryTracking provideDetailGalleryTracking(HotelModule hotelModule, HotelTracking hotelTracking) {
        return (DetailGalleryTracking) C86010f.m270122e(hotelModule.provideDetailGalleryTracking(hotelTracking));
    }

    @Override // xt3.InterfaceC83974a
    public DetailGalleryTracking get() {
        return provideDetailGalleryTracking(this.module, this.hotelTrackingProvider.get());
    }
}
