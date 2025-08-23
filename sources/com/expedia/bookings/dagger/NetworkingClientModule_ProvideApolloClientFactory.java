package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.androidcommon.cookiemanagement.EGReadWriteCookieJar;
import com.expedia.bookings.metrics.CombinedEventListenerFactory;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.universallogin.UniversalLoginCookieInterceptor;
import com.expedia.bookings.utils.OKHttpClientFactory;
import la.C43325c;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkingClientModule_ProvideApolloClientFactory implements InterfaceC86007c<C43325c> {
    private final InterfaceC83974a<InterfaceC6282a> apollo4HeaderInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> apolloExceptionHandlerInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> checkoutHeaderInterceptorProvider;
    private final InterfaceC83974a<CombinedEventListenerFactory> combinedEventListenerFactoryProvider;
    private final InterfaceC83974a<EGReadWriteCookieJar> cookieJarProvider;
    private final InterfaceC83974a<Interceptor> datadogInterceptorProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<OKHttpClientFactory> httpClientFactoryProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Interceptor> networkCallLoggingInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> offlineRequestHeaderInterceptorGraphQLProvider;
    private final InterfaceC83974a<Interceptor> okHttpExceptionHandlerInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> packageXPageIDInterceptorProvider;
    private final InterfaceC83974a<Interceptor> packagesMergeTraceIdInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> packagesNetworkCallLoggerInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> performanceInterceptorProvider;
    private final InterfaceC83974a<InterfaceC6282a> performanceTrackerApolloInterceptorProvider;
    private final InterfaceC83974a<Interceptor> quantumInterceptorProvider;
    private final InterfaceC83974a<Interceptor> uisPrimeMergeTraceIdInterceptorProvider;
    private final InterfaceC83974a<UniversalLoginCookieInterceptor> ulCookiesInterceptorProvider;

    public NetworkingClientModule_ProvideApolloClientFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a2, InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a3, InterfaceC83974a<InterfaceC6282a> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<InterfaceC6282a> interfaceC83974a6, InterfaceC83974a<Interceptor> interfaceC83974a7, InterfaceC83974a<Interceptor> interfaceC83974a8, InterfaceC83974a<InterfaceC6282a> interfaceC83974a9, InterfaceC83974a<Interceptor> interfaceC83974a10, InterfaceC83974a<InterfaceC6282a> interfaceC83974a11, InterfaceC83974a<InterfaceC6282a> interfaceC83974a12, InterfaceC83974a<Interceptor> interfaceC83974a13, InterfaceC83974a<Interceptor> interfaceC83974a14, InterfaceC83974a<InterfaceC6282a> interfaceC83974a15, InterfaceC83974a<UniversalLoginCookieInterceptor> interfaceC83974a16, InterfaceC83974a<CombinedEventListenerFactory> interfaceC83974a17, InterfaceC83974a<Interceptor> interfaceC83974a18, InterfaceC83974a<InterfaceC6282a> interfaceC83974a19, InterfaceC83974a<InterfaceC6282a> interfaceC83974a20) {
        this.endpointProvider = interfaceC83974a;
        this.httpClientFactoryProvider = interfaceC83974a2;
        this.cookieJarProvider = interfaceC83974a3;
        this.apollo4HeaderInterceptorProvider = interfaceC83974a4;
        this.interceptorProvider = interfaceC83974a5;
        this.performanceInterceptorProvider = interfaceC83974a6;
        this.uisPrimeMergeTraceIdInterceptorProvider = interfaceC83974a7;
        this.packagesMergeTraceIdInterceptorProvider = interfaceC83974a8;
        this.performanceTrackerApolloInterceptorProvider = interfaceC83974a9;
        this.networkCallLoggingInterceptorProvider = interfaceC83974a10;
        this.packageXPageIDInterceptorProvider = interfaceC83974a11;
        this.packagesNetworkCallLoggerInterceptorProvider = interfaceC83974a12;
        this.quantumInterceptorProvider = interfaceC83974a13;
        this.datadogInterceptorProvider = interfaceC83974a14;
        this.offlineRequestHeaderInterceptorGraphQLProvider = interfaceC83974a15;
        this.ulCookiesInterceptorProvider = interfaceC83974a16;
        this.combinedEventListenerFactoryProvider = interfaceC83974a17;
        this.okHttpExceptionHandlerInterceptorProvider = interfaceC83974a18;
        this.apolloExceptionHandlerInterceptorProvider = interfaceC83974a19;
        this.checkoutHeaderInterceptorProvider = interfaceC83974a20;
    }

    public static NetworkingClientModule_ProvideApolloClientFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a2, InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a3, InterfaceC83974a<InterfaceC6282a> interfaceC83974a4, InterfaceC83974a<Interceptor> interfaceC83974a5, InterfaceC83974a<InterfaceC6282a> interfaceC83974a6, InterfaceC83974a<Interceptor> interfaceC83974a7, InterfaceC83974a<Interceptor> interfaceC83974a8, InterfaceC83974a<InterfaceC6282a> interfaceC83974a9, InterfaceC83974a<Interceptor> interfaceC83974a10, InterfaceC83974a<InterfaceC6282a> interfaceC83974a11, InterfaceC83974a<InterfaceC6282a> interfaceC83974a12, InterfaceC83974a<Interceptor> interfaceC83974a13, InterfaceC83974a<Interceptor> interfaceC83974a14, InterfaceC83974a<InterfaceC6282a> interfaceC83974a15, InterfaceC83974a<UniversalLoginCookieInterceptor> interfaceC83974a16, InterfaceC83974a<CombinedEventListenerFactory> interfaceC83974a17, InterfaceC83974a<Interceptor> interfaceC83974a18, InterfaceC83974a<InterfaceC6282a> interfaceC83974a19, InterfaceC83974a<InterfaceC6282a> interfaceC83974a20) {
        return new NetworkingClientModule_ProvideApolloClientFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20);
    }

    public static C43325c provideApolloClient(EndpointProviderInterface endpointProviderInterface, OKHttpClientFactory oKHttpClientFactory, EGReadWriteCookieJar eGReadWriteCookieJar, InterfaceC6282a interfaceC6282a, Interceptor interceptor, InterfaceC6282a interfaceC6282a2, Interceptor interceptor2, Interceptor interceptor3, InterfaceC6282a interfaceC6282a3, Interceptor interceptor4, InterfaceC6282a interfaceC6282a4, InterfaceC6282a interfaceC6282a5, Interceptor interceptor5, Interceptor interceptor6, InterfaceC6282a interfaceC6282a6, UniversalLoginCookieInterceptor universalLoginCookieInterceptor, CombinedEventListenerFactory combinedEventListenerFactory, Interceptor interceptor7, InterfaceC6282a interfaceC6282a7, InterfaceC6282a interfaceC6282a8) {
        return (C43325c) C86010f.m270122e(NetworkingClientModule.INSTANCE.provideApolloClient(endpointProviderInterface, oKHttpClientFactory, eGReadWriteCookieJar, interfaceC6282a, interceptor, interfaceC6282a2, interceptor2, interceptor3, interfaceC6282a3, interceptor4, interfaceC6282a4, interfaceC6282a5, interceptor5, interceptor6, interfaceC6282a6, universalLoginCookieInterceptor, combinedEventListenerFactory, interceptor7, interfaceC6282a7, interfaceC6282a8));
    }

    @Override // xt3.InterfaceC83974a
    public C43325c get() {
        return provideApolloClient(this.endpointProvider.get(), this.httpClientFactoryProvider.get(), this.cookieJarProvider.get(), this.apollo4HeaderInterceptorProvider.get(), this.interceptorProvider.get(), this.performanceInterceptorProvider.get(), this.uisPrimeMergeTraceIdInterceptorProvider.get(), this.packagesMergeTraceIdInterceptorProvider.get(), this.performanceTrackerApolloInterceptorProvider.get(), this.networkCallLoggingInterceptorProvider.get(), this.packageXPageIDInterceptorProvider.get(), this.packagesNetworkCallLoggerInterceptorProvider.get(), this.quantumInterceptorProvider.get(), this.datadogInterceptorProvider.get(), this.offlineRequestHeaderInterceptorGraphQLProvider.get(), this.ulCookiesInterceptorProvider.get(), this.combinedEventListenerFactoryProvider.get(), this.okHttpExceptionHandlerInterceptorProvider.get(), this.apolloExceptionHandlerInterceptorProvider.get(), this.checkoutHeaderInterceptorProvider.get());
    }
}
