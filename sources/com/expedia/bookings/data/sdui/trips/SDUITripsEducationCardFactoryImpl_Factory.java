package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEducationCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEducationCardFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsEducationCardFactoryImpl_Factory INSTANCE = new SDUITripsEducationCardFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsEducationCardFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsEducationCardFactoryImpl newInstance() {
        return new SDUITripsEducationCardFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEducationCardFactoryImpl get() {
        return newInstance();
    }
}
