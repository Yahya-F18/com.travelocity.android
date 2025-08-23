package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsSlimCardContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsSlimCardContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsSlimCardFactory> sduiTripsSlimCardFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardSubTextFactory> sduiTripsSlimCardSubTextFactoryProvider;

    public SDUITripsSlimCardContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSlimCardSubTextFactory> interfaceC83974a2) {
        this.sduiTripsSlimCardFactoryProvider = interfaceC83974a;
        this.sduiTripsSlimCardSubTextFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsSlimCardContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSlimCardSubTextFactory> interfaceC83974a2) {
        return new SDUITripsSlimCardContainerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsSlimCardContainerFactoryImpl newInstance(SDUITripsSlimCardFactory sDUITripsSlimCardFactory, SDUITripsSlimCardSubTextFactory sDUITripsSlimCardSubTextFactory) {
        return new SDUITripsSlimCardContainerFactoryImpl(sDUITripsSlimCardFactory, sDUITripsSlimCardSubTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsSlimCardContainerFactoryImpl get() {
        return newInstance(this.sduiTripsSlimCardFactoryProvider.get(), this.sduiTripsSlimCardSubTextFactoryProvider.get());
    }
}
