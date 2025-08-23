package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.onekey.OneKeyUserApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule_ProvideOneKeyUserApiFactory implements InterfaceC86007c<OneKeyUserApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public ExpediaBookingsNetworkServiceModule_ProvideOneKeyUserApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.retrofitBuilderProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static ExpediaBookingsNetworkServiceModule_ProvideOneKeyUserApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new ExpediaBookingsNetworkServiceModule_ProvideOneKeyUserApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OneKeyUserApi provideOneKeyUserApi(OkHttpClient okHttpClient, Interceptor interceptor, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (OneKeyUserApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideOneKeyUserApi(okHttpClient, interceptor, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyUserApi get() {
        return provideOneKeyUserApi(this.clientProvider.get(), this.interceptorProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
