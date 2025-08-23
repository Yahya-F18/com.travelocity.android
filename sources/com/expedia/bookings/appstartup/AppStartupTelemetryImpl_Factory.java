package com.expedia.bookings.appstartup;

import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import com.expedia.performance.trace.BexTraceMetadata;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppStartupTelemetryImpl_Factory implements InterfaceC86007c<AppStartupTelemetryImpl> {
    private final InterfaceC83974a<AppStartupTimeRecorder> appStartupTimeRecorderProvider;
    private final InterfaceC83974a<BexSystemClock> clockProvider;
    private final InterfaceC83974a<BexTraceMetadata> metadataProvider;
    private final InterfaceC83974a<ExternalTelemetryService> telemetryServiceProvider;

    public AppStartupTelemetryImpl_Factory(InterfaceC83974a<ExternalTelemetryService> interfaceC83974a, InterfaceC83974a<BexTraceMetadata> interfaceC83974a2, InterfaceC83974a<BexSystemClock> interfaceC83974a3, InterfaceC83974a<AppStartupTimeRecorder> interfaceC83974a4) {
        this.telemetryServiceProvider = interfaceC83974a;
        this.metadataProvider = interfaceC83974a2;
        this.clockProvider = interfaceC83974a3;
        this.appStartupTimeRecorderProvider = interfaceC83974a4;
    }

    public static AppStartupTelemetryImpl_Factory create(InterfaceC83974a<ExternalTelemetryService> interfaceC83974a, InterfaceC83974a<BexTraceMetadata> interfaceC83974a2, InterfaceC83974a<BexSystemClock> interfaceC83974a3, InterfaceC83974a<AppStartupTimeRecorder> interfaceC83974a4) {
        return new AppStartupTelemetryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AppStartupTelemetryImpl newInstance(ExternalTelemetryService externalTelemetryService, BexTraceMetadata bexTraceMetadata, BexSystemClock bexSystemClock, AppStartupTimeRecorder appStartupTimeRecorder) {
        return new AppStartupTelemetryImpl(externalTelemetryService, bexTraceMetadata, bexSystemClock, appStartupTimeRecorder);
    }

    @Override // xt3.InterfaceC83974a
    public AppStartupTelemetryImpl get() {
        return newInstance(this.telemetryServiceProvider.get(), this.metadataProvider.get(), this.clockProvider.get(), this.appStartupTimeRecorderProvider.get());
    }
}
