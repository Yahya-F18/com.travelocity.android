package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFormContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFormContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsElementFactory> elementFactoryProvider;

    public SDUITripsFormContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsElementFactory> interfaceC83974a) {
        this.elementFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsFormContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsElementFactory> interfaceC83974a) {
        return new SDUITripsFormContainerFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsFormContainerFactoryImpl newInstance(SDUITripsElementFactory sDUITripsElementFactory) {
        return new SDUITripsFormContainerFactoryImpl(sDUITripsElementFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFormContainerFactoryImpl get() {
        return newInstance(this.elementFactoryProvider.get());
    }
}
