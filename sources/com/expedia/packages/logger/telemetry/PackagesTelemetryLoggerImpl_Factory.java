package com.expedia.packages.logger.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesTelemetryLoggerImpl_Factory implements InterfaceC86007c<PackagesTelemetryLoggerImpl> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public PackagesTelemetryLoggerImpl_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static PackagesTelemetryLoggerImpl_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new PackagesTelemetryLoggerImpl_Factory(interfaceC83974a);
    }

    public static PackagesTelemetryLoggerImpl newInstance(SystemEventLogger systemEventLogger) {
        return new PackagesTelemetryLoggerImpl(systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesTelemetryLoggerImpl get() {
        return newInstance(this.systemEventLoggerProvider.get());
    }
}
