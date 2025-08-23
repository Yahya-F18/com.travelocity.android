package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsToastFactoryImpl_Factory implements InterfaceC86007c<SDUITripsToastFactoryImpl> {
    private final InterfaceC83974a<SDUITripsButtonFactory> buttonFactoryProvider;

    public SDUITripsToastFactoryImpl_Factory(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a) {
        this.buttonFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsToastFactoryImpl_Factory create(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a) {
        return new SDUITripsToastFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsToastFactoryImpl newInstance(SDUITripsButtonFactory sDUITripsButtonFactory) {
        return new SDUITripsToastFactoryImpl(sDUITripsButtonFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsToastFactoryImpl get() {
        return newInstance(this.buttonFactoryProvider.get());
    }
}
