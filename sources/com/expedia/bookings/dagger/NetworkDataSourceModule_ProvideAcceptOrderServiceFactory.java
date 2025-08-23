package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.AcceptOrderService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideAcceptOrderServiceFactory implements InterfaceC86007c<AcceptOrderService> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Interceptor> satelliteInterceptorProvider;

    public NetworkDataSourceModule_ProvideAcceptOrderServiceFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
        this.satelliteInterceptorProvider = interfaceC83974a4;
    }

    public static NetworkDataSourceModule_ProvideAcceptOrderServiceFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        return new NetworkDataSourceModule_ProvideAcceptOrderServiceFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AcceptOrderService provideAcceptOrderService(OkHttpClient okHttpClient, Interceptor interceptor, EndpointProviderInterface endpointProviderInterface, Interceptor interceptor2) {
        return (AcceptOrderService) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideAcceptOrderService(okHttpClient, interceptor, endpointProviderInterface, interceptor2));
    }

    @Override // xt3.InterfaceC83974a
    public AcceptOrderService get() {
        return provideAcceptOrderService(this.clientProvider.get(), this.interceptorProvider.get(), this.endpointProvider.get(), this.satelliteInterceptorProvider.get());
    }
}
