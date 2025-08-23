package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsPrefetchOperationFactoryImpl_Factory implements InterfaceC86007c<SDUITripsPrefetchOperationFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsPrefetchOperationFactoryImpl_Factory INSTANCE = new SDUITripsPrefetchOperationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsPrefetchOperationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsPrefetchOperationFactoryImpl newInstance() {
        return new SDUITripsPrefetchOperationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsPrefetchOperationFactoryImpl get() {
        return newInstance();
    }
}
