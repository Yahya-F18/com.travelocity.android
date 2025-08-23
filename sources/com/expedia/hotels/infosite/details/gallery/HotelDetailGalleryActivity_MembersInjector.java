package com.expedia.hotels.infosite.details.gallery;

import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import com.expedia.hotels.infosite.gallery.util.HotelGalleryManager;
import com.expedia.hotels.tracking.HotelTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelDetailGalleryActivity_MembersInjector implements InterfaceC53110b<HotelDetailGalleryActivity> {
    private final InterfaceC83974a<DetailGalleryTracking> detailGalleryTrackingProvider;
    private final InterfaceC83974a<HotelGalleryManager> galleryManagerProvider;
    private final InterfaceC83974a<HotelInfoToolbarViewModel> hotelInfoToolbarViewModelProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public HotelDetailGalleryActivity_MembersInjector(InterfaceC83974a<HotelGalleryManager> interfaceC83974a, InterfaceC83974a<HotelInfoToolbarViewModel> interfaceC83974a2, InterfaceC83974a<HotelTracking> interfaceC83974a3, InterfaceC83974a<DetailGalleryTracking> interfaceC83974a4) {
        this.galleryManagerProvider = interfaceC83974a;
        this.hotelInfoToolbarViewModelProvider = interfaceC83974a2;
        this.hotelTrackingProvider = interfaceC83974a3;
        this.detailGalleryTrackingProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<HotelDetailGalleryActivity> create(InterfaceC83974a<HotelGalleryManager> interfaceC83974a, InterfaceC83974a<HotelInfoToolbarViewModel> interfaceC83974a2, InterfaceC83974a<HotelTracking> interfaceC83974a3, InterfaceC83974a<DetailGalleryTracking> interfaceC83974a4) {
        return new HotelDetailGalleryActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectDetailGalleryTracking(HotelDetailGalleryActivity hotelDetailGalleryActivity, DetailGalleryTracking detailGalleryTracking) {
        hotelDetailGalleryActivity.detailGalleryTracking = detailGalleryTracking;
    }

    public static void injectGalleryManager(HotelDetailGalleryActivity hotelDetailGalleryActivity, HotelGalleryManager hotelGalleryManager) {
        hotelDetailGalleryActivity.galleryManager = hotelGalleryManager;
    }

    public static void injectHotelInfoToolbarViewModel(HotelDetailGalleryActivity hotelDetailGalleryActivity, HotelInfoToolbarViewModel hotelInfoToolbarViewModel) {
        hotelDetailGalleryActivity.hotelInfoToolbarViewModel = hotelInfoToolbarViewModel;
    }

    public static void injectHotelTracking(HotelDetailGalleryActivity hotelDetailGalleryActivity, HotelTracking hotelTracking) {
        hotelDetailGalleryActivity.hotelTracking = hotelTracking;
    }

    public void injectMembers(HotelDetailGalleryActivity hotelDetailGalleryActivity) {
        injectGalleryManager(hotelDetailGalleryActivity, this.galleryManagerProvider.get());
        injectHotelInfoToolbarViewModel(hotelDetailGalleryActivity, this.hotelInfoToolbarViewModelProvider.get());
        injectHotelTracking(hotelDetailGalleryActivity, this.hotelTrackingProvider.get());
        injectDetailGalleryTracking(hotelDetailGalleryActivity, this.detailGalleryTrackingProvider.get());
    }
}
