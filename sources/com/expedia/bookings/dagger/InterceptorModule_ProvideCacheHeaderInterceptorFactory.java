package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.CacheHeaderInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideCacheHeaderInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<CacheHeaderInterceptor> cacheHeaderInterceptorProvider;

    public InterceptorModule_ProvideCacheHeaderInterceptorFactory(InterfaceC83974a<CacheHeaderInterceptor> interfaceC83974a) {
        this.cacheHeaderInterceptorProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideCacheHeaderInterceptorFactory create(InterfaceC83974a<CacheHeaderInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideCacheHeaderInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideCacheHeaderInterceptor(CacheHeaderInterceptor cacheHeaderInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideCacheHeaderInterceptor(cacheHeaderInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideCacheHeaderInterceptor(this.cacheHeaderInterceptorProvider.get());
    }
}
