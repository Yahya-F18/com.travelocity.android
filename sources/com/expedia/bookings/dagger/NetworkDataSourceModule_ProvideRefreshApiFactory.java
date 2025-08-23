package com.expedia.bookings.dagger;

import com.expedia.bookings.authrefresh.AuthRefreshApi;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideRefreshApiFactory implements InterfaceC86007c<AuthRefreshApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public NetworkDataSourceModule_ProvideRefreshApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.retrofitBuilderProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static NetworkDataSourceModule_ProvideRefreshApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new NetworkDataSourceModule_ProvideRefreshApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AuthRefreshApi provideRefreshApi(OkHttpClient okHttpClient, Interceptor interceptor, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (AuthRefreshApi) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideRefreshApi(okHttpClient, interceptor, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public AuthRefreshApi get() {
        return provideRefreshApi(this.clientProvider.get(), this.interceptorProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
