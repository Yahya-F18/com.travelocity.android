package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFormContainerFactoryImpl_Factory implements InterfaceC86007c<TripsFormContainerFactoryImpl> {
    private final InterfaceC83974a<TripsElementEGCItemFactory> elementItemFactoryProvider;

    public TripsFormContainerFactoryImpl_Factory(InterfaceC83974a<TripsElementEGCItemFactory> interfaceC83974a) {
        this.elementItemFactoryProvider = interfaceC83974a;
    }

    public static TripsFormContainerFactoryImpl_Factory create(InterfaceC83974a<TripsElementEGCItemFactory> interfaceC83974a) {
        return new TripsFormContainerFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsFormContainerFactoryImpl newInstance(TripsElementEGCItemFactory tripsElementEGCItemFactory) {
        return new TripsFormContainerFactoryImpl(tripsElementEGCItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFormContainerFactoryImpl get() {
        return newInstance(this.elementItemFactoryProvider.get());
    }
}
