package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsContainerDividerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsContainerDividerFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsContainerDividerFactoryImpl_Factory INSTANCE = new SDUITripsContainerDividerFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsContainerDividerFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsContainerDividerFactoryImpl newInstance() {
        return new SDUITripsContainerDividerFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsContainerDividerFactoryImpl get() {
        return newInstance();
    }
}
