package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIMarkFactoryImpl_Factory implements InterfaceC86007c<SDUIMarkFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIMarkFactoryImpl_Factory INSTANCE = new SDUIMarkFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIMarkFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIMarkFactoryImpl newInstance() {
        return new SDUIMarkFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIMarkFactoryImpl get() {
        return newInstance();
    }
}
