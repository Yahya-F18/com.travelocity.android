package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsContainerDividerFactoryImpl_Factory implements InterfaceC86007c<TripsContainerDividerFactoryImpl> {

    public static final class InstanceHolder {
        private static final TripsContainerDividerFactoryImpl_Factory INSTANCE = new TripsContainerDividerFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsContainerDividerFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsContainerDividerFactoryImpl newInstance() {
        return new TripsContainerDividerFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsContainerDividerFactoryImpl get() {
        return newInstance();
    }
}
