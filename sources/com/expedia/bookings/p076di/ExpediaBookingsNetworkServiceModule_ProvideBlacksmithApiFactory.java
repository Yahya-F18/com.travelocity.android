package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.blacksmith.BlacksmithApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule_ProvideBlacksmithApiFactory implements InterfaceC86007c<BlacksmithApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public ExpediaBookingsNetworkServiceModule_ProvideBlacksmithApiFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
    }

    public static ExpediaBookingsNetworkServiceModule_ProvideBlacksmithApiFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        return new ExpediaBookingsNetworkServiceModule_ProvideBlacksmithApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static BlacksmithApi provideBlacksmithApi(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (BlacksmithApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideBlacksmithApi(endpointProviderInterface, okHttpClient, interceptor));
    }

    @Override // xt3.InterfaceC83974a
    public BlacksmithApi get() {
        return provideBlacksmithApi(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get());
    }
}
