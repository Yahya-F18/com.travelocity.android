package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsToolbarFactoryImpl_Factory implements InterfaceC86007c<SDUITripsToolbarFactoryImpl> {
    private final InterfaceC83974a<SDUITripsButtonFactory> buttonFactoryProvider;

    public SDUITripsToolbarFactoryImpl_Factory(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a) {
        this.buttonFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsToolbarFactoryImpl_Factory create(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a) {
        return new SDUITripsToolbarFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsToolbarFactoryImpl newInstance(SDUITripsButtonFactory sDUITripsButtonFactory) {
        return new SDUITripsToolbarFactoryImpl(sDUITripsButtonFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsToolbarFactoryImpl get() {
        return newInstance(this.buttonFactoryProvider.get());
    }
}
