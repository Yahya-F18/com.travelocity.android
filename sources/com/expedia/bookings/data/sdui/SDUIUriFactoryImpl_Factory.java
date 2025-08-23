package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIUriFactoryImpl_Factory implements InterfaceC86007c<SDUIUriFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIUriFactoryImpl_Factory INSTANCE = new SDUIUriFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIUriFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIUriFactoryImpl newInstance() {
        return new SDUIUriFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIUriFactoryImpl get() {
        return newInstance();
    }
}
