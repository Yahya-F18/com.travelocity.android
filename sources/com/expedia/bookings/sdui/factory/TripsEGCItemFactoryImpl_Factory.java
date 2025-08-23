package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEGCItemFactoryImpl_Factory implements InterfaceC86007c<TripsEGCItemFactoryImpl> {
    private final InterfaceC83974a<TripsContainerEGCItemFactory> containerItemFactoryProvider;
    private final InterfaceC83974a<TripsElementEGCItemFactory> elementItemFactoryProvider;
    private final InterfaceC83974a<TripsFormContainerFactory> formContainerItemFactoryProvider;
    private final InterfaceC83974a<TripsImageSlimCardFactory> imageSlimCardFactoryProvider;

    public TripsEGCItemFactoryImpl_Factory(InterfaceC83974a<TripsContainerEGCItemFactory> interfaceC83974a, InterfaceC83974a<TripsFormContainerFactory> interfaceC83974a2, InterfaceC83974a<TripsElementEGCItemFactory> interfaceC83974a3, InterfaceC83974a<TripsImageSlimCardFactory> interfaceC83974a4) {
        this.containerItemFactoryProvider = interfaceC83974a;
        this.formContainerItemFactoryProvider = interfaceC83974a2;
        this.elementItemFactoryProvider = interfaceC83974a3;
        this.imageSlimCardFactoryProvider = interfaceC83974a4;
    }

    public static TripsEGCItemFactoryImpl_Factory create(InterfaceC83974a<TripsContainerEGCItemFactory> interfaceC83974a, InterfaceC83974a<TripsFormContainerFactory> interfaceC83974a2, InterfaceC83974a<TripsElementEGCItemFactory> interfaceC83974a3, InterfaceC83974a<TripsImageSlimCardFactory> interfaceC83974a4) {
        return new TripsEGCItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsEGCItemFactoryImpl newInstance(TripsContainerEGCItemFactory tripsContainerEGCItemFactory, TripsFormContainerFactory tripsFormContainerFactory, TripsElementEGCItemFactory tripsElementEGCItemFactory, TripsImageSlimCardFactory tripsImageSlimCardFactory) {
        return new TripsEGCItemFactoryImpl(tripsContainerEGCItemFactory, tripsFormContainerFactory, tripsElementEGCItemFactory, tripsImageSlimCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEGCItemFactoryImpl get() {
        return newInstance(this.containerItemFactoryProvider.get(), this.formContainerItemFactoryProvider.get(), this.elementItemFactoryProvider.get(), this.imageSlimCardFactoryProvider.get());
    }
}
