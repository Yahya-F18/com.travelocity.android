package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.CacheControlStaleIfErrorInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvideCacheControlStaleIfErrorInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10817x49be43a5 implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<CacheControlStaleIfErrorInterceptor> implProvider;

    public C10817x49be43a5(InterfaceC83974a<CacheControlStaleIfErrorInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10817x49be43a5 create(InterfaceC83974a<CacheControlStaleIfErrorInterceptor> interfaceC83974a) {
        return new C10817x49be43a5(interfaceC83974a);
    }

    public static Interceptor provideCacheControlStaleIfErrorInterceptor(CacheControlStaleIfErrorInterceptor cacheControlStaleIfErrorInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideCacheControlStaleIfErrorInterceptor(cacheControlStaleIfErrorInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideCacheControlStaleIfErrorInterceptor(this.implProvider.get());
    }
}
