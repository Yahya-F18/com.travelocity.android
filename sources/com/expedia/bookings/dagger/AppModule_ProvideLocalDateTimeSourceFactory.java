package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.LocalDateTimeSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideLocalDateTimeSourceFactory implements InterfaceC86007c<LocalDateTimeSource> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideLocalDateTimeSourceFactory INSTANCE = new AppModule_ProvideLocalDateTimeSourceFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideLocalDateTimeSourceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocalDateTimeSource provideLocalDateTimeSource() {
        return (LocalDateTimeSource) C86010f.m270122e(AppModule.INSTANCE.provideLocalDateTimeSource());
    }

    @Override // xt3.InterfaceC83974a
    public LocalDateTimeSource get() {
        return provideLocalDateTimeSource();
    }
}
