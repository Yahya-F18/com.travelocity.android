package com.expedia.bookings.dagger;

import com.expedia.bookings.services.telemetry.BufferedExternalTelemetryService;
import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideBufferedExternalTelemetryServiceFactory implements InterfaceC86007c<ExternalTelemetryService> {
    private final InterfaceC83974a<BufferedExternalTelemetryService> implProvider;

    public NetworkModule_ProvideBufferedExternalTelemetryServiceFactory(InterfaceC83974a<BufferedExternalTelemetryService> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideBufferedExternalTelemetryServiceFactory create(InterfaceC83974a<BufferedExternalTelemetryService> interfaceC83974a) {
        return new NetworkModule_ProvideBufferedExternalTelemetryServiceFactory(interfaceC83974a);
    }

    public static ExternalTelemetryService provideBufferedExternalTelemetryService(BufferedExternalTelemetryService bufferedExternalTelemetryService) {
        return (ExternalTelemetryService) C86010f.m270122e(NetworkModule.INSTANCE.provideBufferedExternalTelemetryService(bufferedExternalTelemetryService));
    }

    @Override // xt3.InterfaceC83974a
    public ExternalTelemetryService get() {
        return provideBufferedExternalTelemetryService(this.implProvider.get());
    }
}
