package com.expedia.bookings.interceptors.customheader;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NoOpKeyValueDataSource_Factory implements InterfaceC86007c<NoOpKeyValueDataSource> {

    public static final class InstanceHolder {
        private static final NoOpKeyValueDataSource_Factory INSTANCE = new NoOpKeyValueDataSource_Factory();

        private InstanceHolder() {
        }
    }

    public static NoOpKeyValueDataSource_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpKeyValueDataSource newInstance() {
        return new NoOpKeyValueDataSource();
    }

    @Override // xt3.InterfaceC83974a
    public NoOpKeyValueDataSource get() {
        return newInstance();
    }
}
