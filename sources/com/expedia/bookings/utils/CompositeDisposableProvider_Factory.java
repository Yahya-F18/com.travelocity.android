package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CompositeDisposableProvider_Factory implements InterfaceC86007c<CompositeDisposableProvider> {

    public static final class InstanceHolder {
        private static final CompositeDisposableProvider_Factory INSTANCE = new CompositeDisposableProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static CompositeDisposableProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CompositeDisposableProvider newInstance() {
        return new CompositeDisposableProvider();
    }

    @Override // xt3.InterfaceC83974a
    public CompositeDisposableProvider get() {
        return newInstance();
    }
}
