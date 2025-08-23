package com.expedia.packages.psr.common.tracking.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PSRTelemetryLoggerImpl_Factory implements InterfaceC86007c<PSRTelemetryLoggerImpl> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public PSRTelemetryLoggerImpl_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static PSRTelemetryLoggerImpl_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new PSRTelemetryLoggerImpl_Factory(interfaceC83974a);
    }

    public static PSRTelemetryLoggerImpl newInstance(SystemEventLogger systemEventLogger) {
        return new PSRTelemetryLoggerImpl(systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public PSRTelemetryLoggerImpl get() {
        return newInstance(this.systemEventLoggerProvider.get());
    }
}
