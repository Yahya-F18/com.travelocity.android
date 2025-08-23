package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.uisPrime.UISPrimeAPI;
import com.expedia.bookings.androidcommon.cookiemanagement.EGReadOnlyCookieJar;
import com.expedia.bookings.interceptors.OfflineRequestHeaderInterceptor;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.OKHttpClientFactory;
import okhttp3.Interceptor;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideUISPrimeApiFactory implements InterfaceC86007c<UISPrimeAPI> {
    private final InterfaceC83974a<EGReadOnlyCookieJar> cookieJarProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<OfflineRequestHeaderInterceptor> headerInterceptorProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<OKHttpClientFactory> okHttpClientFactoryProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public NetworkDataSourceModule_ProvideUISPrimeApiFactory(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a3, InterfaceC83974a<EGReadOnlyCookieJar> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<OfflineRequestHeaderInterceptor> interfaceC83974a6) {
        this.retrofitBuilderProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.okHttpClientFactoryProvider = interfaceC83974a3;
        this.cookieJarProvider = interfaceC83974a4;
        this.interceptorProvider = interfaceC83974a5;
        this.headerInterceptorProvider = interfaceC83974a6;
    }

    public static NetworkDataSourceModule_ProvideUISPrimeApiFactory create(InterfaceC83974a<Retrofit.Builder> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a3, InterfaceC83974a<EGReadOnlyCookieJar> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<OfflineRequestHeaderInterceptor> interfaceC83974a6) {
        return new NetworkDataSourceModule_ProvideUISPrimeApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static UISPrimeAPI provideUISPrimeApi(Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface, OKHttpClientFactory oKHttpClientFactory, EGReadOnlyCookieJar eGReadOnlyCookieJar, Interceptor interceptor, OfflineRequestHeaderInterceptor offlineRequestHeaderInterceptor) {
        return (UISPrimeAPI) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideUISPrimeApi(builder, endpointProviderInterface, oKHttpClientFactory, eGReadOnlyCookieJar, interceptor, offlineRequestHeaderInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeAPI get() {
        return provideUISPrimeApi(this.retrofitBuilderProvider.get(), this.endpointProvider.get(), this.okHttpClientFactoryProvider.get(), this.cookieJarProvider.get(), this.interceptorProvider.get(), this.headerInterceptorProvider.get());
    }
}
