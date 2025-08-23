package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.telemetry.SystemEventLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideSystemEventLoggerFactory implements InterfaceC86007c<SystemEventLogger> {
    private final InterfaceC83974a<SystemEventLoggerImpl> implProvider;

    public NetworkModule_ProvideSystemEventLoggerFactory(InterfaceC83974a<SystemEventLoggerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideSystemEventLoggerFactory create(InterfaceC83974a<SystemEventLoggerImpl> interfaceC83974a) {
        return new NetworkModule_ProvideSystemEventLoggerFactory(interfaceC83974a);
    }

    public static SystemEventLogger provideSystemEventLogger(SystemEventLoggerImpl systemEventLoggerImpl) {
        return (SystemEventLogger) C86010f.m270122e(NetworkModule.INSTANCE.provideSystemEventLogger(systemEventLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEventLogger get() {
        return provideSystemEventLogger(this.implProvider.get());
    }
}
