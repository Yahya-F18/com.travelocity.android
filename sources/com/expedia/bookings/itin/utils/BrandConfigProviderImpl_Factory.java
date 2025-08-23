package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BrandConfigProviderImpl_Factory implements InterfaceC86007c<BrandConfigProviderImpl> {

    public static final class InstanceHolder {
        private static final BrandConfigProviderImpl_Factory INSTANCE = new BrandConfigProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static BrandConfigProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BrandConfigProviderImpl newInstance() {
        return new BrandConfigProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public BrandConfigProviderImpl get() {
        return newInstance();
    }
}
