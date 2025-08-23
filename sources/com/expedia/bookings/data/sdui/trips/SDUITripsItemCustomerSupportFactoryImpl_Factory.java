package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsItemCustomerSupportFactoryImpl_Factory implements InterfaceC86007c<SDUITripsItemCustomerSupportFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsItemCustomerSupportFactoryImpl_Factory INSTANCE = new SDUITripsItemCustomerSupportFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsItemCustomerSupportFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsItemCustomerSupportFactoryImpl newInstance() {
        return new SDUITripsItemCustomerSupportFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsItemCustomerSupportFactoryImpl get() {
        return newInstance();
    }
}
