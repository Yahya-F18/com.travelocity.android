package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMediaGalleryFactoryImpl_Factory implements InterfaceC86007c<TripsMediaGalleryFactoryImpl> {
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<TripsMediaGalleryImageFactory> tripsMediaGalleryImageFactoryProvider;

    public TripsMediaGalleryFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsMediaGalleryImageFactory> interfaceC83974a2) {
        this.tripsActionHandlerProvider = interfaceC83974a;
        this.tripsMediaGalleryImageFactoryProvider = interfaceC83974a2;
    }

    public static TripsMediaGalleryFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsMediaGalleryImageFactory> interfaceC83974a2) {
        return new TripsMediaGalleryFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsMediaGalleryFactoryImpl newInstance(TripsActionHandler tripsActionHandler, TripsMediaGalleryImageFactory tripsMediaGalleryImageFactory) {
        return new TripsMediaGalleryFactoryImpl(tripsActionHandler, tripsMediaGalleryImageFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMediaGalleryFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get(), this.tripsMediaGalleryImageFactoryProvider.get());
    }
}
