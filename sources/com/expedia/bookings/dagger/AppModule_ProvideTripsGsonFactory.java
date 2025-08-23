package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripsGsonFactory implements InterfaceC86007c<C19427e> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public AppModule_ProvideTripsGsonFactory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripsGsonFactory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new AppModule_ProvideTripsGsonFactory(interfaceC83974a);
    }

    public static C19427e provideTripsGson(SystemEventLogger systemEventLogger) {
        return (C19427e) C86010f.m270122e(AppModule.INSTANCE.provideTripsGson(systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public C19427e get() {
        return provideTripsGson(this.systemEventLoggerProvider.get());
    }
}
