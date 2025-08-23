package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsSlimCardSubTextFactoryImpl_Factory implements InterfaceC86007c<SDUITripsSlimCardSubTextFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsSlimCardSubTextFactoryImpl_Factory INSTANCE = new SDUITripsSlimCardSubTextFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsSlimCardSubTextFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsSlimCardSubTextFactoryImpl newInstance() {
        return new SDUITripsSlimCardSubTextFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsSlimCardSubTextFactoryImpl get() {
        return newInstance();
    }
}
