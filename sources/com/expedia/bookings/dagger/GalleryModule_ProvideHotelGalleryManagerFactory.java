package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.gallery.util.HotelGalleryManager;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GalleryModule_ProvideHotelGalleryManagerFactory implements InterfaceC86007c<HotelGalleryManager> {
    private final GalleryModule module;

    public GalleryModule_ProvideHotelGalleryManagerFactory(GalleryModule galleryModule) {
        this.module = galleryModule;
    }

    public static GalleryModule_ProvideHotelGalleryManagerFactory create(GalleryModule galleryModule) {
        return new GalleryModule_ProvideHotelGalleryManagerFactory(galleryModule);
    }

    public static HotelGalleryManager provideHotelGalleryManager(GalleryModule galleryModule) {
        return (HotelGalleryManager) C86010f.m270122e(galleryModule.provideHotelGalleryManager());
    }

    @Override // xt3.InterfaceC83974a
    public HotelGalleryManager get() {
        return provideHotelGalleryManager(this.module);
    }
}
