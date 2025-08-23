package com.expedia.bookings.sharedui;

import com.expedia.bookings.androidcommon.cookiemanagement.EGReadWriteCookieJar;
import com.expedia.bookings.utils.OKHttpClientFactory;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ExpediaHttpClientProvider_Factory implements InterfaceC86007c<ExpediaHttpClientProvider> {
    private final InterfaceC83974a<OKHttpClientFactory> clientFactoryProvider;
    private final InterfaceC83974a<EGReadWriteCookieJar> egReadWriteCookieJarProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Interceptor> packagesMergeTraceIdInterceptorProvider;
    private final InterfaceC83974a<Interceptor> uISPrimeMergeTraceIdInterceptorProvider;

    public ExpediaHttpClientProvider_Factory(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a5) {
        this.clientFactoryProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.uISPrimeMergeTraceIdInterceptorProvider = interfaceC83974a3;
        this.packagesMergeTraceIdInterceptorProvider = interfaceC83974a4;
        this.egReadWriteCookieJarProvider = interfaceC83974a5;
    }

    public static ExpediaHttpClientProvider_Factory create(InterfaceC83974a<OKHttpClientFactory> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<EGReadWriteCookieJar> interfaceC83974a5) {
        return new ExpediaHttpClientProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ExpediaHttpClientProvider newInstance(OKHttpClientFactory oKHttpClientFactory, Interceptor interceptor, Interceptor interceptor2, Interceptor interceptor3, EGReadWriteCookieJar eGReadWriteCookieJar) {
        return new ExpediaHttpClientProvider(oKHttpClientFactory, interceptor, interceptor2, interceptor3, eGReadWriteCookieJar);
    }

    @Override // xt3.InterfaceC83974a
    public ExpediaHttpClientProvider get() {
        return newInstance(this.clientFactoryProvider.get(), this.interceptorProvider.get(), this.uISPrimeMergeTraceIdInterceptorProvider.get(), this.packagesMergeTraceIdInterceptorProvider.get(), this.egReadWriteCookieJarProvider.get());
    }
}
