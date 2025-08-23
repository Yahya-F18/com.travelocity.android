package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.interceptors.FirebasePerformanceInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideFirebasePerfInterceptorFactory implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<FirebasePerformanceInterceptor> implProvider;

    public InterceptorModule_ProvideFirebasePerfInterceptorFactory(InterfaceC83974a<FirebasePerformanceInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideFirebasePerfInterceptorFactory create(InterfaceC83974a<FirebasePerformanceInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideFirebasePerfInterceptorFactory(interfaceC83974a);
    }

    public static InterfaceC6282a provideFirebasePerfInterceptor(FirebasePerformanceInterceptor firebasePerformanceInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.provideFirebasePerfInterceptor(firebasePerformanceInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return provideFirebasePerfInterceptor(this.implProvider.get());
    }
}
