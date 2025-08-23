package com.expedia.bookings.androidcommon.map;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGCameraUpdateFactoryImpl_Factory implements InterfaceC86007c<EGCameraUpdateFactoryImpl> {

    public static final class InstanceHolder {
        private static final EGCameraUpdateFactoryImpl_Factory INSTANCE = new EGCameraUpdateFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EGCameraUpdateFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGCameraUpdateFactoryImpl newInstance() {
        return new EGCameraUpdateFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EGCameraUpdateFactoryImpl get() {
        return newInstance();
    }
}
