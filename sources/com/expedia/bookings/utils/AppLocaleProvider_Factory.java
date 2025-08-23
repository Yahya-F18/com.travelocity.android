package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AppLocaleProvider_Factory implements InterfaceC86007c<AppLocaleProvider> {

    public static final class InstanceHolder {
        private static final AppLocaleProvider_Factory INSTANCE = new AppLocaleProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static AppLocaleProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppLocaleProvider newInstance() {
        return new AppLocaleProvider();
    }

    @Override // xt3.InterfaceC83974a
    public AppLocaleProvider get() {
        return newInstance();
    }
}
