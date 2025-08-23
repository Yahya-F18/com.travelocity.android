package com.expedia.bookings.sdui.map;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ImplicitIntentFactoryImpl_Factory implements InterfaceC86007c<ImplicitIntentFactoryImpl> {

    public static final class InstanceHolder {
        private static final ImplicitIntentFactoryImpl_Factory INSTANCE = new ImplicitIntentFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ImplicitIntentFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ImplicitIntentFactoryImpl newInstance() {
        return new ImplicitIntentFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ImplicitIntentFactoryImpl get() {
        return newInstance();
    }
}
