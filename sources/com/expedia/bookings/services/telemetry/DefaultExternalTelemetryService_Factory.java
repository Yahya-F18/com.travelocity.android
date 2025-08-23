package com.expedia.bookings.services.telemetry;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DefaultExternalTelemetryService_Factory implements InterfaceC86007c<DefaultExternalTelemetryService> {
    private final InterfaceC83974a<Interceptor> cacheHeaderInterceptorProvider;
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public DefaultExternalTelemetryService_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        this.endpointProvider = interfaceC83974a;
        this.okHttpClientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.cacheHeaderInterceptorProvider = interfaceC83974a4;
    }

    public static DefaultExternalTelemetryService_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        return new DefaultExternalTelemetryService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DefaultExternalTelemetryService newInstance(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return new DefaultExternalTelemetryService(str, okHttpClient, interceptor, interceptor2);
    }

    @Override // xt3.InterfaceC83974a
    public DefaultExternalTelemetryService get() {
        return newInstance(this.endpointProvider.get(), this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.cacheHeaderInterceptorProvider.get());
    }
}
