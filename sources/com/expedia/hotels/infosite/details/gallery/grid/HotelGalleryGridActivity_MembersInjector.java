package com.expedia.hotels.infosite.details.gallery.grid;

import com.expedia.hotels.infosite.gallery.util.HotelGalleryManager;
import com.expedia.hotels.tracking.HotelTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelGalleryGridActivity_MembersInjector implements InterfaceC53110b<HotelGalleryGridActivity> {
    private final InterfaceC83974a<HotelGalleryManager> galleryManagerProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public HotelGalleryGridActivity_MembersInjector(InterfaceC83974a<HotelGalleryManager> interfaceC83974a, InterfaceC83974a<HotelTracking> interfaceC83974a2) {
        this.galleryManagerProvider = interfaceC83974a;
        this.hotelTrackingProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<HotelGalleryGridActivity> create(InterfaceC83974a<HotelGalleryManager> interfaceC83974a, InterfaceC83974a<HotelTracking> interfaceC83974a2) {
        return new HotelGalleryGridActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectGalleryManager(HotelGalleryGridActivity hotelGalleryGridActivity, HotelGalleryManager hotelGalleryManager) {
        hotelGalleryGridActivity.galleryManager = hotelGalleryManager;
    }

    public static void injectHotelTracking(HotelGalleryGridActivity hotelGalleryGridActivity, HotelTracking hotelTracking) {
        hotelGalleryGridActivity.hotelTracking = hotelTracking;
    }

    public void injectMembers(HotelGalleryGridActivity hotelGalleryGridActivity) {
        injectGalleryManager(hotelGalleryGridActivity, this.galleryManagerProvider.get());
        injectHotelTracking(hotelGalleryGridActivity, this.hotelTrackingProvider.get());
    }
}
