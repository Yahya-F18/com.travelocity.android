package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideFullScreenGalleryRepositoryFactory implements InterfaceC86007c<FullScreenGalleryRepository> {
    private final InterfaceC83974a<FullScreenGalleryRepositoryImpl> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideFullScreenGalleryRepositoryFactory(HotelModule hotelModule, InterfaceC83974a<FullScreenGalleryRepositoryImpl> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideFullScreenGalleryRepositoryFactory create(HotelModule hotelModule, InterfaceC83974a<FullScreenGalleryRepositoryImpl> interfaceC83974a) {
        return new HotelModule_ProvideFullScreenGalleryRepositoryFactory(hotelModule, interfaceC83974a);
    }

    public static FullScreenGalleryRepository provideFullScreenGalleryRepository(HotelModule hotelModule, FullScreenGalleryRepositoryImpl fullScreenGalleryRepositoryImpl) {
        return (FullScreenGalleryRepository) C86010f.m270122e(hotelModule.provideFullScreenGalleryRepository(fullScreenGalleryRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FullScreenGalleryRepository get() {
        return provideFullScreenGalleryRepository(this.module, this.implProvider.get());
    }
}
