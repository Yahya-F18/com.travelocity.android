package com.expedia.bookings.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSdkVersionFactory implements InterfaceC86007c<Integer> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideSdkVersionFactory INSTANCE = new AppModule_ProvideSdkVersionFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideSdkVersionFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static int provideSdkVersion() {
        return AppModule.INSTANCE.provideSdkVersion();
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideSdkVersion());
    }
}
