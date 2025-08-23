package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SnackbarProviderImpl_Factory implements InterfaceC86007c<SnackbarProviderImpl> {

    public static final class InstanceHolder {
        private static final SnackbarProviderImpl_Factory INSTANCE = new SnackbarProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SnackbarProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SnackbarProviderImpl newInstance() {
        return new SnackbarProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SnackbarProviderImpl get() {
        return newInstance();
    }
}
