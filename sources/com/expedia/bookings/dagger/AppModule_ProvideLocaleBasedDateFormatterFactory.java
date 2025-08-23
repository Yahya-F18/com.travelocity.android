package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.time.LocaleBasedDateFormatter;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideLocaleBasedDateFormatterFactory implements InterfaceC86007c<LocaleBasedDateFormatter> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideLocaleBasedDateFormatterFactory INSTANCE = new AppModule_ProvideLocaleBasedDateFormatterFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideLocaleBasedDateFormatterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocaleBasedDateFormatter provideLocaleBasedDateFormatter() {
        return (LocaleBasedDateFormatter) C86010f.m270122e(AppModule.INSTANCE.provideLocaleBasedDateFormatter());
    }

    @Override // xt3.InterfaceC83974a
    public LocaleBasedDateFormatter get() {
        return provideLocaleBasedDateFormatter();
    }
}
