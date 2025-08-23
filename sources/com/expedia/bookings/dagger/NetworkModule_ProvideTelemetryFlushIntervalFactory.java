package com.expedia.bookings.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideTelemetryFlushIntervalFactory implements InterfaceC86007c<Long> {

    public static final class InstanceHolder {
        private static final NetworkModule_ProvideTelemetryFlushIntervalFactory INSTANCE = new NetworkModule_ProvideTelemetryFlushIntervalFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkModule_ProvideTelemetryFlushIntervalFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static long provideTelemetryFlushInterval() {
        return NetworkModule.INSTANCE.provideTelemetryFlushInterval();
    }

    @Override // xt3.InterfaceC83974a
    public Long get() {
        return Long.valueOf(provideTelemetryFlushInterval());
    }
}
