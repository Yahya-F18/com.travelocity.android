package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.telemetry.TelemetrySystemEventLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideTelemetrySystemEventLoggerFactory implements InterfaceC86007c<SystemEventLogger> {
    private final InterfaceC83974a<TelemetrySystemEventLoggerImpl> implProvider;

    public NetworkModule_ProvideTelemetrySystemEventLoggerFactory(InterfaceC83974a<TelemetrySystemEventLoggerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideTelemetrySystemEventLoggerFactory create(InterfaceC83974a<TelemetrySystemEventLoggerImpl> interfaceC83974a) {
        return new NetworkModule_ProvideTelemetrySystemEventLoggerFactory(interfaceC83974a);
    }

    public static SystemEventLogger provideTelemetrySystemEventLogger(TelemetrySystemEventLoggerImpl telemetrySystemEventLoggerImpl) {
        return (SystemEventLogger) C86010f.m270122e(NetworkModule.INSTANCE.provideTelemetrySystemEventLogger(telemetrySystemEventLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEventLogger get() {
        return provideTelemetrySystemEventLogger(this.implProvider.get());
    }
}
