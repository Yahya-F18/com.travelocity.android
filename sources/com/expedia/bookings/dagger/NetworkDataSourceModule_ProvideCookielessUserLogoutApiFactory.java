package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.user.CookielessUserLogoutApi;
import com.expedia.bookings.utils.OKHttpClientFactory;
import okhttp3.Interceptor;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideCookielessUserLogoutApiFactory implements InterfaceC86007c<CookielessUserLogoutApi> {
    private final InterfaceC83974a<Interceptor> clientInfoInterceptorProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<OKHttpClientFactory> okHttpClientFactoryProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;
    private final InterfaceC83974a<Interceptor> userAgentInterceptorProvider;

    public NetworkDataSourceModule_ProvideCookielessUserLogoutApiFactory(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5) {
        this.retrofitBuilderProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.okHttpClientFactoryProvider = interfaceC83974a3;
        this.clientInfoInterceptorProvider = interfaceC83974a4;
        this.userAgentInterceptorProvider = interfaceC83974a5;
    }

    public static NetworkDataSourceModule_ProvideCookielessUserLogoutApiFactory create(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5) {
        return new NetworkDataSourceModule_ProvideCookielessUserLogoutApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CookielessUserLogoutApi provideCookielessUserLogoutApi(Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface, OKHttpClientFactory oKHttpClientFactory, Interceptor interceptor, Interceptor interceptor2) {
        return (CookielessUserLogoutApi) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideCookielessUserLogoutApi(builder, endpointProviderInterface, oKHttpClientFactory, interceptor, interceptor2));
    }

    @Override // xt3.InterfaceC83974a
    public CookielessUserLogoutApi get() {
        return provideCookielessUserLogoutApi(this.retrofitBuilderProvider.get(), this.endpointProvider.get(), this.okHttpClientFactoryProvider.get(), this.clientInfoInterceptorProvider.get(), this.userAgentInterceptorProvider.get());
    }
}
