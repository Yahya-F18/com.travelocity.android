package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.usertoken.MatchUserTokenApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideMatchUserTokenAPIFactory implements InterfaceC86007c<MatchUserTokenApi> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final DeepLinkRouterCommonModule module;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public DeepLinkRouterCommonModule_ProvideMatchUserTokenAPIFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.module = deepLinkRouterCommonModule;
        this.okHttpClientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.retrofitBuilderProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static DeepLinkRouterCommonModule_ProvideMatchUserTokenAPIFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new DeepLinkRouterCommonModule_ProvideMatchUserTokenAPIFactory(deepLinkRouterCommonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static MatchUserTokenApi provideMatchUserTokenAPI(DeepLinkRouterCommonModule deepLinkRouterCommonModule, OkHttpClient okHttpClient, Interceptor interceptor, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (MatchUserTokenApi) C86010f.m270122e(deepLinkRouterCommonModule.provideMatchUserTokenAPI(okHttpClient, interceptor, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public MatchUserTokenApi get() {
        return provideMatchUserTokenAPI(this.module, this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
