package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SystemEventLoggerImpl_Factory implements InterfaceC86007c<SystemEventLoggerImpl> {
    private final InterfaceC83974a<SystemEventLogger> bufferedExternalTelemetryServiceProvider;
    private final InterfaceC83974a<TelemetryFeatureCheck> featureCheckProvider;
    private final InterfaceC83974a<SystemEventLogger> telemetrySystemEventLoggerProvider;

    public SystemEventLoggerImpl_Factory(InterfaceC83974a<TelemetryFeatureCheck> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.featureCheckProvider = interfaceC83974a;
        this.telemetrySystemEventLoggerProvider = interfaceC83974a2;
        this.bufferedExternalTelemetryServiceProvider = interfaceC83974a3;
    }

    public static SystemEventLoggerImpl_Factory create(InterfaceC83974a<TelemetryFeatureCheck> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new SystemEventLoggerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SystemEventLoggerImpl newInstance(TelemetryFeatureCheck telemetryFeatureCheck, SystemEventLogger systemEventLogger, SystemEventLogger systemEventLogger2) {
        return new SystemEventLoggerImpl(telemetryFeatureCheck, systemEventLogger, systemEventLogger2);
    }

    @Override // xt3.InterfaceC83974a
    public SystemEventLoggerImpl get() {
        return newInstance(this.featureCheckProvider.get(), this.telemetrySystemEventLoggerProvider.get(), this.bufferedExternalTelemetryServiceProvider.get());
    }
}
