package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDrawerFactoryImpl_Factory implements InterfaceC86007c<TripsDrawerFactoryImpl> {
    private final InterfaceC83974a<TripsEGCItemFactory> tripsEgcItemFactoryProvider;
    private final InterfaceC83974a<TripsTopNavFactory> tripsTopNavFactoryProvider;

    public TripsDrawerFactoryImpl_Factory(InterfaceC83974a<TripsEGCItemFactory> interfaceC83974a, InterfaceC83974a<TripsTopNavFactory> interfaceC83974a2) {
        this.tripsEgcItemFactoryProvider = interfaceC83974a;
        this.tripsTopNavFactoryProvider = interfaceC83974a2;
    }

    public static TripsDrawerFactoryImpl_Factory create(InterfaceC83974a<TripsEGCItemFactory> interfaceC83974a, InterfaceC83974a<TripsTopNavFactory> interfaceC83974a2) {
        return new TripsDrawerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsDrawerFactoryImpl newInstance(TripsEGCItemFactory tripsEGCItemFactory, TripsTopNavFactory tripsTopNavFactory) {
        return new TripsDrawerFactoryImpl(tripsEGCItemFactory, tripsTopNavFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDrawerFactoryImpl get() {
        return newInstance(this.tripsEgcItemFactoryProvider.get(), this.tripsTopNavFactoryProvider.get());
    }
}
