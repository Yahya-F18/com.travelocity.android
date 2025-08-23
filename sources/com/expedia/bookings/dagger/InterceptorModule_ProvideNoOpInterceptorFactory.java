package com.expedia.bookings.dagger;

import okhttp3.Interceptor;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideNoOpInterceptorFactory implements InterfaceC86007c<Interceptor> {

    public static final class InstanceHolder {
        private static final InterceptorModule_ProvideNoOpInterceptorFactory INSTANCE = new InterceptorModule_ProvideNoOpInterceptorFactory();

        private InstanceHolder() {
        }
    }

    public static InterceptorModule_ProvideNoOpInterceptorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Interceptor provideNoOpInterceptor() {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideNoOpInterceptor());
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideNoOpInterceptor();
    }
}
