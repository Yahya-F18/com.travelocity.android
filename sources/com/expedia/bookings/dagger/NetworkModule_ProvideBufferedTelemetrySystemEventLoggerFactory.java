package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideBufferedTelemetrySystemEventLoggerFactory implements InterfaceC86007c<SystemEventLogger> {
    private final InterfaceC83974a<ExternalTelemetryService> implProvider;

    public NetworkModule_ProvideBufferedTelemetrySystemEventLoggerFactory(InterfaceC83974a<ExternalTelemetryService> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideBufferedTelemetrySystemEventLoggerFactory create(InterfaceC83974a<ExternalTelemetryService> interfaceC83974a) {
        return new NetworkModule_ProvideBufferedTelemetrySystemEventLoggerFactory(interfaceC83974a);
    }

    public static SystemEventLogger provideBufferedTelemetrySystemEventLogger(ExternalTelemetryService externalTelemetryService) {
        return (SystemEventLogger) C86010f.m270122e(NetworkModule.INSTANCE.provideBufferedTelemetrySystemEventLogger(externalTelemetryService));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEventLogger get() {
        return provideBufferedTelemetrySystemEventLogger(this.implProvider.get());
    }
}
