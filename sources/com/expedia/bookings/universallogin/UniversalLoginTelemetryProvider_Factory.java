package com.expedia.bookings.universallogin;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniversalLoginTelemetryProvider_Factory implements InterfaceC86007c<UniversalLoginTelemetryProvider> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public UniversalLoginTelemetryProvider_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static UniversalLoginTelemetryProvider_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new UniversalLoginTelemetryProvider_Factory(interfaceC83974a);
    }

    public static UniversalLoginTelemetryProvider newInstance(InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return new UniversalLoginTelemetryProvider(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginTelemetryProvider get() {
        return newInstance(C86006b.m270108a(this.systemEventLoggerProvider));
    }
}
