package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsItemContextualCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsItemContextualCardFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsItemContextualCardFactoryImpl_Factory INSTANCE = new SDUITripsItemContextualCardFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsItemContextualCardFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsItemContextualCardFactoryImpl newInstance() {
        return new SDUITripsItemContextualCardFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsItemContextualCardFactoryImpl get() {
        return newInstance();
    }
}
