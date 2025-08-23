package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UriProviderImpl_Factory implements InterfaceC86007c<UriProviderImpl> {

    public static final class InstanceHolder {
        private static final UriProviderImpl_Factory INSTANCE = new UriProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UriProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UriProviderImpl newInstance() {
        return new UriProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UriProviderImpl get() {
        return newInstance();
    }
}
