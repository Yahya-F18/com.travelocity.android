package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.customheader.CustomHeaderInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideCustomHeaderInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<CustomHeaderInterceptor> implProvider;

    public InterceptorModule_ProvideCustomHeaderInterceptorFactory(InterfaceC83974a<CustomHeaderInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideCustomHeaderInterceptorFactory create(InterfaceC83974a<CustomHeaderInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideCustomHeaderInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideCustomHeaderInterceptor(CustomHeaderInterceptor customHeaderInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideCustomHeaderInterceptor(customHeaderInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideCustomHeaderInterceptor(this.implProvider.get());
    }
}
