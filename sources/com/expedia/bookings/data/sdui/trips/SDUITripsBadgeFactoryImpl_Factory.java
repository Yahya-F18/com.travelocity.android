package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsBadgeFactoryImpl_Factory implements InterfaceC86007c<SDUITripsBadgeFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsBadgeFactoryImpl_Factory INSTANCE = new SDUITripsBadgeFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsBadgeFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsBadgeFactoryImpl newInstance() {
        return new SDUITripsBadgeFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsBadgeFactoryImpl get() {
        return newInstance();
    }
}
