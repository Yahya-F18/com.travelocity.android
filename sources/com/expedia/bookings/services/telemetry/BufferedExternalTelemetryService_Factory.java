package com.expedia.bookings.services.telemetry;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BufferedExternalTelemetryService_Factory implements InterfaceC86007c<BufferedExternalTelemetryService> {
    private final InterfaceC83974a<Integer> capacityProvider;
    private final InterfaceC83974a<DefaultExternalTelemetryService> defaultExternalTelemetryServiceProvider;
    private final InterfaceC83974a<Long> flushIntervalProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<SystemEventLoggerMetadata> systemEventLoggerMetadataProvider;

    public BufferedExternalTelemetryService_Factory(InterfaceC83974a<DefaultExternalTelemetryService> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<Long> interfaceC83974a4, InterfaceC83974a<SystemEventLoggerMetadata> interfaceC83974a5) {
        this.defaultExternalTelemetryServiceProvider = interfaceC83974a;
        this.ioScopeProvider = interfaceC83974a2;
        this.capacityProvider = interfaceC83974a3;
        this.flushIntervalProvider = interfaceC83974a4;
        this.systemEventLoggerMetadataProvider = interfaceC83974a5;
    }

    public static BufferedExternalTelemetryService_Factory create(InterfaceC83974a<DefaultExternalTelemetryService> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<Long> interfaceC83974a4, InterfaceC83974a<SystemEventLoggerMetadata> interfaceC83974a5) {
        return new BufferedExternalTelemetryService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static BufferedExternalTelemetryService newInstance(DefaultExternalTelemetryService defaultExternalTelemetryService, InterfaceC84103o0 interfaceC84103o0, int i14, long j14, SystemEventLoggerMetadata systemEventLoggerMetadata) {
        return new BufferedExternalTelemetryService(defaultExternalTelemetryService, interfaceC84103o0, i14, j14, systemEventLoggerMetadata);
    }

    @Override // xt3.InterfaceC83974a
    public BufferedExternalTelemetryService get() {
        return newInstance(this.defaultExternalTelemetryServiceProvider.get(), this.ioScopeProvider.get(), this.capacityProvider.get().intValue(), this.flushIntervalProvider.get().longValue(), this.systemEventLoggerMetadataProvider.get());
    }
}
