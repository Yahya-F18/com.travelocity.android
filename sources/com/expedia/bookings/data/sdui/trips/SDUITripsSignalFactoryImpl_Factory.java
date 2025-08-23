package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsSignalFactoryImpl_Factory implements InterfaceC86007c<SDUITripsSignalFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsSignalFactoryImpl_Factory INSTANCE = new SDUITripsSignalFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsSignalFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsSignalFactoryImpl newInstance() {
        return new SDUITripsSignalFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsSignalFactoryImpl get() {
        return newInstance();
    }
}
