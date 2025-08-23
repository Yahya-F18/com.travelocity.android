package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsIntentFactoryImpl_Factory implements InterfaceC86007c<TripsIntentFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsIntentFactoryImpl_Factory INSTANCE = new TripsIntentFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsIntentFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsIntentFactoryImpl newInstance() {
        return new TripsIntentFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsIntentFactoryImpl get() {
        return newInstance();
    }
}
