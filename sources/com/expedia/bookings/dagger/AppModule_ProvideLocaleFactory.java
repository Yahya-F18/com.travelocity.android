package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideLocaleFactory implements InterfaceC86007c<LocaleProvider> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideLocaleFactory INSTANCE = new AppModule_ProvideLocaleFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideLocaleFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocaleProvider provideLocale() {
        return (LocaleProvider) C86010f.m270122e(AppModule.INSTANCE.provideLocale());
    }

    @Override // xt3.InterfaceC83974a
    public LocaleProvider get() {
        return provideLocale();
    }
}
