package com.expedia.bookings.dagger;

import com.expedia.bookings.appupdate.AppUpdater;
import com.expedia.bookings.appupdate.AppUpdaterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpdateModule_ProvideAppUpdaterFactory implements InterfaceC86007c<AppUpdater> {
    private final InterfaceC83974a<AppUpdaterImpl> implProvider;
    private final AppUpdateModule module;

    public AppUpdateModule_ProvideAppUpdaterFactory(AppUpdateModule appUpdateModule, InterfaceC83974a<AppUpdaterImpl> interfaceC83974a) {
        this.module = appUpdateModule;
        this.implProvider = interfaceC83974a;
    }

    public static AppUpdateModule_ProvideAppUpdaterFactory create(AppUpdateModule appUpdateModule, InterfaceC83974a<AppUpdaterImpl> interfaceC83974a) {
        return new AppUpdateModule_ProvideAppUpdaterFactory(appUpdateModule, interfaceC83974a);
    }

    public static AppUpdater provideAppUpdater(AppUpdateModule appUpdateModule, AppUpdaterImpl appUpdaterImpl) {
        return (AppUpdater) C86010f.m270122e(appUpdateModule.provideAppUpdater(appUpdaterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppUpdater get() {
        return provideAppUpdater(this.module, this.implProvider.get());
    }
}
