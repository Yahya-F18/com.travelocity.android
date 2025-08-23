package com.expedia.bookings.dagger;

import com.expedia.bookings.http.XPageIdInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideXPageIdInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<XPageIdInterceptor> xPageIdInterceptorProvider;

    public InterceptorModule_ProvideXPageIdInterceptorFactory(InterfaceC83974a<XPageIdInterceptor> interfaceC83974a) {
        this.xPageIdInterceptorProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideXPageIdInterceptorFactory create(InterfaceC83974a<XPageIdInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideXPageIdInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideXPageIdInterceptor(XPageIdInterceptor xPageIdInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideXPageIdInterceptor(xPageIdInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideXPageIdInterceptor(this.xPageIdInterceptorProvider.get());
    }
}
