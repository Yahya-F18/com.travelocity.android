package com.expedia.bookings.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppVersionFactory implements InterfaceC86007c<String> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAppVersionFactory INSTANCE = new AppModule_ProvideAppVersionFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAppVersionFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static String provideAppVersion() {
        return (String) C86010f.m270122e(AppModule.INSTANCE.provideAppVersion());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideAppVersion();
    }
}
