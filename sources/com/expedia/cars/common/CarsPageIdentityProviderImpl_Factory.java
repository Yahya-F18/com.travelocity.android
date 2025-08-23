package com.expedia.cars.common;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsPageIdentityProviderImpl_Factory implements InterfaceC86007c<CarsPageIdentityProviderImpl> {

    public static final class InstanceHolder {
        private static final CarsPageIdentityProviderImpl_Factory INSTANCE = new CarsPageIdentityProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CarsPageIdentityProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CarsPageIdentityProviderImpl newInstance() {
        return new CarsPageIdentityProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CarsPageIdentityProviderImpl get() {
        return newInstance();
    }
}
