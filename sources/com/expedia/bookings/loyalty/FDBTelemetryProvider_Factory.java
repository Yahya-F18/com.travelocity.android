package com.expedia.bookings.loyalty;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FDBTelemetryProvider_Factory implements InterfaceC86007c<FDBTelemetryProvider> {
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;

    public FDBTelemetryProvider_Factory(InterfaceC83974a<RemoteLogger> interfaceC83974a) {
        this.remoteLoggerProvider = interfaceC83974a;
    }

    public static FDBTelemetryProvider_Factory create(InterfaceC83974a<RemoteLogger> interfaceC83974a) {
        return new FDBTelemetryProvider_Factory(interfaceC83974a);
    }

    public static FDBTelemetryProvider newInstance(RemoteLogger remoteLogger) {
        return new FDBTelemetryProvider(remoteLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FDBTelemetryProvider get() {
        return newInstance(this.remoteLoggerProvider.get());
    }
}
