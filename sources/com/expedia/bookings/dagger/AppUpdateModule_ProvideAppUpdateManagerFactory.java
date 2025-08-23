package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.android.play.core.appupdate.InterfaceC19118b;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpdateModule_ProvideAppUpdateManagerFactory implements InterfaceC86007c<InterfaceC19118b> {
    private final InterfaceC83974a<Context> contextProvider;
    private final AppUpdateModule module;

    public AppUpdateModule_ProvideAppUpdateManagerFactory(AppUpdateModule appUpdateModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = appUpdateModule;
        this.contextProvider = interfaceC83974a;
    }

    public static AppUpdateModule_ProvideAppUpdateManagerFactory create(AppUpdateModule appUpdateModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new AppUpdateModule_ProvideAppUpdateManagerFactory(appUpdateModule, interfaceC83974a);
    }

    public static InterfaceC19118b provideAppUpdateManager(AppUpdateModule appUpdateModule, Context context) {
        return (InterfaceC19118b) C86010f.m270122e(appUpdateModule.provideAppUpdateManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC19118b get() {
        return provideAppUpdateManager(this.module, this.contextProvider.get());
    }
}
