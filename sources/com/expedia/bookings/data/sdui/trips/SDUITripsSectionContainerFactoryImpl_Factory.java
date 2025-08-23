package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsSectionContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsSectionContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsElementFactory> elementFactoryProvider;

    public SDUITripsSectionContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsElementFactory> interfaceC83974a) {
        this.elementFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsSectionContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsElementFactory> interfaceC83974a) {
        return new SDUITripsSectionContainerFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsSectionContainerFactoryImpl newInstance(SDUITripsElementFactory sDUITripsElementFactory) {
        return new SDUITripsSectionContainerFactoryImpl(sDUITripsElementFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsSectionContainerFactoryImpl get() {
        return newInstance(this.elementFactoryProvider.get());
    }
}
