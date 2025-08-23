package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.SystemPropertyReader;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSystemPropertyReaderFactory implements InterfaceC86007c<SystemPropertyReader> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideSystemPropertyReaderFactory INSTANCE = new AppModule_ProvideSystemPropertyReaderFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideSystemPropertyReaderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SystemPropertyReader provideSystemPropertyReader() {
        return (SystemPropertyReader) C86010f.m270122e(AppModule.INSTANCE.provideSystemPropertyReader());
    }

    @Override // xt3.InterfaceC83974a
    public SystemPropertyReader get() {
        return provideSystemPropertyReader();
    }
}
