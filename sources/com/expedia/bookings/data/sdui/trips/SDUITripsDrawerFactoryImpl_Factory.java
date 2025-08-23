package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsDrawerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsDrawerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsHeaderFactory> drawerHeaderFactoryProvider;
    private final InterfaceC83974a<SDUITripsComposableElementAndContainerFactory> elementAndContainerFactoryProvider;

    public SDUITripsDrawerFactoryImpl_Factory(InterfaceC83974a<SDUITripsComposableElementAndContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsHeaderFactory> interfaceC83974a2) {
        this.elementAndContainerFactoryProvider = interfaceC83974a;
        this.drawerHeaderFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsDrawerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsComposableElementAndContainerFactory> interfaceC83974a, InterfaceC83974a<SDUITripsHeaderFactory> interfaceC83974a2) {
        return new SDUITripsDrawerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsDrawerFactoryImpl newInstance(SDUITripsComposableElementAndContainerFactory sDUITripsComposableElementAndContainerFactory, SDUITripsHeaderFactory sDUITripsHeaderFactory) {
        return new SDUITripsDrawerFactoryImpl(sDUITripsComposableElementAndContainerFactory, sDUITripsHeaderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsDrawerFactoryImpl get() {
        return newInstance(this.elementAndContainerFactoryProvider.get(), this.drawerHeaderFactoryProvider.get());
    }
}
