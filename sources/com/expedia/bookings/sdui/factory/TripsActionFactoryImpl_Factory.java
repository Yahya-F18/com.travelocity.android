package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsActionFactoryImpl_Factory implements InterfaceC86007c<TripsActionFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsActionFactoryImpl_Factory INSTANCE = new TripsActionFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsActionFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsActionFactoryImpl newInstance() {
        return new TripsActionFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsActionFactoryImpl get() {
        return newInstance();
    }
}
