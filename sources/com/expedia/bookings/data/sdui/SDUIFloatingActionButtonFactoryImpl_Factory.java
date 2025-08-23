package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.trips.SDUITripsActionOrActionContainerFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIFloatingActionButtonFactoryImpl_Factory implements InterfaceC86007c<SDUIFloatingActionButtonFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionOrActionContainerFactory> actionFactoryProvider;

    public SDUIFloatingActionButtonFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUIFloatingActionButtonFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionOrActionContainerFactory> interfaceC83974a) {
        return new SDUIFloatingActionButtonFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUIFloatingActionButtonFactoryImpl newInstance(SDUITripsActionOrActionContainerFactory sDUITripsActionOrActionContainerFactory) {
        return new SDUIFloatingActionButtonFactoryImpl(sDUITripsActionOrActionContainerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIFloatingActionButtonFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
