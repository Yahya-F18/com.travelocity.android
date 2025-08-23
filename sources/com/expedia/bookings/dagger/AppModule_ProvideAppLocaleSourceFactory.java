package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.AppLocaleProvider;
import com.expedia.bookings.utils.AppLocaleSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppLocaleSourceFactory implements InterfaceC86007c<AppLocaleSource> {
    private final InterfaceC83974a<AppLocaleProvider> implProvider;

    public AppModule_ProvideAppLocaleSourceFactory(InterfaceC83974a<AppLocaleProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAppLocaleSourceFactory create(InterfaceC83974a<AppLocaleProvider> interfaceC83974a) {
        return new AppModule_ProvideAppLocaleSourceFactory(interfaceC83974a);
    }

    public static AppLocaleSource provideAppLocaleSource(AppLocaleProvider appLocaleProvider) {
        return (AppLocaleSource) C86010f.m270122e(AppModule.INSTANCE.provideAppLocaleSource(appLocaleProvider));
    }

    @Override // xt3.InterfaceC83974a
    public AppLocaleSource get() {
        return provideAppLocaleSource(this.implProvider.get());
    }
}
