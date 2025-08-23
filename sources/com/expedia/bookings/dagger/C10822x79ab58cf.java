package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvidePerformanceTrackerApolloInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10822x79ab58cf implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<PerformanceTrackerApolloInterceptor> implProvider;

    public C10822x79ab58cf(InterfaceC83974a<PerformanceTrackerApolloInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10822x79ab58cf create(InterfaceC83974a<PerformanceTrackerApolloInterceptor> interfaceC83974a) {
        return new C10822x79ab58cf(interfaceC83974a);
    }

    public static InterfaceC6282a providePerformanceTrackerApolloInterceptor(PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.providePerformanceTrackerApolloInterceptor(performanceTrackerApolloInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return providePerformanceTrackerApolloInterceptor(this.implProvider.get());
    }
}
