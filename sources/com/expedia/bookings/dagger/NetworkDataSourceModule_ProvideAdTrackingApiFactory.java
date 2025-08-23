package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.AdTrackingApi;
import com.expedia.bookings.interceptors.AdditionalInformationInterceptor;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideAdTrackingApiFactory implements InterfaceC86007c<AdTrackingApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<AdditionalInformationInterceptor> informationInterceptorProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public NetworkDataSourceModule_ProvideAdTrackingApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<AdditionalInformationInterceptor> interfaceC83974a3, InterfaceC83974a<Retrofit.Builder> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.informationInterceptorProvider = interfaceC83974a3;
        this.retrofitBuilderProvider = interfaceC83974a4;
        this.endpointProvider = interfaceC83974a5;
    }

    public static NetworkDataSourceModule_ProvideAdTrackingApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<AdditionalInformationInterceptor> interfaceC83974a3, InterfaceC83974a<Retrofit.Builder> interfaceC83974a4, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a5) {
        return new NetworkDataSourceModule_ProvideAdTrackingApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AdTrackingApi provideAdTrackingApi(OkHttpClient okHttpClient, Interceptor interceptor, AdditionalInformationInterceptor additionalInformationInterceptor, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (AdTrackingApi) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideAdTrackingApi(okHttpClient, interceptor, additionalInformationInterceptor, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public AdTrackingApi get() {
        return provideAdTrackingApi(this.clientProvider.get(), this.interceptorProvider.get(), this.informationInterceptorProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
