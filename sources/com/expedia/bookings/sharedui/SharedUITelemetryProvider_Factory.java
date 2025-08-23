package com.expedia.bookings.sharedui;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUITelemetryProvider_Factory implements InterfaceC86007c<SharedUITelemetryProvider> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public SharedUITelemetryProvider_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static SharedUITelemetryProvider_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new SharedUITelemetryProvider_Factory(interfaceC83974a);
    }

    public static SharedUITelemetryProvider newInstance(SystemEventLogger systemEventLogger) {
        return new SharedUITelemetryProvider(systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUITelemetryProvider get() {
        return newInstance(this.systemEventLoggerProvider.get());
    }
}
