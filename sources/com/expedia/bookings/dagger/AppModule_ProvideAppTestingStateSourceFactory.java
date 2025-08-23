package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppTestingStateSourceFactory implements InterfaceC86007c<AppTestingStateSource> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAppTestingStateSourceFactory INSTANCE = new AppModule_ProvideAppTestingStateSourceFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAppTestingStateSourceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppTestingStateSource provideAppTestingStateSource() {
        return (AppTestingStateSource) C86010f.m270122e(AppModule.INSTANCE.provideAppTestingStateSource());
    }

    @Override // xt3.InterfaceC83974a
    public AppTestingStateSource get() {
        return provideAppTestingStateSource();
    }
}
