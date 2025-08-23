package com.expedia.bookings.dagger;

import com.google.gson.C19427e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideGsonWithLocalDateAdapterFactory implements InterfaceC86007c<C19427e> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideGsonWithLocalDateAdapterFactory INSTANCE = new AppModule_ProvideGsonWithLocalDateAdapterFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideGsonWithLocalDateAdapterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C19427e provideGsonWithLocalDateAdapter() {
        return (C19427e) C86010f.m270122e(AppModule.INSTANCE.provideGsonWithLocalDateAdapter());
    }

    @Override // xt3.InterfaceC83974a
    public C19427e get() {
        return provideGsonWithLocalDateAdapter();
    }
}
