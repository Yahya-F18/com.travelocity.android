package com.expedia.bookings.data.sdui.text;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITextFactoryImpl_Factory implements InterfaceC86007c<SDUITextFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITextFactoryImpl_Factory INSTANCE = new SDUITextFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITextFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITextFactoryImpl newInstance() {
        return new SDUITextFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITextFactoryImpl get() {
        return newInstance();
    }
}
