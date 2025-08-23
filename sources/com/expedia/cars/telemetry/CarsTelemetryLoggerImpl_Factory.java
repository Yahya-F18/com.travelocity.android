package com.expedia.cars.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsTelemetryLoggerImpl_Factory implements InterfaceC86007c<CarsTelemetryLoggerImpl> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public CarsTelemetryLoggerImpl_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static CarsTelemetryLoggerImpl_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new CarsTelemetryLoggerImpl_Factory(interfaceC83974a);
    }

    public static CarsTelemetryLoggerImpl newInstance(SystemEventLogger systemEventLogger) {
        return new CarsTelemetryLoggerImpl(systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CarsTelemetryLoggerImpl get() {
        return newInstance(this.systemEventLoggerProvider.get());
    }
}
