package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsCloseDialogButtonFactoryImpl_Factory implements InterfaceC86007c<SDUITripsCloseDialogButtonFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsCloseDialogButtonFactoryImpl_Factory INSTANCE = new SDUITripsCloseDialogButtonFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsCloseDialogButtonFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsCloseDialogButtonFactoryImpl newInstance() {
        return new SDUITripsCloseDialogButtonFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsCloseDialogButtonFactoryImpl get() {
        return newInstance();
    }
}
