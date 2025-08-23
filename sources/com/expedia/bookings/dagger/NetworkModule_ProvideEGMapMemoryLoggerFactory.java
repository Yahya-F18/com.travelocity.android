package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideEGMapMemoryLoggerFactory implements InterfaceC86007c<EGMapMemoryLogger> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<SystemEventLogger> telemetryServiceProvider;

    public NetworkModule_ProvideEGMapMemoryLoggerFactory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        this.telemetryServiceProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
    }

    public static NetworkModule_ProvideEGMapMemoryLoggerFactory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        return new NetworkModule_ProvideEGMapMemoryLoggerFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGMapMemoryLogger provideEGMapMemoryLogger(SystemEventLogger systemEventLogger, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return (EGMapMemoryLogger) C86010f.m270122e(NetworkModule.INSTANCE.provideEGMapMemoryLogger(systemEventLogger, firebaseCrashlyticsLogger));
    }

    @Override // xt3.InterfaceC83974a
    public EGMapMemoryLogger get() {
        return provideEGMapMemoryLogger(this.telemetryServiceProvider.get(), this.loggerProvider.get());
    }
}
