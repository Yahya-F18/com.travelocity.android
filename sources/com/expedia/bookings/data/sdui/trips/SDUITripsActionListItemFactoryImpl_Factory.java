package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsActionListItemFactoryImpl_Factory implements InterfaceC86007c<SDUITripsActionListItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsActionListItemFactoryImpl_Factory INSTANCE = new SDUITripsActionListItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsActionListItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsActionListItemFactoryImpl newInstance() {
        return new SDUITripsActionListItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsActionListItemFactoryImpl get() {
        return newInstance();
    }
}
