package com.expedia.bookings.dagger;

import com.google.gson.C19427e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideGsonFactory implements InterfaceC86007c<C19427e> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideGsonFactory INSTANCE = new AppModule_ProvideGsonFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideGsonFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C19427e provideGson() {
        return (C19427e) C86010f.m270122e(AppModule.INSTANCE.provideGson());
    }

    @Override // xt3.InterfaceC83974a
    public C19427e get() {
        return provideGson();
    }
}
