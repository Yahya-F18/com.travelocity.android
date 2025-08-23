package com.expedia.bookings.oneidentity;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OneIdentityItemFactoryImpl_Factory implements InterfaceC86007c<OneIdentityItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final OneIdentityItemFactoryImpl_Factory INSTANCE = new OneIdentityItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OneIdentityItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OneIdentityItemFactoryImpl newInstance() {
        return new OneIdentityItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityItemFactoryImpl get() {
        return newInstance();
    }
}
