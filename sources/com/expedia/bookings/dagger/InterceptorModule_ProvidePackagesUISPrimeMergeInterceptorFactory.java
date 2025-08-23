package com.expedia.bookings.dagger;

import com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvidePackagesUISPrimeMergeInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> implProvider;

    public InterceptorModule_ProvidePackagesUISPrimeMergeInterceptorFactory(InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvidePackagesUISPrimeMergeInterceptorFactory create(InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvidePackagesUISPrimeMergeInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor providePackagesUISPrimeMergeInterceptor(PackagesUISPrimeMergeTraceIdInterceptor packagesUISPrimeMergeTraceIdInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.providePackagesUISPrimeMergeInterceptor(packagesUISPrimeMergeTraceIdInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return providePackagesUISPrimeMergeInterceptor(this.implProvider.get());
    }
}
