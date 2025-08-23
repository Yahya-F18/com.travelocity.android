package com.expedia.bookings.storefront;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StorefrontDebounceProviderImpl_Factory implements InterfaceC86007c<StorefrontDebounceProviderImpl> {

    public static final class InstanceHolder {
        private static final StorefrontDebounceProviderImpl_Factory INSTANCE = new StorefrontDebounceProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static StorefrontDebounceProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StorefrontDebounceProviderImpl newInstance() {
        return new StorefrontDebounceProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public StorefrontDebounceProviderImpl get() {
        return newInstance();
    }
}
