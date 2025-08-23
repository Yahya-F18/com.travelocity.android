package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMenuTitleFactoryImpl_Factory implements InterfaceC86007c<TripsMenuTitleFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsMenuTitleFactoryImpl_Factory INSTANCE = new TripsMenuTitleFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsMenuTitleFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsMenuTitleFactoryImpl newInstance() {
        return new TripsMenuTitleFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsMenuTitleFactoryImpl get() {
        return newInstance();
    }
}
