package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideUISPrimeMergeInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<UISPrimeMergeTraceIdInterceptor> implProvider;

    public InterceptorModule_ProvideUISPrimeMergeInterceptorFactory(InterfaceC83974a<UISPrimeMergeTraceIdInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideUISPrimeMergeInterceptorFactory create(InterfaceC83974a<UISPrimeMergeTraceIdInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideUISPrimeMergeInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideUISPrimeMergeInterceptor(UISPrimeMergeTraceIdInterceptor uISPrimeMergeTraceIdInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideUISPrimeMergeInterceptor(uISPrimeMergeTraceIdInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideUISPrimeMergeInterceptor(this.implProvider.get());
    }
}
