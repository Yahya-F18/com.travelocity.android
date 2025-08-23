package com.expedia.bookings.services.telemetry;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TelemetrySystemEventLoggerImpl_Factory implements InterfaceC86007c<TelemetrySystemEventLoggerImpl> {
    private final InterfaceC83974a<Interceptor> cacheHeaderInterceptorProvider;
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<SystemEventLoggerMetadata> systemEventLoggerMetadataProvider;

    public TelemetrySystemEventLoggerImpl_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<SystemEventLoggerMetadata> interfaceC83974a5) {
        this.endpointProvider = interfaceC83974a;
        this.okHttpClientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.cacheHeaderInterceptorProvider = interfaceC83974a4;
        this.systemEventLoggerMetadataProvider = interfaceC83974a5;
    }

    public static TelemetrySystemEventLoggerImpl_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<SystemEventLoggerMetadata> interfaceC83974a5) {
        return new TelemetrySystemEventLoggerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TelemetrySystemEventLoggerImpl newInstance(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2, SystemEventLoggerMetadata systemEventLoggerMetadata) {
        return new TelemetrySystemEventLoggerImpl(str, okHttpClient, interceptor, interceptor2, systemEventLoggerMetadata);
    }

    @Override // xt3.InterfaceC83974a
    public TelemetrySystemEventLoggerImpl get() {
        return newInstance(this.endpointProvider.get(), this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.cacheHeaderInterceptorProvider.get(), this.systemEventLoggerMetadataProvider.get());
    }
}
