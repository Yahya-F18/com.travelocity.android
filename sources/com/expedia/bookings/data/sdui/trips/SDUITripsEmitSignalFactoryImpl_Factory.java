package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEmitSignalFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEmitSignalFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsEmitSignalFactoryImpl_Factory INSTANCE = new SDUITripsEmitSignalFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsEmitSignalFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsEmitSignalFactoryImpl newInstance() {
        return new SDUITripsEmitSignalFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEmitSignalFactoryImpl get() {
        return newInstance();
    }
}
