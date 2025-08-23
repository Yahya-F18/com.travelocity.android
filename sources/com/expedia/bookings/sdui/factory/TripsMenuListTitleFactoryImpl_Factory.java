package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMenuListTitleFactoryImpl_Factory implements InterfaceC86007c<TripsMenuListTitleFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsMenuListTitleFactoryImpl_Factory INSTANCE = new TripsMenuListTitleFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsMenuListTitleFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsMenuListTitleFactoryImpl newInstance() {
        return new TripsMenuListTitleFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsMenuListTitleFactoryImpl get() {
        return newInstance();
    }
}
