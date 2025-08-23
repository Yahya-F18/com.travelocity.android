package com.expedia.bookings.dagger;

import com.expedia.appstatus.AppStatusProvider;
import com.expedia.appstatus.AppStatusProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppStatusProviderFactory implements InterfaceC86007c<AppStatusProvider> {
    private final InterfaceC83974a<AppStatusProviderImpl> implProvider;

    public AppModule_ProvideAppStatusProviderFactory(InterfaceC83974a<AppStatusProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAppStatusProviderFactory create(InterfaceC83974a<AppStatusProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideAppStatusProviderFactory(interfaceC83974a);
    }

    public static AppStatusProvider provideAppStatusProvider(AppStatusProviderImpl appStatusProviderImpl) {
        return (AppStatusProvider) C86010f.m270122e(AppModule.INSTANCE.provideAppStatusProvider(appStatusProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppStatusProvider get() {
        return provideAppStatusProvider(this.implProvider.get());
    }
}
