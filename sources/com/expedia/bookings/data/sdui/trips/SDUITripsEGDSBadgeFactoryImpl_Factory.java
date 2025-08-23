package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsEGDSBadgeFactoryImpl_Factory implements InterfaceC86007c<SDUITripsEGDSBadgeFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsEGDSBadgeFactoryImpl_Factory INSTANCE = new SDUITripsEGDSBadgeFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsEGDSBadgeFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsEGDSBadgeFactoryImpl newInstance() {
        return new SDUITripsEGDSBadgeFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsEGDSBadgeFactoryImpl get() {
        return newInstance();
    }
}
