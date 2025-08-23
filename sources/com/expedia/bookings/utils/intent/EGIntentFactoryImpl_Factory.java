package com.expedia.bookings.utils.intent;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGIntentFactoryImpl_Factory implements InterfaceC86007c<EGIntentFactoryImpl> {

    public static final class InstanceHolder {
        private static final EGIntentFactoryImpl_Factory INSTANCE = new EGIntentFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EGIntentFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGIntentFactoryImpl newInstance() {
        return new EGIntentFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EGIntentFactoryImpl get() {
        return newInstance();
    }
}
