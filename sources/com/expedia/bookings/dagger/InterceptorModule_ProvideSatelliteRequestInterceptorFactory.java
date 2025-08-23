package com.expedia.bookings.dagger;

import android.content.Context;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideSatelliteRequestInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<Context> contextProvider;

    public InterceptorModule_ProvideSatelliteRequestInterceptorFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideSatelliteRequestInterceptorFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new InterceptorModule_ProvideSatelliteRequestInterceptorFactory(interfaceC83974a);
    }

    public static Interceptor provideSatelliteRequestInterceptor(Context context) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideSatelliteRequestInterceptor(context));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideSatelliteRequestInterceptor(this.contextProvider.get());
    }
}
