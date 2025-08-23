package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinScreenNameProviderImpl_Factory implements InterfaceC86007c<ItinScreenNameProviderImpl> {

    public static final class InstanceHolder {
        private static final ItinScreenNameProviderImpl_Factory INSTANCE = new ItinScreenNameProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinScreenNameProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinScreenNameProviderImpl newInstance() {
        return new ItinScreenNameProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ItinScreenNameProviderImpl get() {
        return newInstance();
    }
}
