package com.expedia.performance.trace;

import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.performance.PerfConfigResolver;
import po3.C60766e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BexTraceProviderImpl_Factory implements InterfaceC86007c<BexTraceProviderImpl> {
    private final InterfaceC83974a<BexTraceMetadata> bexTraceMetadataProvider;
    private final InterfaceC83974a<BexSystemClock> clockProvider;
    private final InterfaceC83974a<PerfConfigResolver> configResolverProvider;
    private final InterfaceC83974a<C60766e> fbPerformanceProvider;
    private final InterfaceC83974a<ExternalTelemetryService> telemetryServiceProvider;

    public BexTraceProviderImpl_Factory(InterfaceC83974a<C60766e> interfaceC83974a, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a2, InterfaceC83974a<BexTraceMetadata> interfaceC83974a3, InterfaceC83974a<BexSystemClock> interfaceC83974a4, InterfaceC83974a<PerfConfigResolver> interfaceC83974a5) {
        this.fbPerformanceProvider = interfaceC83974a;
        this.telemetryServiceProvider = interfaceC83974a2;
        this.bexTraceMetadataProvider = interfaceC83974a3;
        this.clockProvider = interfaceC83974a4;
        this.configResolverProvider = interfaceC83974a5;
    }

    public static BexTraceProviderImpl_Factory create(InterfaceC83974a<C60766e> interfaceC83974a, InterfaceC83974a<ExternalTelemetryService> interfaceC83974a2, InterfaceC83974a<BexTraceMetadata> interfaceC83974a3, InterfaceC83974a<BexSystemClock> interfaceC83974a4, InterfaceC83974a<PerfConfigResolver> interfaceC83974a5) {
        return new BexTraceProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static BexTraceProviderImpl newInstance(C60766e c60766e, ExternalTelemetryService externalTelemetryService, BexTraceMetadata bexTraceMetadata, BexSystemClock bexSystemClock, PerfConfigResolver perfConfigResolver) {
        return new BexTraceProviderImpl(c60766e, externalTelemetryService, bexTraceMetadata, bexSystemClock, perfConfigResolver);
    }

    @Override // xt3.InterfaceC83974a
    public BexTraceProviderImpl get() {
        return newInstance(this.fbPerformanceProvider.get(), this.telemetryServiceProvider.get(), this.bexTraceMetadataProvider.get(), this.clockProvider.get(), this.configResolverProvider.get());
    }
}
