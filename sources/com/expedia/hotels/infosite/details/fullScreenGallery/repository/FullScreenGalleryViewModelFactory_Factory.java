package com.expedia.hotels.infosite.details.fullScreenGallery.repository;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FullScreenGalleryViewModelFactory_Factory implements InterfaceC86007c<FullScreenGalleryViewModelFactory> {
    private final InterfaceC83974a<IHotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<FullScreenGalleryRepository> repositoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FullScreenGalleryViewModelFactory_Factory(InterfaceC83974a<FullScreenGalleryRepository> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<IHotelTracking> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.hotelTrackingProvider = interfaceC83974a3;
    }

    public static FullScreenGalleryViewModelFactory_Factory create(InterfaceC83974a<FullScreenGalleryRepository> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<IHotelTracking> interfaceC83974a3) {
        return new FullScreenGalleryViewModelFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FullScreenGalleryViewModelFactory newInstance(FullScreenGalleryRepository fullScreenGalleryRepository, TnLEvaluator tnLEvaluator, IHotelTracking iHotelTracking) {
        return new FullScreenGalleryViewModelFactory(fullScreenGalleryRepository, tnLEvaluator, iHotelTracking);
    }

    @Override // xt3.InterfaceC83974a
    public FullScreenGalleryViewModelFactory get() {
        return newInstance(this.repositoryProvider.get(), this.tnLEvaluatorProvider.get(), this.hotelTrackingProvider.get());
    }
}
