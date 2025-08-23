package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UriBuilderImpl_Factory implements InterfaceC86007c<UriBuilderImpl> {

    public static final class InstanceHolder {
        private static final UriBuilderImpl_Factory INSTANCE = new UriBuilderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UriBuilderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UriBuilderImpl newInstance() {
        return new UriBuilderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UriBuilderImpl get() {
        return newInstance();
    }
}
