package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.cookiemanagement.EGReadOnlyCookieJar;
import com.expedia.bookings.interceptors.OfflineRequestHeaderInterceptor;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvideOkHttpClientFactory implements InterfaceC86007c<OkHttpClient> {
    private final InterfaceC83974a<EGReadOnlyCookieJar> cookieJarProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final ApplicationClickstreamModule module;
    private final InterfaceC83974a<OfflineRequestHeaderInterceptor> offlineRequestHeaderInterceptorProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public ApplicationClickstreamModule_ProvideOkHttpClientFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EGReadOnlyCookieJar> interfaceC83974a3, InterfaceC83974a<OfflineRequestHeaderInterceptor> interfaceC83974a4) {
        this.module = applicationClickstreamModule;
        this.okHttpClientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.cookieJarProvider = interfaceC83974a3;
        this.offlineRequestHeaderInterceptorProvider = interfaceC83974a4;
    }

    public static ApplicationClickstreamModule_ProvideOkHttpClientFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<EGReadOnlyCookieJar> interfaceC83974a3, InterfaceC83974a<OfflineRequestHeaderInterceptor> interfaceC83974a4) {
        return new ApplicationClickstreamModule_ProvideOkHttpClientFactory(applicationClickstreamModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OkHttpClient provideOkHttpClient(ApplicationClickstreamModule applicationClickstreamModule, OkHttpClient okHttpClient, Interceptor interceptor, EGReadOnlyCookieJar eGReadOnlyCookieJar, OfflineRequestHeaderInterceptor offlineRequestHeaderInterceptor) {
        return (OkHttpClient) C86010f.m270122e(applicationClickstreamModule.provideOkHttpClient(okHttpClient, interceptor, eGReadOnlyCookieJar, offlineRequestHeaderInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public OkHttpClient get() {
        return provideOkHttpClient(this.module, this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.cookieJarProvider.get(), this.offlineRequestHeaderInterceptorProvider.get());
    }
}
