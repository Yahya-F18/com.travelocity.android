package com.expedia.bookings.data.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIillustrationFactoryImpl_Factory implements InterfaceC86007c<SDUIillustrationFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIillustrationFactoryImpl_Factory INSTANCE = new SDUIillustrationFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIillustrationFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIillustrationFactoryImpl newInstance() {
        return new SDUIillustrationFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIillustrationFactoryImpl get() {
        return newInstance();
    }
}
