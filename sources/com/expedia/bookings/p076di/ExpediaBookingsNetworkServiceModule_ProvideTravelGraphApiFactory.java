package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.travelgraph.TravelGraphApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule_ProvideTravelGraphApiFactory implements InterfaceC86007c<TravelGraphApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Interceptor> tgInterceptorProvider;

    public ExpediaBookingsNetworkServiceModule_ProvideTravelGraphApiFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.tgInterceptorProvider = interfaceC83974a4;
    }

    public static ExpediaBookingsNetworkServiceModule_ProvideTravelGraphApiFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4) {
        return new ExpediaBookingsNetworkServiceModule_ProvideTravelGraphApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TravelGraphApi provideTravelGraphApi(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (TravelGraphApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideTravelGraphApi(endpointProviderInterface, okHttpClient, interceptor, interceptor2));
    }

    @Override // xt3.InterfaceC83974a
    public TravelGraphApi get() {
        return provideTravelGraphApi(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.tgInterceptorProvider.get());
    }
}
