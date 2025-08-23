package com.expedia.bookings.dagger;

import com.expedia.util.SystemTimeSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSystemTimeSourceFactory implements InterfaceC86007c<SystemTimeSource> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideSystemTimeSourceFactory INSTANCE = new AppModule_ProvideSystemTimeSourceFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideSystemTimeSourceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SystemTimeSource provideSystemTimeSource() {
        return (SystemTimeSource) C86010f.m270122e(AppModule.INSTANCE.provideSystemTimeSource());
    }

    @Override // xt3.InterfaceC83974a
    public SystemTimeSource get() {
        return provideSystemTimeSource();
    }
}
