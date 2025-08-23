package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.OfflineRequestHeaderInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideOfflineRequestHeaderInterceptorFactory implements InterfaceC86007c<OfflineRequestHeaderInterceptor> {
    private final InterfaceC83974a<OfflineRequestHeaderInterceptor> offlineRequestHeaderInterceptorProvider;

    public InterceptorModule_ProvideOfflineRequestHeaderInterceptorFactory(InterfaceC83974a<OfflineRequestHeaderInterceptor> interfaceC83974a) {
        this.offlineRequestHeaderInterceptorProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideOfflineRequestHeaderInterceptorFactory create(InterfaceC83974a<OfflineRequestHeaderInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideOfflineRequestHeaderInterceptorFactory(interfaceC83974a);
    }

    public static OfflineRequestHeaderInterceptor provideOfflineRequestHeaderInterceptor(OfflineRequestHeaderInterceptor offlineRequestHeaderInterceptor) {
        return (OfflineRequestHeaderInterceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideOfflineRequestHeaderInterceptor(offlineRequestHeaderInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public OfflineRequestHeaderInterceptor get() {
        return provideOfflineRequestHeaderInterceptor(this.offlineRequestHeaderInterceptorProvider.get());
    }
}
