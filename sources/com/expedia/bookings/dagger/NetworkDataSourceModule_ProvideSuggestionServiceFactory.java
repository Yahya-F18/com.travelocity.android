package com.expedia.bookings.dagger;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.shopping.repository.suggestions.datasource.network.SuggestionService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideSuggestionServiceFactory implements InterfaceC86007c<SuggestionService> {
    private final InterfaceC83974a<Retrofit.Builder> builderProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> essRequestInterceptorProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;

    public NetworkDataSourceModule_ProvideSuggestionServiceFactory(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5) {
        this.builderProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.clientProvider = interfaceC83974a3;
        this.interceptorProvider = interfaceC83974a4;
        this.essRequestInterceptorProvider = interfaceC83974a5;
    }

    public static NetworkDataSourceModule_ProvideSuggestionServiceFactory create(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5) {
        return new NetworkDataSourceModule_ProvideSuggestionServiceFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static SuggestionService provideSuggestionService(Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (SuggestionService) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideSuggestionService(builder, endpointProviderInterface, okHttpClient, interceptor, interceptor2));
    }

    @Override // xt3.InterfaceC83974a
    public SuggestionService get() {
        return provideSuggestionService(this.builderProvider.get(), this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.essRequestInterceptorProvider.get());
    }
}
