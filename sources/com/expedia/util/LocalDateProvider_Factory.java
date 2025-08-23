package com.expedia.util;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LocalDateProvider_Factory implements InterfaceC86007c<LocalDateProvider> {

    public static final class InstanceHolder {
        private static final LocalDateProvider_Factory INSTANCE = new LocalDateProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static LocalDateProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocalDateProvider newInstance() {
        return new LocalDateProvider();
    }

    @Override // xt3.InterfaceC83974a
    public LocalDateProvider get() {
        return newInstance();
    }
}
