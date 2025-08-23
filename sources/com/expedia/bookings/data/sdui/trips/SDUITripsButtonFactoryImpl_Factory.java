package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsButtonFactoryImpl_Factory implements InterfaceC86007c<SDUITripsButtonFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;

    public SDUITripsButtonFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsButtonFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        return new SDUITripsButtonFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsButtonFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory) {
        return new SDUITripsButtonFactoryImpl(sDUITripsActionOrActionContainerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsButtonFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
