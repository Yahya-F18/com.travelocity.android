package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.cookiemanagement.EGReadWriteCookieJar;
import com.expedia.bookings.http.CaptchaRedirectInterceptor;
import com.expedia.bookings.metrics.CombinedEventListenerFactory;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.OKHttpClientFactory;
import okhttp3.Cache;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkingClientModule_ProvideOkHttpClientFactoryFactory implements InterfaceC86007c<OKHttpClientFactory> {
    private final InterfaceC83974a<Interceptor> autoSignOutInterceptorProvider;
    private final InterfaceC83974a<Cache> cacheProvider;
    private final InterfaceC83974a<CaptchaRedirectInterceptor> captchaRedirectInterceptorProvider;
    private final InterfaceC83974a<CombinedEventListenerFactory> combinedEventListenerFactoryProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EGReadWriteCookieJar> cookieJarProvider;
    private final InterfaceC83974a<Interceptor> cookieMonitorInterceptorProvider;
    private final InterfaceC83974a<Interceptor> customHeadersInterceptorProvider;
    private final InterfaceC83974a<Interceptor> datadogInterceptorProvider;
    private final InterfaceC83974a<Interceptor> duaidInterceptorProvider;
    private final InterfaceC83974a<Interceptor> egSessionTokenInterceptorProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> hmacInterceptorProvider;
    private final InterfaceC83974a<Interceptor> networkCallLoggingInterceptorProvider;
    private final InterfaceC83974a<Interceptor> okHttpExceptionHandlerInterceptorProvider;
    private final InterfaceC83974a<Interceptor> quantumInterceptorProvider;
    private final InterfaceC83974a<Interceptor> staleIfErrorInterceptorProvider;

    public NetworkingClientModule_ProvideOkHttpClientFactoryFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a2, InterfaceC83974a<Cache> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<Interceptor> interfaceC83974a6, InterfaceC83974a<Interceptor> interfaceC83974a7, InterfaceC83974a<Interceptor> interfaceC83974a8, InterfaceC83974a<CaptchaRedirectInterceptor> interfaceC83974a9, InterfaceC83974a<Interceptor> interfaceC83974a10, InterfaceC83974a<Interceptor> interfaceC83974a11, InterfaceC83974a<Interceptor> interfaceC83974a12, InterfaceC83974a<Interceptor> interfaceC83974a13, InterfaceC83974a<CombinedEventListenerFactory> interfaceC83974a14, InterfaceC83974a<Interceptor> interfaceC83974a15, InterfaceC83974a<Interceptor> interfaceC83974a16, InterfaceC83974a<Interceptor> interfaceC83974a17) {
        this.contextProvider = interfaceC83974a;
        this.cookieJarProvider = interfaceC83974a2;
        this.cacheProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
        this.hmacInterceptorProvider = interfaceC83974a5;
        this.duaidInterceptorProvider = interfaceC83974a6;
        this.cookieMonitorInterceptorProvider = interfaceC83974a7;
        this.autoSignOutInterceptorProvider = interfaceC83974a8;
        this.captchaRedirectInterceptorProvider = interfaceC83974a9;
        this.networkCallLoggingInterceptorProvider = interfaceC83974a10;
        this.egSessionTokenInterceptorProvider = interfaceC83974a11;
        this.quantumInterceptorProvider = interfaceC83974a12;
        this.datadogInterceptorProvider = interfaceC83974a13;
        this.combinedEventListenerFactoryProvider = interfaceC83974a14;
        this.okHttpExceptionHandlerInterceptorProvider = interfaceC83974a15;
        this.staleIfErrorInterceptorProvider = interfaceC83974a16;
        this.customHeadersInterceptorProvider = interfaceC83974a17;
    }

    public static NetworkingClientModule_ProvideOkHttpClientFactoryFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a2, InterfaceC83974a<Cache> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<Interceptor> interfaceC83974a6, InterfaceC83974a<Interceptor> interfaceC83974a7, InterfaceC83974a<Interceptor> interfaceC83974a8, InterfaceC83974a<CaptchaRedirectInterceptor> interfaceC83974a9, InterfaceC83974a<Interceptor> interfaceC83974a10, InterfaceC83974a<Interceptor> interfaceC83974a11, InterfaceC83974a<Interceptor> interfaceC83974a12, InterfaceC83974a<Interceptor> interfaceC83974a13, InterfaceC83974a<CombinedEventListenerFactory> interfaceC83974a14, InterfaceC83974a<Interceptor> interfaceC83974a15, InterfaceC83974a<Interceptor> interfaceC83974a16, InterfaceC83974a<Interceptor> interfaceC83974a17) {
        return new NetworkingClientModule_ProvideOkHttpClientFactoryFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17);
    }

    public static OKHttpClientFactory provideOkHttpClientFactory(Context context, EGReadWriteCookieJar eGReadWriteCookieJar, Cache cache, EndpointProviderInterface endpointProviderInterface, Interceptor interceptor, Interceptor interceptor2, Interceptor interceptor3, Interceptor interceptor4, CaptchaRedirectInterceptor captchaRedirectInterceptor, Interceptor interceptor5, Interceptor interceptor6, Interceptor interceptor7, Interceptor interceptor8, CombinedEventListenerFactory combinedEventListenerFactory, Interceptor interceptor9, Interceptor interceptor10, Interceptor interceptor11) {
        return (OKHttpClientFactory) C86010f.m270122e(NetworkingClientModule.INSTANCE.provideOkHttpClientFactory(context, eGReadWriteCookieJar, cache, endpointProviderInterface, interceptor, interceptor2, interceptor3, interceptor4, captchaRedirectInterceptor, interceptor5, interceptor6, interceptor7, interceptor8, combinedEventListenerFactory, interceptor9, interceptor10, interceptor11));
    }

    @Override // xt3.InterfaceC83974a
    public OKHttpClientFactory get() {
        return provideOkHttpClientFactory(this.contextProvider.get(), this.cookieJarProvider.get(), this.cacheProvider.get(), this.endpointProvider.get(), this.hmacInterceptorProvider.get(), this.duaidInterceptorProvider.get(), this.cookieMonitorInterceptorProvider.get(), this.autoSignOutInterceptorProvider.get(), this.captchaRedirectInterceptorProvider.get(), this.networkCallLoggingInterceptorProvider.get(), this.egSessionTokenInterceptorProvider.get(), this.quantumInterceptorProvider.get(), this.datadogInterceptorProvider.get(), this.combinedEventListenerFactoryProvider.get(), this.okHttpExceptionHandlerInterceptorProvider.get(), this.staleIfErrorInterceptorProvider.get(), this.customHeadersInterceptorProvider.get());
    }
}
