package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsSlimCardSubTextFactoryImpl_Factory implements InterfaceC86007c<TripsSlimCardSubTextFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsSlimCardSubTextFactoryImpl_Factory INSTANCE = new TripsSlimCardSubTextFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsSlimCardSubTextFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsSlimCardSubTextFactoryImpl newInstance() {
        return new TripsSlimCardSubTextFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsSlimCardSubTextFactoryImpl get() {
        return newInstance();
    }
}
