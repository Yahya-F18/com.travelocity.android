package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsActionListFactoryImpl_Factory implements InterfaceC86007c<SDUITripsActionListFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionListItemFactory> actionListItemFactoryProvider;

    public SDUITripsActionListFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionListItemFactory> interfaceC83974a) {
        this.actionListItemFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsActionListFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionListItemFactory> interfaceC83974a) {
        return new SDUITripsActionListFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsActionListFactoryImpl newInstance(SDUITripsActionListItemFactory sDUITripsActionListItemFactory) {
        return new SDUITripsActionListFactoryImpl(sDUITripsActionListItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsActionListFactoryImpl get() {
        return newInstance(this.actionListItemFactoryProvider.get());
    }
}
