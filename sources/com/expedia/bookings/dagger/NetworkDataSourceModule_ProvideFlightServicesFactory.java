package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.flights.FlightServicesSource;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideFlightServicesFactory implements InterfaceC86007c<FlightServicesSource> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Interceptor> uisPrimeMergeTraceIdInterceptorProvider;

    public NetworkDataSourceModule_ProvideFlightServicesFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        this.endpointProviderInterfaceProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.uisPrimeMergeTraceIdInterceptorProvider = interfaceC83974a4;
    }

    public static NetworkDataSourceModule_ProvideFlightServicesFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        return new NetworkDataSourceModule_ProvideFlightServicesFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightServicesSource provideFlightServices(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (FlightServicesSource) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideFlightServices(endpointProviderInterface, okHttpClient, interceptor, interceptor2));
    }

    @Override // xt3.InterfaceC83974a
    public FlightServicesSource get() {
        return provideFlightServices(this.endpointProviderInterfaceProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.uisPrimeMergeTraceIdInterceptorProvider.get());
    }
}
