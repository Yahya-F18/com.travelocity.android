package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideUISPrimeMergeTraceIdInterceptorFactory implements InterfaceC86007c<UISPrimeMergeInterceptor> {
    private final InterfaceC83974a<UISPrimeMergeTraceIdInterceptor> implProvider;

    public InterceptorModule_ProvideUISPrimeMergeTraceIdInterceptorFactory(InterfaceC83974a<UISPrimeMergeTraceIdInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideUISPrimeMergeTraceIdInterceptorFactory create(InterfaceC83974a<UISPrimeMergeTraceIdInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideUISPrimeMergeTraceIdInterceptorFactory(interfaceC83974a);
    }

    public static UISPrimeMergeInterceptor provideUISPrimeMergeTraceIdInterceptor(UISPrimeMergeTraceIdInterceptor uISPrimeMergeTraceIdInterceptor) {
        return (UISPrimeMergeInterceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideUISPrimeMergeTraceIdInterceptor(uISPrimeMergeTraceIdInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeMergeInterceptor get() {
        return provideUISPrimeMergeTraceIdInterceptor(this.implProvider.get());
    }
}
