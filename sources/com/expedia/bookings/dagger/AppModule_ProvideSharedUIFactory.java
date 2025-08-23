package com.expedia.bookings.dagger;

import hz2.C33416e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSharedUIFactory implements InterfaceC86007c<C33416e> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideSharedUIFactory INSTANCE = new AppModule_ProvideSharedUIFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideSharedUIFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C33416e provideSharedUI() {
        return (C33416e) C86010f.m270122e(AppModule.INSTANCE.provideSharedUI());
    }

    @Override // xt3.InterfaceC83974a
    public C33416e get() {
        return provideSharedUI();
    }
}
