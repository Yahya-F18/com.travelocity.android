package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFlexContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFlexContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsFlexContainerItemFactory> tripsFlexContainerItemFactoryProvider;

    public SDUITripsFlexContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsFlexContainerItemFactory> interfaceC83974a) {
        this.tripsFlexContainerItemFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsFlexContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsFlexContainerItemFactory> interfaceC83974a) {
        return new SDUITripsFlexContainerFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsFlexContainerFactoryImpl newInstance(SDUITripsFlexContainerItemFactory sDUITripsFlexContainerItemFactory) {
        return new SDUITripsFlexContainerFactoryImpl(sDUITripsFlexContainerItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFlexContainerFactoryImpl get() {
        return newInstance(this.tripsFlexContainerItemFactoryProvider.get());
    }
}
